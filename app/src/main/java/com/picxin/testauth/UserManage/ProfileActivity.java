package com.picxin.testauth.UserManage;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.picxin.testauth.Utill.ApiUrl;
import com.picxin.testauth.R;
import com.picxin.testauth.UserManage.Class.UserClass;
import com.picxin.testauth.databinding.ActivityProfileBinding;

import org.json.JSONException;
import org.json.JSONObject;

public class ProfileActivity extends AppCompatActivity {


    ActivityProfileBinding binding;
    SharedPreferences sharedPreferences;

    private UserClass userClass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        userClass = new UserClass(ProfileActivity.this);




        sharedPreferences = getSharedPreferences(getString(R.string.app_name), MODE_PRIVATE);


        String token = sharedPreferences.getString(getString(R.string.token), "token");


        if(token.equals("token")){
            startActivity(new Intent(ProfileActivity.this, LoginActivity.class));
            finish();


        }
        else {

            getUserData(token);
        }





        Log.d("USER_TOKEN", token);










    }// OnCreate bundle end here

    private void getUserData(String token) {

        binding.progressbarId.setVisibility(VISIBLE);


        userClass.ProfileAPI(
                token,
                ApiUrl.PROFILE,
                success->{

                    binding.progressbarId.setVisibility(GONE);
                    Log.d("DJANGO_SUCCESS_DJANGO_SUCCESS", success.toString());




                    try {
                        boolean status = success.getBoolean("status");

                        if(status){
                            JSONObject jsonObject = success.getJSONObject("data");
                            Log.d("USER_DATA", jsonObject.toString());

                            String id = jsonObject.getString("id");
                            String first_name = jsonObject.getString("first_name");
                            String last_name = jsonObject.getString("last_name");
                            String username = jsonObject.getString("username");
                            String email = jsonObject.getString("email");



                            binding.tvId.setText(id);
                            binding.tvFirstName.setText(first_name);
                            binding.tvLastName.setText(last_name);
                            binding.tvUsername.setText(username);
                            binding.tvEmail.setText(email);


                        }





                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                },
                error -> {

                    binding.progressbarId.setVisibility(GONE);
                    if (error.networkResponse != null) {

                        Log.d("STATUS_CODE", String.valueOf(error.networkResponse.statusCode));

                        String body = new String(error.networkResponse.data);

                        Log.d("SERVER_ERROR", body);

                    } else {

                        Log.d("VOLLEY", error.toString());

                    }


                });





    }
}