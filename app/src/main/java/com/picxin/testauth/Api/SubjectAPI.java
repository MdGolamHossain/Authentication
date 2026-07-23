package com.picxin.testauth.Api;

import android.annotation.SuppressLint;
import android.content.Context;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.picxin.testauth.VolleyMultipartRequest;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class SubjectAPI {

    private Context context;

    private RequestQueue requestQueue;


    public SubjectAPI(Context context){
        this.context = context;

        this.requestQueue = Volley.newRequestQueue(context);
    }




    public void SubjectPostAPI(String token,
            JSONObject jsonObject,
            String url,
            Response.Listener<JSONObject> success,
            Response.ErrorListener error){


        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                url,
                jsonObject,
                success,
                error
        ){

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String,String> headers = new HashMap<>();

                headers.put("Authorization", "Token " + token);
                headers.put("Accept", "application/json");
                return headers;
            }
        };


        requestQueue.add(jsonObjectRequest);

    }


    public void SubjectGetAPI(String token,
                               String url,
                               Response.Listener<JSONObject> success,
                               Response.ErrorListener error){


        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                success,
                error
        ){

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String,String> headers = new HashMap<>();

                headers.put("Authorization", "Token " + token);
                headers.put("Accept", "application/json");
                return headers;
            }
        };


        requestQueue.add(jsonObjectRequest);

    }


    @SuppressLint("NotConstructor")
    public void SubjectAPI(
            String url,
            Response.Listener<JSONObject> success,
            Response.ErrorListener error){


        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                success,
                error
        );

        requestQueue.add(jsonObjectRequest);

    }
    public void SubjectMultipartPostAPI(
            String token,
            String subjectName,
            byte[] imageData,
            String url,
            Response.Listener<NetworkResponse> success,
            Response.ErrorListener error
    ) {

        VolleyMultipartRequest volleyMultipartRequest =
                new VolleyMultipartRequest(
                        Request.Method.POST,
                        url,
                        success,
                        error
                ) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {

                        Map<String, String> params = new HashMap<>();

                        params.put("subject_name", subjectName);

                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() throws AuthFailureError {

                        Map<String, DataPart> params = new HashMap<>();

                        long imageName = System.currentTimeMillis();

                        params.put(
                                "image",
                                new DataPart(
                                        imageName + ".jpg",
                                        imageData,
                                        "image/jpeg"
                                )
                        );



                        return params;
                    }

                    @Override
                    public Map<String, String> getHeaders() throws AuthFailureError {

                        Map<String, String> headers = new HashMap<>();

                        headers.put("Authorization", "Token " + token);
                        headers.put("Accept", "application/json");

                        return headers;
                    }

                };

        requestQueue.add(volleyMultipartRequest);

    }
}
