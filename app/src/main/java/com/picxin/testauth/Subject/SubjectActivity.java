package com.picxin.testauth.Subject;

import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.picxin.testauth.Api.SubjectAPI;
import com.picxin.testauth.R;
import com.picxin.testauth.Utill.ApiUrl;
import com.picxin.testauth.databinding.ActivitySubjectBinding;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class SubjectActivity extends AppCompatActivity {

    ActivitySubjectBinding binding;

    List<SubjectModel> list = new ArrayList<>();
    private SubjectAPI subjectAPI;
    private SubjectModel model;
    private MySubjectAdapter adapter;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivitySubjectBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        subjectAPI = new SubjectAPI(SubjectActivity.this);



        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        adapter = new MySubjectAdapter(this, list);
        binding.tvBook.setLayoutManager(layoutManager);
        binding.tvBook.setAdapter(adapter);


        getSubjectList();





    }// OnCreate bundle end

    private void getSubjectList() {

        binding.progressbarId.setVisibility(VISIBLE);
        list.clear();

        subjectAPI.SubjectAPI(
                ApiUrl.SUBJECT,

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
}