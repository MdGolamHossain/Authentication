package com.picxin.testauth.UserManage;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.picxin.testauth.Utill.ApiUrl;
import com.picxin.testauth.R;
import com.picxin.testauth.UserManage.Class.UserClass;
import com.picxin.testauth.databinding.ActivityRegistrationBinding;

import org.json.JSONException;
import org.json.JSONObject;

public class RegistrationActivity extends AppCompatActivity {

    ActivityRegistrationBinding binding;
    UserClass userClass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityRegistrationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        userClass = new UserClass(RegistrationActivity.this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        binding.btnRegister.setOnClickListener(v -> {



            String etFirstName = binding.etFirstName.getText().toString().strip();
            String etLastName = binding.etLastName.getText().toString();
            String etUsername = binding.etUsername.getText().toString();
            String etPassword = binding.etPassword.getText().toString();
            String etConfirmPassword = binding.etConfirmPassword.getText().toString();
            String etEmail = binding.etEmail.getText().toString();



            Registration(etFirstName, etLastName,etUsername,etPassword,etConfirmPassword,etEmail);

        });


        binding.tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(RegistrationActivity.this, LoginActivity.class));
            finish();
        });



    }// OnCrete bundle end here

    private void Registration(String etFirstName, String etLastName, String etUsername,
                              String etPassword, String etConfirmPassword, String etEmail) {

        binding.progressbarId.setVisibility(VISIBLE);


        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("first_name", etFirstName);
            jsonObject.put("last_name", etLastName);
            jsonObject.put("username", etUsername);
            jsonObject.put("password", etPassword);
            jsonObject.put("confirm_password", etConfirmPassword);
            jsonObject.put("email", etEmail);

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        userClass.Registration(jsonObject, ApiUrl.REGISTER,
                success ->{

                    binding.progressbarId.setVisibility(GONE);
                    Log.d("DJANGO_SUCCESS", success.toString());

                    try {
                        boolean status = success.getBoolean("status");
                        String message = success.getString("message");

                        Toast.makeText(this, ""+message, Toast.LENGTH_SHORT).show();

                        if(status){
                            startActivity(new Intent(RegistrationActivity.this, LoginActivity.class));
                            finish();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }


                }, error -> {

                    binding.progressbarId.setVisibility(View.GONE);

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