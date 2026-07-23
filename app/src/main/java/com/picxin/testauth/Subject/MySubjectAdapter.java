package com.picxin.testauth.Subject;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.picxin.testauth.R;
import com.picxin.testauth.Utill.ApiUrl;

import java.util.ArrayList;
import java.util.List;

public class MySubjectAdapter extends RecyclerView.Adapter<MySubjectAdapter.ViewHolder> {

    private List<SubjectModel> subjectModelList;
    private  Context context;


    public MySubjectAdapter(Context context, List<SubjectModel> subjectModelList){
        this.context = context;
        this.subjectModelList = subjectModelList;

    }



    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View MyView = LayoutInflater.from(context).inflate(R.layout.book_item, parent, false);

        return new ViewHolder(MyView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        SubjectModel subject = subjectModelList.get(position);
        holder.id.setText(String.valueOf(subject.getId()));
        holder.subject_name.setText(subject.getSubject_name());
        holder.publish_date.setText(subject.getCreated());
        holder.update_date.setText(subject.getUpdated());

        Glide
                .with(context)
                .load(ApiUrl.BASE_DOMAIN + subject.getImageView())
                .into(holder.imageView);





    }

    @Override
    public int getItemCount() {
        return subjectModelList.size();
    }




    public class ViewHolder extends RecyclerView.ViewHolder{

        TextView id, subject_name, publish_date, update_date;
        ImageView imageView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            id = itemView.findViewById(R.id.id);
            subject_name = itemView.findViewById(R.id.tvSubjectName);
            publish_date = itemView.findViewById(R.id.tvName);
            update_date = itemView.findViewById(R.id.created);
            imageView = itemView.findViewById(R.id.imageView);


        }
    }



}
