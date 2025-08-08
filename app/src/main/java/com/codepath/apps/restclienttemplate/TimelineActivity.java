package com.codepath.apps.restclienttemplate;

import android.content.Intent;
import android.support.annotation.Nullable;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import com.codepath.apps.restclienttemplate.models.Tweet;
import com.codepath.apps.restclienttemplate.models.User;
import com.loopj.android.http.JsonHttpResponseHandler;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.parceler.Parcels;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;


public class TimelineActivity extends AppCompatActivity {

    private TwitterClient client;
    private TweetsAdapter adapter;
    private List<Tweet> tweets;
    private RecyclerView rvTweets;
    private SwipeRefreshLayout swipeContainer;

    String username;
    String user_profile_image_url;
    String user_screenName;

    private final int REQUEST_CODE = 20;

    private Toolbar toolbar;

    private long last_id;

    private EndlessRecyclerViewScrollListener scrollListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timeline);

        LinearLayoutManager layoutManager= new LinearLayoutManager(this);
        toolbar = findViewById(R.id.toolbar);



        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayShowHomeEnabled(true);
        getSupportActionBar().setTitle("");
//        getSupportActionBar().setLogo(R.drawable.ic_launcher_twitter_round);
        getSupportActionBar().setDisplayUseLogoEnabled(true);

        client = TwitterApp.getRestClient(this);

        tweets = new ArrayList<>();
        adapter = new TweetsAdapter(this,tweets);

        rvTweets = findViewById(R.id.rvTweets);
        rvTweets.setLayoutManager(layoutManager);
        rvTweets.setAdapter(adapter);
        swipeContainer = findViewById(R.id.swipeContainer);

        swipeContainer.setColorSchemeResources(android.R.color.holo_blue_bright,
                android.R.color.holo_green_light,
                android.R.color.holo_orange_light,
                android.R.color.holo_red_light);


        populateHomeTimeline();

        populateUserTimeline();

        swipeContainer.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                populateHomeTimeline();
            }
        });

        scrollListener =  new EndlessRecyclerViewScrollListener(layoutManager) {
            @Override
            public void onLoadMore(int page, int totalItemsCount, RecyclerView view) {
                loadNextDataFromApi(last_id);
            }
        };
        rvTweets.addOnScrollListener(scrollListener);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if(item.getItemId() == R.id.tweet_compose)
        {
            Intent i = new Intent(this,TweetComposeActivity.class);

            i.putExtra("username",username);
            i.putExtra("user_profile_image_url",user_profile_image_url);
            i.putExtra("user_screenName",user_screenName);

            startActivityForResult(i, REQUEST_CODE);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == REQUEST_CODE && resultCode == RESULT_OK) {
            populateHomeTimeline();
        }
    }

    private void loadNextDataFromApi(long page) {

        client.getNextPageOfTweets(new JsonHttpResponseHandler(){
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONArray response) {
                try {
                    last_id = response.getJSONObject(0).getLong("id");
                }
                catch (JSONException e) {
                    e.printStackTrace();
                }
                for (int i=0; i<response.length(); i++){
                    try {
                        JSONObject jsonObject = response.getJSONObject(i);
                        if(jsonObject.getLong("id") < last_id)
                        {
                            last_id = jsonObject.getLong("id");
                        }
                        Tweet tweet =Tweet.fromJson(jsonObject);

                        adapter.addTweet(tweet);

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }

                adapter.notifyDataSetChanged();

                scrollListener.resetState();

            }
        },page);
    }

    private void populateHomeTimeline() {
        client.getHomeTimeline(new JsonHttpResponseHandler(){
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONArray response) {

                List<Tweet> TweetToAdd = new ArrayList<>();

                try {
                    last_id = response.getJSONObject(0).getLong("id");
                }
                catch (JSONException e) {
                    e.printStackTrace();
                }
                for (int i=0; i<response.length(); i++){
                    try {
                        JSONObject jsonObject = response.getJSONObject(i);

                        if(jsonObject.getLong("id") < last_id)
                        {
                            last_id = jsonObject.getLong("id");
                        }

                        Tweet tweet =Tweet.fromJson(jsonObject);

                        TweetToAdd.add(tweet);

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                adapter.clear();

                adapter.addTweets(TweetToAdd);

                swipeContainer.setRefreshing(false);
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {
               Log.e("TwitterClient ",responseString);
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Log.e("TwitterClient ",errorResponse.toString());
            }
        });
    }

    private void populateUserTimeline() {
        client.getUser_timeline(new JsonHttpResponseHandler(){
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONArray response) {
//                Log.d("User",response.toString());
                try {
                    JSONObject jsonObject = response.getJSONObject(0);
                    JSONObject jsonObject1 = jsonObject.getJSONObject("user");

                    username = jsonObject1.getString("name");
                    user_profile_image_url = jsonObject1.getString("profile_image_url");
                    user_screenName = jsonObject1.getString("screen_name");

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, String responseString, Throwable throwable) {
                Log.e("TwitterClient ",responseString);
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Log.e("TwitterClient ",errorResponse.toString());
            }
        });
    }
}
