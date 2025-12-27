package com.merion.retrofit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.concurrent.TimeUnit;

public class JsonPlaceholderServise {
    private Retrofit retrofit;
    private static JsonPlaceholderServise instance;
    private static final String Base_URL = "https://jsonplaceholder.typicode.com/";

    private JsonPlaceholderServise() {
        final OkHttpClient client = new OkHttpClient.Builder()
                .readTimeout(5, TimeUnit.SECONDS)
                .connectTimeout(5, TimeUnit.SECONDS)
                .build();

        retrofit = new Retrofit.Builder()
                .baseUrl(Base_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    public static JsonPlaceholderServise getInstance() {
        if (instance == null) {
            instance = new JsonPlaceholderServise();
        }
        return instance;
    }

    public JsonPlaceholderApi api(){
        return retrofit.create(JsonPlaceholderApi.class);
    }
}
