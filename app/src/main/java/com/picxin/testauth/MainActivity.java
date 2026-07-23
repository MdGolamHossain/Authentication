package com.picxin.testauth;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PostProcessor;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.picxin.testauth.Subject.OwnSubjectGetPostActivity;
import com.picxin.testauth.Subject.SubjectActivity;
import com.picxin.testauth.UserManage.LoginActivity;
import com.picxin.testauth.UserManage.ProfileActivity;
import com.picxin.testauth.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    SharedPreferences sharedPreferences;
    String token;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        sharedPreferences = getSharedPreferences(getString(R.string.app_name), MODE_PRIVATE);


         token = sharedPreferences.getString(getString(R.string.token), "token");


        if(token.equals("token")){
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();


        }


        binding.Login.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, LoginActivity.class));

        });

        binding.profile.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProfileActivity.class));

        });

        binding.post.setOnClickListener(v -> {

            if(!token.equals("token")){
                startActivity(new Intent(MainActivity.this, OwnSubjectGetPostActivity.class));
            }else{
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }


        });

        binding.subjectList.setOnClickListener(v -> {

            startActivity(new Intent(MainActivity.this, SubjectActivity.class));

        });




       // Log.d("USER_TOKEN", token);
      //  startActivity(new Intent(MainActivity.this, ProfileActivity.class));








    }// OnCreate bundle end here
}