package com.picxin.testauth.UserManage.Class;

import android.content.Context;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.JsonRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


public class UserClass {

    private Context context;
    private RequestQueue requestQueue;

    public UserClass(Context context){
        this.context = context;
        this.requestQueue = Volley.newRequestQueue(context);
    }





    public void Registration(
            JSONObject jsonObject,
            String url,
            Response.Listener<JSONObject> success,
            Response.ErrorListener error){

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                url,
                jsonObject,
                success,
                error);

        requestQueue.add(jsonObjectRequest);
    }


    public void LoginAPi(
            JSONObject jsonObject,
            String url,
            Response.Listener<JSONObject> success,
            Response.ErrorListener error){

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                url,
                jsonObject,
                success,
                error);

        requestQueue.add(jsonObjectRequest);
    }



    public void ProfileAPI(String token, String url, Response.Listener<JSONObject>success, Response.ErrorListener errorListener){

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET,
                url, null,
                success,
                errorListener
        ){

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {

                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Token "+ token);
                headers.put("Accept", "application/json");
                return headers;
            }
        };


        requestQueue.add(jsonObjectRequest);

    }

}
