from rest_framework.response import Response
from rest_framework.views import APIView
from rest_framework import status
from rest_framework.authtoken.models import Token
from rest_framework.permissions import IsAuthenticated


from user_app.api.serialization import RegistrationSerializer, LoginSerializer, ProfileSerializer

# class RegisterAPIView(APIView):
    
#     def post(self, request):
#         serializer = RegistrationSerializer(data = request.data)
#         if serializer.is_valid(raise_exception=True):
#             user = serializer.save()
            
#             return Response(
#                 {
#                     "status":True,
#                     "message":"Registration successful"
                    
#                 },
#                 status=status.HTTP_201_CREATED
#             )
        
#         return Response(
#             {
#                 "status": False,
#                 "message":serializer.errors
                    
#             },
#             status=status.HTTP_400_BAD_REQUEST
#         )
        
class RegisterAPIView(APIView):

    def post(self, request):
        serializer = RegistrationSerializer(data=request.data)
        serializer.is_valid(raise_exception=True)

        user = serializer.save()

        return Response(
            {
                "status": True,
                "message": "Registration successful",
                "data": {
                    "id": user.id,
                    "username": user.username,
                    "first_name": user.first_name,
                    "last_name": user.last_name,
                    "email": user.email,
                }
            },
            status=status.HTTP_201_CREATED
        )     
        
        
class LoginAPIView(APIView):   
    
    def post(self, request):
        serializer = LoginSerializer(data=request.data)
        
        if serializer.is_valid():
            user = serializer.validated_data["user"]
            token,  created = Token.objects.get_or_create(user=user)
            return Response(
                {
                    "status":True,
                    "message":"Login Successful",
                    "token":token.key
                },
                status=status.HTTP_200_OK
            )
        
        return Response(
            {
                "status":False,
                "error":serializer.errors
            },
            status=status.HTTP_400_BAD_REQUEST
        )    
            
            
class ProfileAPIView(APIView):
    permission_classes = [IsAuthenticated]
    
    
    def get(self, request):
        serializer = ProfileSerializer(request.user)
        
        
        print(request.auth)
        print(request.user)
        print(request.user.id)
        print(request.user.username)
        print(request.user.email)
        
        

        return Response(
            {
                "status": True,
                "data":serializer.data
            }
        )
        
        
    
    
          
   