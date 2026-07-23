package com.picxin.testauth.UserManage;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.picxin.testauth.Utill.ApiUrl;
import com.picxin.testauth.MainActivity;
import com.picxin.testauth.R;
import com.picxin.testauth.UserManage.Class.UserClass;
import com.picxin.testauth.databinding.ActivityLoginBinding;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {

    ActivityLoginBinding binding;
    UserClass userClass;

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        userClass = new UserClass(LoginActivity.this);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        sharedPreferences = getSharedPreferences(getString(R.string.app_name), MODE_PRIVATE);
        editor = sharedPreferences.edit();





        binding.tvLogin.setOnClickListener(v -> {
            String etUsername = binding.etUsername.getText().toString();
            String etPassword = binding.etPassword.getText().toString();


            Login(etUsername, etPassword);


        });


        binding.btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegistrationActivity.class));
            finish();
        });



    }// OnCreate bundle end here

    private void Login(String etUsername, String etPassword) {

        JSONObject jsonObject = new JSONObject();

        binding.progressbarId.setVisibility(VISIBLE);

        try {
            jsonObject.put("username", etUsername);
            jsonObject.put("password", etPassword);

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }


        userClass.LoginAPi(jsonObject, ApiUrl.LOGIN,
                success ->{

                    binding.progressbarId.setVisibility(GONE);
                    Log.d("DJANGO_SUCCESS", success.toString());



                    try {
                        boolean status = success.getBoolean("status");
                        String message = success.getString("message");
                        String token = success.getString("token");
                        Toast.makeText(this, ""+message, Toast.LENGTH_SHORT).show();

                        if(status){
                            Log.d("TOKEN", token);

                            editor.putString(getString(R.string.token), token);
                            editor.apply();

                            startActivity(new Intent(LoginActivity.this, MainActivity.class));
                            finish();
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