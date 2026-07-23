from django.db import models

from django.contrib.auth.models import User

# Create your models here.


class Subject(models.Model):
    subject_name = models.CharField(max_length=100)
    image = models.ImageField(upload_to="subjects/", null=True, blank=True)
    
    created_by = models.ForeignKey(User, on_delete=models.CASCADE, related_name='subjects')
    created = models.DateTimeField(auto_now_add=True)
    updated = models.DateTimeField(auto_now=True)
    
    
    def __str__(self):
        return self.subject_name
