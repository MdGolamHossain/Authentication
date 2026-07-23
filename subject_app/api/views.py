from rest_framework.views import APIView
from rest_framework.response import Response
from rest_framework import status
from rest_framework.permissions import IsAuthenticated

from subject_app.models import Subject
from subject_app.api.serializer import MySubjectSerializer, SubjectSerializer



class SubjectCreateAPIView(APIView):
    permission_classes = [IsAuthenticated]
    
    
    def post(self, request):
        print(request.data)
        print(request.FILES)
        serializer = MySubjectSerializer(data=request.data)
        
        if serializer.is_valid():
            
            serializer.save(created_by=request.user)
            
            return Response(
                {
                    "status":True,
                    "message":"Subject Created Successfully",
                    "data":serializer.data
                },
                status=status.HTTP_201_CREATED
                
            )
        return Response(
            {
                "status":False,
                "error":serializer.errors
            },
            status=status.HTTP_400_BAD_REQUEST
        )
        
class MySubjectListAPIView(APIView):      
    permission_classes = [IsAuthenticated] 
    
    def get(self, request):
        
        subject = request.user.subjects.all()
       # total = subject.count()
        
        serilizer = MySubjectSerializer(subject, many=True)
        
        return Response(
            {
                "status":True,
                "data":serilizer.data,
               # "total": total
            }
        )
         
        
        
        

class SubjectListAPIView(APIView):
    
    
    def get(self, request):
        
        subject = Subject.objects.all()
        serializer = SubjectSerializer(subject, many=True)
        
        return Response(
            {
                "status":True,
                "data": serializer.data
            }
        )      
            
    
    