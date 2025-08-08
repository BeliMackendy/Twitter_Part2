package com.codepath.apps.restclienttemplate;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.codepath.apps.restclienttemplate.models.Tweet;

import org.parceler.Parcels;

public class Detail_tweetActivity extends AppCompatActivity {

    Tweet tweet;

    public ImageView ivProfileImage;
    public ImageButton iv_like;
    public ImageButton iv_retweet;
    public ImageButton iv_reply;
    public ImageView iv_Image_Tweet;

    public TextView tv_name;
    public TextView tvScreenName;
    public TextView tvBody;
    public TextView tvTimestamp;

    public TextView tv_reply;
    public TextView tv_retweet;
    public TextView tv_like;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_tweet);

        tweet = Parcels.unwrap(getIntent().getParcelableExtra("tweet"));

        ivProfileImage = findViewById(R.id.ivProfileImage);
        tvScreenName = findViewById(R.id.tvScreenName);
        tvBody = findViewById(R.id.tvBody);
        tvTimestamp = findViewById(R.id.tvTimestamp);
        tv_name = findViewById(R.id.tv_name);

        tv_reply = findViewById(R.id.tv_reply);
        tv_retweet = findViewById(R.id.tv_retweet);
        tv_like = findViewById(R.id.tv_like);

        iv_Image_Tweet = findViewById(R.id.iv_Image_Tweet);
        iv_reply = findViewById(R.id.iv_reply);
        iv_retweet = findViewById(R.id.iv_retweet);
        iv_like = findViewById(R.id.iv_like);

        tvScreenName.setText("@"+tweet.user.getScreenName());
        tvBody.setText(tweet.getBody());
        tvTimestamp.setText(tweet.getFormattedTimestamp());
        tv_name.setText(tweet.user.getName());

        tv_retweet.setText(tweet.getRetweet_count());
        tv_like.setText(tweet.getFavorite_count());
        tv_reply.setText(tweet.getReply_count());

        GlideApp.with(this)
                .load(tweet.user.getProfileImageUrl())
                .transform(new CircleCrop())
                .into(ivProfileImage);

        GlideApp.with(this)
                .load(tweet.media_url)
                .into(iv_Image_Tweet);


    }
}
