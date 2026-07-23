from rest_framework import serializers

from subject_app.models import Subject


class MySubjectSerializer(serializers.ModelSerializer):
    class Meta:
        model = Subject
        fields = [
            "id",
            "subject_name",
            "image",
            "created",
            "updated",
        ]
        
        read_only_fields = [
            "id",
            "created",
            "updated",
        ]
    
    def validate_subject_name(self, value):
        
        if len(value) < 4:
            
            raise serializers.ValidationError(
                {
                    "Subject Name Must be at least 4 characters"
                }
            )
            
        return value   
    
    
    
class SubjectSerializer(serializers.ModelSerializer):
    
    class Meta:
        model = Subject
        
        fields = "__all__"
        
        
    
        
        