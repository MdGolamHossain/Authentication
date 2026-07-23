package com.picxin.testauth.Subject;

import static android.view.View.VISIBLE;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.picxin.testauth.Api.SubjectAPI;
import com.picxin.testauth.UserManage.Class.UserClass;
import com.picxin.testauth.Utill.ApiUrl;
import com.picxin.testauth.R;
import com.picxin.testauth.databinding.ActivityOwnSubjectGetPostBinding;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class OwnSubjectGetPostActivity extends AppCompatActivity {

    ActivityOwnSubjectGetPostBinding binding;
    SharedPreferences sharedPreferences;
    String token;

    List<SubjectModel> list = new ArrayList<>();
    private SubjectAPI subjectAPI;
    private SubjectModel model;
    private MySubjectAdapter adapter;
    private Bitmap bitmap;
    private Uri selectedImageUri;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityOwnSubjectGetPostBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        sharedPreferences = getSharedPreferences(getString(R.string.app_name), MODE_PRIVATE);

        token = sharedPreferences.getString(getString(R.string.token), "token");

        subjectAPI = new SubjectAPI(OwnSubjectGetPostActivity.this);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });





        // Upload image
        binding.selectImageId.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                galaryLauncer.launch(intent);
            }
        });




        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
         adapter = new MySubjectAdapter(this, list);
        binding.tvBook.setLayoutManager(layoutManager);
        binding.tvBook.setAdapter(adapter);


        getSubjectList();


        binding.btnPost.setOnClickListener(v -> {
            byte[] imageData = getImageData(selectedImageUri);
            String subject_name = binding.etSubject.getText().toString();

            //postSubject(subject_name);
            postSubjectImage(subject_name, imageData);

        });

















    }// OnCreate bundle end here

    private void postSubjectImage(String subjectName, byte[] imageData) {


        subjectAPI.SubjectMultipartPostAPI(

                token,
                subjectName,
                imageData,
                ApiUrl.SUBJECT_POST,

                response -> {

                    String result = new String(response.data);

                    Log.d("UPLOAD_RESPONSE", result);

                },

                error -> {

                    error.printStackTrace();

                }

        );



    }


    ActivityResultLauncher<Intent> galaryLauncer = registerForActivityResult(new
            ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult result) {

            if(result.getResultCode() == Activity.RESULT_OK){

                Intent intent = result.getData();

                selectedImageUri = intent.getData();
                try {
                    bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(),selectedImageUri);

                    binding.tvImage.setImageBitmap(bitmap);
                    binding.selectImageId.setText("✔ Choose a New Photo");
                    byte[] imageData = getImageData(selectedImageUri);

                    Log.d("IMAGE_SIZE", imageData.length + "");

                } catch (IOException e) {
                    throw new RuntimeException(e); }
            }
        }
    });// ActivityResultLauncher end here ===================================

    private byte[] getImageData(Uri uri){

        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
            int bufferSize = 1023;

            byte[] buffer = new byte[bufferSize];

            int len;

            while ((len = inputStream.read(buffer)) !=-1){
                byteBuffer.write(buffer, 0, len);
            }

            return byteBuffer.toByteArray();

        } catch (Exception e) {
            e.printStackTrace();
        }


        return null;
    }
    private void getSubjectList() {

        binding.progressbarId.setVisibility(VISIBLE);
        list.clear();

        subjectAPI.SubjectGetAPI(
                token,
                ApiUrl.SUBJECT_GET,

                success->{

                    binding.progressbarId.setVisibility(View.GONE);

                    try {
                        boolean status = success.getBoolean("status");

                        if(status){

                            JSONArray jsonArray = success.getJSONArray("data");

                            for(int i = 0; i<jsonArray.length(); i++){
                                JSONObject jsonObject = jsonArray.getJSONObject(i);
                                int id = jsonObject.getInt("id");
                                String subjectName = jsonObject.getString("subject_name");
                                String created = jsonObject.getString("created");
                                String updated = jsonObject.getString("updated");
                                String image = jsonObject.getString("image");

                                list.add(new SubjectModel(id, subjectName,created,updated, image));

                            }
                            adapter.notifyDataSetChanged();



                        }

                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                    Log.d("SUBJECT", success.toString());


                }, error->{

                    binding.progressbarId.setVisibility(View.GONE);

                    if (error.networkResponse != null) {

                        Log.d("STATUS", String.valueOf(error.networkResponse.statusCode));

                        String body = new String(error.networkResponse.data);

                        Log.d("SERVER_ERROR", body);

                    } else {

                        Log.d("VOLLEY", error.toString());

                    }

                });


    }

    private void postSubject(String subjectName) {

        binding.progressbarId.setVisibility(VISIBLE);


        JSONObject jsonObject = new JSONObject();

        try{
            jsonObject.put("subject_name", subjectName);

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        subjectAPI.SubjectPostAPI(
                token,
                jsonObject,
                ApiUrl.SUBJECT_POST,

                success->{
                    binding.progressbarId.setVisibility(View.GONE);

                    Log.d("SUBJECT_POST", success.toString());


                },error -> {

                    binding.progressbarId.setVisibility(View.GONE);

                    if (error.networkResponse != null) {

                        Log.d("STATUS", String.valueOf(error.networkResponse.statusCode));

                        String body = new String(error.networkResponse.data);

                        Log.d("SERVER_ERROR", body);

                    } else {

                        Log.d("VOLLEY", error.toString());

                    }
                }
        );







    }
}