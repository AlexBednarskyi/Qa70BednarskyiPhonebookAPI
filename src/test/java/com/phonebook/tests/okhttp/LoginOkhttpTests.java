package com.phonebook.tests.okhttp;

import com.google.gson.Gson;
import com.phonebook.dto.AuthRequestDto;
import com.phonebook.dto.ErrorDto;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class LoginOkhttpTests {

    OkHttpClient client = new OkHttpClient();
    Gson gson = new Gson();

    public static final MediaType JSON =
            MediaType.get("application/json; charset=utf-8");

    private static final String LOGIN_URL =
            "https://contactapp-telran-backend.herokuapp.com/v1/user/login/usernamepassword";

    @Test
    public void loginSuccess() throws IOException {

        AuthRequestDto auth = AuthRequestDto.builder()
                .username("mitycan38@gmail.com")
                .password("Pp1234567!")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(auth), JSON);

        Request request = new Request.Builder()
                .url(LOGIN_URL)
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            Assert.assertEquals(response.code(), 200);
            Assert.assertTrue(response.isSuccessful());
        }
    }

    @Test
    public void loginWithWrongEmail() throws IOException {

        AuthRequestDto auth = AuthRequestDto.builder()
                .username("mitycan38gmail.com")
                .password("Pp1234567!")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(auth), JSON);

        Request request = new Request.Builder()
                .url(LOGIN_URL)
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {

            Assert.assertEquals(response.code(), 401);

            String respJson = response.body().string();
            ErrorDto errorDto = gson.fromJson(respJson, ErrorDto.class);

            Assert.assertEquals(
                    errorDto.getMessage(),
                    "Login or Password incorrect"
            );

        }
    }
}
