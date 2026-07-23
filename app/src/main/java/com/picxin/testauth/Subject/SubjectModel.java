package com.picxin.testauth.Subject;

import android.content.Context;
import android.widget.ImageView;

public class SubjectModel {

    private int id;
    private String subject_name;
    private String created;
    private String updated;
    private String imageUrl;

    public SubjectModel(int id, String subject_name, String created, String updated, String imageUrl){

        this.subject_name = subject_name;
        this.id = id;
        this.created = created;
        this.updated = updated;
        this.imageUrl = imageUrl;

    }


    public int getId() {
        return id;
    }

    public String getImageView() {
        return imageUrl;
    }

    public void setImageView(ImageView imageView) {
        this.imageUrl = imageUrl;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSubject_name() {
        return subject_name;
    }

    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    public String getUpdated() {
        return updated;
    }

    public void setUpdated(String updated) {
        this.updated = updated;
    }

    public void setSubject_name(String subject_name) {
        this.subject_name = subject_name;
    }


}
