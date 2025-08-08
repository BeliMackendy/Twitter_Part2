package com.codepath.apps.restclienttemplate;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.codepath.apps.restclienttemplate.models.Tweet;
import com.codepath.apps.restclienttemplate.models.User;
import com.loopj.android.http.JsonHttpResponseHandler;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.parceler.Parcels;

import butterknife.BindView;
import butterknife.ButterKnife;
import cz.msebera.android.httpclient.Header;

public class TweetComposeActivity extends AppCompatActivity {
    final static int Max_Tweet_length = 140;
    TwitterClient client;

    @BindView(R.id.etTweet)
    TextView etTweet;

    @BindView(R.id.tvusername)
    TextView tvusername;

    @BindView(R.id.tvuserscreenName)
    TextView tvuserscreenName;

    @BindView(R.id.btTweet)
    Button btTweet;

    @BindView(R.id.ivProfileImage)
    ImageView ivProfileImage;

    @BindView(R.id.ivclose)
    ImageView ivclose;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tweet_compose);



        client = TwitterApp.getRestClient(this);
        ButterKnife.bind(this);


        String user_profile_image_url = getIntent().getStringExtra("user_profile_image_url");
        String user_screenName = getIntent().getStringExtra("user_screenName");
        String username = getIntent().getStringExtra("username");

        Log.d("username",user_screenName);

        tvusername.setText(username);
        tvuserscreenName.setText("@"+user_screenName);

        GlideApp.with(this)
                .load(user_profile_image_url)
                .transform(new CircleCrop())
                .into(ivProfileImage);

        ivclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(TweetComposeActivity.this,TimelineActivity.class);
                startActivity(i);
            }
        });

        btTweet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String contentTweet = etTweet.getText().toString();

                if(contentTweet.isEmpty()){
                    Toast.makeText(TweetComposeActivity.this,"Votre Tweet est vide",Toast.LENGTH_SHORT).show();
                    return;
                }

                if (contentTweet.length()>Max_Tweet_length){
                    Toast.makeText(TweetComposeActivity.this,"Votre Tweet est trop long",Toast.LENGTH_SHORT).show();
                    return;
                }

                client.composeTweet(contentTweet, new JsonHttpResponseHandler(){
                    @Override
                    public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                        Log.d("tweet",response.toString());

                            Intent data = new Intent(TweetComposeActivity.this,TimelineActivity.class);

                            setResult(RESULT_OK, data);

                            finish();
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {
                        Log.d("TwitterClient","Error "+responseString);
                    }
                });
            }
        });
    }
}
