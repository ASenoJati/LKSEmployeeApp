package com.example.lksemployeeapp.Handler;

import android.os.AsyncTask;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpRequest extends AsyncTask<String, Void, HttpResponse> {
    private String url;
    private String method;
    private String propertyKey;
    private String propertyValue;
    private HttpURLConnection httpURLConnection;

    public HttpRequest(String url, String method) {
        this.url = "http://10.0.2.2:3000" + url;
        this.method = method;
        this.propertyValue = propertyValue;

        try {
            this.httpURLConnection = (HttpURLConnection) new URL(this.url).openConnection();
            this.httpURLConnection.setRequestMethod(this.method);
            this.httpURLConnection.setRequestProperty("Content-Type", "application/json");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected HttpResponse doInBackground(String... strings) {
        if (strings.length > 0) {
            try {
                DataOutputStream writer = new DataOutputStream(this.httpURLConnection.getOutputStream());
                writer.writeBytes(strings[0]);
                writer.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        StringBuilder result = new StringBuilder();
        BufferedReader reader;
        Integer responseCode = 200;

        try {
            responseCode = this.httpURLConnection.getResponseCode();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            reader = new BufferedReader(new InputStreamReader(this.httpURLConnection.getInputStream()));
        } catch (IOException e) {
            reader = new BufferedReader(new InputStreamReader(this.httpURLConnection.getErrorStream()));
        }

        try {
            result.append(reader.readLine());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return new HttpResponse(responseCode, result.toString());
    }
}
