from django.urls import path
from subject_app.api.views import SubjectListAPIView, SubjectCreateAPIView, MySubjectListAPIView

urlpatterns = [
    path("subjects/post/", SubjectCreateAPIView.as_view(), name='subject_post'),
    path("subjects/get/", MySubjectListAPIView.as_view(), name="user_subject"),
    path("subjects/", SubjectListAPIView.as_view(), name="subjects"),
    
]