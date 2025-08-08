package com.codepath.apps.restclienttemplate.models;

import com.codepath.apps.restclienttemplate.TimeFormatter;

import org.json.JSONException;
import org.json.JSONObject;
import org.parceler.Parcel;

@Parcel
public class Tweet {
    private String body;
    private String createAt;
    private int retweet_count;
    private int favorite_count;
    private int reply_count;
    private long uid;

    public String media_url;
    public String type;

//    public String media_video_url;
//    public String type_video;

    public Tweet() {
    }

    public User user;

    public String getBody() {
        return body;
    }

    public String getCreateAt() {
        return createAt;
    }

    public long getUid() {
        return uid;
    }

    public String getMedia_url() {
        return media_url;
    }

    public String getType() {
        return type;
    }

    public String getRetweet_count() {
        return String.valueOf(retweet_count);
    }

    public String getFavorite_count() {
        return String.valueOf(favorite_count);
    }

    public String getReply_count() {
        return String.valueOf(reply_count);
    }

//    public String getMedia_video_url() {
//        return media_video_url;
//    }
//
//    public String getType_video() {
//        return type_video;
//    }

    public String getFormattedTimestamp()
    {
        return TimeFormatter.getTimeDifference(createAt);
    }

    public static Tweet fromJson(JSONObject jsonObject) throws JSONException {
        Tweet tweet = new Tweet();
        tweet.body = jsonObject.getString("text");
        tweet.createAt = jsonObject.getString("created_at");
        tweet.retweet_count = jsonObject.getInt("retweet_count") ;
        tweet.favorite_count = jsonObject.getInt("favorite_count");
//        tweet.reply_count = jsonObject.getInt("reply_count");
        tweet.uid = jsonObject.getLong("id");
        tweet.user = User.fromJson(jsonObject.getJSONObject("user"));
        JSONObject jsonObject1 = jsonObject.getJSONObject("entities");
//        JSONObject jsonObject2 = jsonObject.getJSONObject("extended_entities");

        if(jsonObject1.has("media")){
            tweet.type = jsonObject1.getJSONArray("media").getJSONObject(0).getString("type");
            tweet.media_url = jsonObject1.getJSONArray("media").getJSONObject(0).getString("media_url");
        }
        else
        {
            tweet.type = null;
            tweet.media_url = null;
        }

//        if(jsonObject2.has("media")){
//            tweet.type_video = jsonObject2.getJSONArray("media").getJSONObject(0).getString("type");
//            tweet.media_video_url = jsonObject2.getJSONArray("media").getJSONObject(0).getString("media_url");
//        }
//        else
//        {
//            tweet.type_video = null;
//            tweet.media_url = null;
//        }

        return tweet;
    }
}
