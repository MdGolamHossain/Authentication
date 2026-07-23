from rest_framework import serializers
from django.contrib.auth.models import User
from django.contrib.auth import authenticate


class RegistrationSerializer(serializers.Serializer):
    first_name = serializers.CharField(max_length=150)
    last_name = serializers.CharField(max_length=150)
    username = serializers.CharField(max_length=150)
    email = serializers.EmailField()

    password = serializers.CharField(write_only=True)
    confirm_password = serializers.CharField(write_only=True)
    
    def validate(self, data):
        
        if data["password"] !=data["confirm_password"]:
            raise serializers.ValidationError({
                "confirm_password": "Password and Confirm Password do not match"
            })
            
        # if User.objects.filter(username=data["username"]).exists():
        #     raise serializers.ValidationError({
        #         "username":"This username is already taken"
        #     })
        # if User.objects.filter(email=data["email"]).exists():
        #     raise serializers.ValidationError({
        #         "email":"This email is already registered"
        #     })    
        
        
        return data
    
    def validate_username(self, value):
        
        
        if User.objects.filter(username=value.strip()).exists():
            raise serializers.ValidationError(
                {
                    "username":"This username is already taken"
                }
            )
        
        if len(value) < 4:
            raise serializers.ValidationError(
                {
                    "username":"Username at list 5 char"
                }
            )
            
        return value
    
    
    def validate_email(self, value):
        
        
        email = value.lower().strip()
        if User.objects.filter(email=email).exists():
            raise serializers.ValidationError(
                {
                    "email": "This email is already registered"
                }
            )    
        return email
    
    
    
    
    
    def create(self, validated_data):
        validated_data.pop("confirm_password")
        
        user = User.objects.create_user(
            username=validated_data["username"],
            first_name=validated_data["first_name"],
            last_name=validated_data["last_name"],
            email=validated_data["email"],
            password=validated_data["password"],
        
        )
        return user
    


class LoginSerializer(serializers.Serializer):
      username = serializers.CharField()
      password = serializers.CharField(
          write_only=True,
          style={"input_type":"password"}
          )
      
      
      def validate(self, data):
          
          
        #   if not user.is_active:
        #       raise serializers.ValidationError(
        #           {
        #               "This account is inactive. "
        #           }
        #       )
          
          
          user = authenticate(
              username=data["username"],
              password=data["password"]
          )
          
          if user is None:
              raise serializers.ValidationError({
                  "message":"Invalid username or password. "
              })
              
          data["user"] = user  
          
          return data
      
      
      

class ProfileSerializer(serializers.Serializer):
    id = serializers.IntegerField(read_only=True)
    first_name = serializers.CharField(read_only=True)
    last_name = serializers.CharField(read_only=True)
    username = serializers.CharField(read_only=True)
    email = serializers.EmailField(read_only=True)
    