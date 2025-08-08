package com.codepath.apps.restclienttemplate;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.codepath.apps.restclienttemplate.models.Tweet;

import org.parceler.Parcels;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class TweetsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    Context context;
    List<Tweet> tweets;

    public TweetsAdapter(Context context, List<Tweet> tweets) {
        this.context = context;
        this.tweets = tweets;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder holder;
        View view;
        switch (i)
        {
            case R.layout.item_tweet:
                view = LayoutInflater.from(context).inflate(R.layout.item_tweet,viewGroup,false);
                holder = new ViewHolder_Without(view);
                break;
            case R.layout.item_tweet_with_image:
                view = LayoutInflater.from(context).inflate(R.layout.item_tweet_with_image,viewGroup,false);
                holder = new ViewHolder_With_Image(view);
                break;
//            case R.layout.item_with_video:
//                view = LayoutInflater.from(context).inflate(R.layout.item_with_video,viewGroup,false);
//                holder = new ViewHolder_With_Video(view);
//                break;
            default:
                view = LayoutInflater.from(context).inflate(R.layout.item_tweet,viewGroup,false);
                holder = new ViewHolder_Without(view);
                break;
        }
        return holder;

    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        Tweet tweet = tweets.get(i);
        if (viewHolder instanceof ViewHolder_Without) {
            ((ViewHolder_Without) viewHolder).bind(tweet);
        } else if (viewHolder instanceof ViewHolder_With_Image) {
            ((ViewHolder_With_Image) viewHolder).bind(tweet);
        }
    }

    @Override
    public int getItemCount() {
        return tweets.size();
    }

    @Override
    public int getItemViewType(int position) {
        if(tweets.get(position).type!=null){
            if(tweets.get(position).type.contentEquals("photo"))
                return R.layout.item_tweet_with_image;
            else
            {
//                if(tweets.get(position).type_video.contentEquals("video"))
//                    return R.layout.item_with_video;
//             else
            return R.layout.item_tweet;
            }
        }
        else
        {
            return R.layout.item_tweet;
        }
    }

    public void clear() {

        tweets.clear();
        notifyDataSetChanged();
    }

    public void addTweets(List<Tweet> Tweetlist) {
        tweets.addAll(Tweetlist);
        notifyDataSetChanged();
    }

    public void addTweet(Tweet tweet) {
        tweets.add(tweet);
        notifyDataSetChanged();
    }

    public class ViewHolder_Without extends RecyclerView.ViewHolder{
        @BindView(R.id.ivProfileImage) ImageView ivProfileImage;
        @BindView(R.id.iv_reply) ImageButton iv_reply;
        @BindView(R.id.iv_retweet) ImageButton iv_retweet;
        @BindView(R.id.iv_like) ImageButton iv_like;

        @BindView(R.id.tv_name) TextView tv_name;
        @BindView(R.id.tvScreenName) TextView tvScreenName;
        @BindView(R.id.tvBody) TextView tvBody;
        @BindView(R.id.tvTimestamp) TextView tvTimestamp;

        @BindView(R.id.tv_reply) TextView tv_reply;
        @BindView(R.id.tv_retweet) TextView tv_retweet;
        @BindView(R.id.tv_like) TextView tv_like;

        @BindView(R.id.container) RelativeLayout container;

        public ViewHolder_Without(@NonNull View itemView) {
            super(itemView);

            ButterKnife.bind(this,itemView);
        }

        public void bind(final Tweet tweet) {

            tvScreenName.setText("@"+tweet.user.getScreenName());
            tvBody.setText(tweet.getBody());
            tvTimestamp.setText(tweet.getFormattedTimestamp());

            tv_retweet.setText(tweet.getRetweet_count());
            tv_reply.setText(tweet.getReply_count());
            tv_like.setText(tweet.getFavorite_count());
            tv_name.setText(tweet.user.getName());

            GlideApp.with(context)
                    .load(tweet.user.getProfileImageUrl())
                    .transform(new CircleCrop())
                    .into(ivProfileImage);

                container.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(context,tweet.getType(),Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(context, Detail_tweetActivity.class);

                    intent.putExtra("tweet", Parcels.wrap(tweet));

                    context.startActivity(intent);
                }
            });
        }
    }

    public class ViewHolder_With_Image extends RecyclerView.ViewHolder{

        @BindView(R.id.ivProfileImage) ImageView ivProfileImage;
        @BindView(R.id.iv_reply) ImageButton iv_reply;
        @BindView(R.id.iv_retweet) ImageButton iv_retweet;
        @BindView(R.id.iv_like) ImageButton iv_like;
        @BindView(R.id.iv_Image_Tweet) ImageView iv_Image_Tweet;

        @BindView(R.id.tv_name) TextView tv_name;
        @BindView(R.id.tvScreenName) TextView tvScreenName;
        @BindView(R.id.tvBody) TextView tvBody;
        @BindView(R.id.tvTimestamp) TextView tvTimestamp;

        @BindView(R.id.tv_reply) TextView tv_reply;
        @BindView(R.id.tv_retweet) TextView tv_retweet;
        @BindView(R.id.tv_like) TextView tv_like;

        @BindView(R.id.container) RelativeLayout container;


        public ViewHolder_With_Image(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this,itemView);
        }

        public void bind(final Tweet tweet) {
            tvScreenName.setText("@"+tweet.user.getScreenName());
            tvBody.setText(tweet.getBody());
            tvTimestamp.setText(tweet.getFormattedTimestamp());
            tv_name.setText(tweet.user.getName());

            tv_retweet.setText(tweet.getRetweet_count());
            tv_reply.setText(tweet.getReply_count());
            tv_like.setText(tweet.getFavorite_count());

            GlideApp.with(context)
                    .load(tweet.user.getProfileImageUrl())
                    .transform(new CircleCrop())
                    .into(ivProfileImage);

            GlideApp.with(context)
                    .load(tweet.media_url)
                    .into(iv_Image_Tweet);

            container.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(context,tweet.getType(),Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(context, Detail_tweetActivity.class);

                    intent.putExtra("tweet", Parcels.wrap(tweet));

                    context.startActivity(intent);
                }
            });

        }
    }

//    public class ViewHolder_With_Video extends RecyclerView.ViewHolder{
//
//        public ImageView ivProfileImage;
//        public ImageButton iv_like;
//        public ImageButton iv_retweet;
//        public ImageButton iv_reply;
//        public VideoView tweetVideoView;
//
//        public TextView tv_name;
//        public TextView tvScreenName;
//        public TextView tvBody;
//        public TextView tvTimestamp;
//
//        public TextView tv_reply;
//        public TextView tv_retweet;
//        public TextView tv_like;
//
//        public RelativeLayout container;
//
//
//        public ViewHolder_With_Video(@NonNull View itemView) {
//            super(itemView);
//            ivProfileImage = itemView.findViewById(R.id.ivProfileImage);
//            tvScreenName = itemView.findViewById(R.id.tvScreenName);
//            tvBody = itemView.findViewById(R.id.tvBody);
//            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
//            tv_name = itemView.findViewById(R.id.tv_name);
//
//            tv_reply = itemView.findViewById(R.id.tv_reply);
//            tv_retweet = itemView.findViewById(R.id.tv_retweet);
//            tv_like = itemView.findViewById(R.id.tv_like);
//
//            tweetVideoView = itemView.findViewById(R.id.tweetVideoView);
//            iv_reply = itemView.findViewById(R.id.iv_reply);
//            iv_retweet = itemView.findViewById(R.id.iv_retweet);
//            iv_like = itemView.findViewById(R.id.iv_like);
//
//            container = itemView.findViewById(R.id.container);
//        }
//
//        public void bind(final Tweet tweet) {
//            tvScreenName.setText(tweet.user.getScreenName());
//            tvBody.setText(tweet.getBody());
//            tvTimestamp.setText(tweet.getFormattedTimestamp());
//            tv_name.setText(tweet.user.getName());
//
//            tv_retweet.setText(tweet.getRetweet_count());
//            tv_reply.setText(tweet.getReply_count());
//            tv_like.setText(tweet.getFavorite_count());
//
//            GlideApp.with(context)
//                    .load(tweet.user.getProfileImageUrl())
//                    .transform(new CircleCrop())
//                    .into(ivProfileImage);
//
//            Uri uri = Uri.parse("/ui/wp-content/uploads/2016/04/"+tweet.getMedia_video_url());
//
//            tweetVideoView.setVideoURI(uri);
//
//            // create an object of media controller
//            MediaController mediaController = new MediaController(context);
//
//            // set media controller object for a video view
//            tweetVideoView.setMediaController(mediaController);
//
//            mediaController.show();
////            tweetVideoView.start();
//
//            container.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    Toast.makeText(context,tweet.getType(),Toast.LENGTH_LONG).show();
//                    Intent intent = new Intent(context, Detail_tweetActivity.class);
//
//                    intent.putExtra("tweet", Parcels.wrap(tweet));
//
//                    context.startActivity(intent);
//                }
//            });
//
//        }
//    }
}
