package com.example.citytales.network;

import com.example.citytales.models.Story;
import com.example.citytales.models.User;


import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {

    // Test
    @GET("api/test")
    Call<ApiResponse<Object>> test();

    // Auth
    @POST("api/auth/register")
    Call<ApiResponse<Object>> register(@Body User user);

    @POST("api/auth/login")
    Call<ApiResponse<Object>> login(@Body User credentials);
    // Note: your login response may include token inside data map/object. Adjust parsing if needed.

    // Stories
    @GET("api/stories")
    Call<ApiResponse<List<Story>>> getStories(@Query("lat") Double lat,
                                              @Query("lng") Double lng,
                                              @Query("radius") Double radius,
                                              @Query("author") String author);

    @GET("api/stories/{id}")
    Call<ApiResponse<Story>> getStory(@Path("id") String id);

//    @DELETE("api/stories/{id}")
//    Call<ApiResponse<Object>> deleteStory(@Header("Authorization") String token,
//                                          @Path("id") String id);

    @Multipart
    @POST("api/stories")
    Call<ResponseBody> uploadStory(
            @Header("Authorization") String token,
            @Part("title") RequestBody title,
            @Part("description") RequestBody description,
            @Part("lat") RequestBody lat,
            @Part("lng") RequestBody lng,
            @Part("emotionTag") RequestBody emotionTag,
            @Part MultipartBody.Part media
    );

    @GET("api/stories/user/me")
    Call<ApiResponse<List<Story>>> getMyStories(
            @Header("Authorization") String token
    );

    @DELETE("api/stories/{id}")
    Call<ApiResponse<Void>> deleteStory(
            @Header("Authorization") String token,
            @Path("id") String storyId
    );





//    @FormUrlEncoded
//    @POST("/api/stories/direct")
//    Call<ApiResponse<Story>> createStoryDirect(
//            @Header("Authorization") String token,
//            @Field("title") String title,
//            @Field("description") String description,
//            @Field("lat") String lat,
//            @Field("lng") String lng,
//            @Field("emotionTag") String emotionTag,
//            @Field("imageUrl") String imageUrl,
//            @Field("publicId") String publicId
//    );


}
