//package com.example.citytales.network;
//
//import com.example.citytales.utils.Constants;
//
//import okhttp3.OkHttpClient;
//import okhttp3.logging.HttpLoggingInterceptor;
//import retrofit2.Retrofit;
//import retrofit2.converter.gson.GsonConverterFactory;
//
//public class ApiClient {
//    private static Retrofit retrofit;
//
//    public static ApiService getApiService() {
//        if (retrofit == null) {
//            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
//            logging.setLevel(HttpLoggingInterceptor.Level.BODY);
//
//            OkHttpClient client = new OkHttpClient.Builder()
//                    .addInterceptor(logging)
//                    .build();
//
//            retrofit = new Retrofit.Builder()
//                    .baseUrl(Constants.BASE_URL) // must include trailing slash in Constants
//                    .client(client)
//                    .addConverterFactory(GsonConverterFactory.create())
//                    .build();
//        }
//        return retrofit.create(ApiService.class);
//    }
//}


package com.example.citytales.network;

import com.example.citytales.utils.Constants;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static Retrofit retrofit;
    private static final String BASE_URL = "http://localhost:5000/";


    public static ApiService getApiService() {
        if (retrofit == null) {

            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)      // 🔥 FIX
                    .writeTimeout(30, TimeUnit.SECONDS)     // 🔥 FIX
                    .callTimeout(30, TimeUnit.SECONDS)      // 🔥 FIX
                    .build();

            retrofit = new Retrofit.Builder()
//                    .baseUrl(Constants.BASE_URL)
                    .baseUrl(BASE_URL)
                    .client(client)                         // 🔥 Important
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiService.class);
    }
}
