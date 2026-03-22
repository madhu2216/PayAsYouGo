This project implements a Pay-As-You-Go (PAYG) Solar System Backend where customers can purchase solar devices and pay in small installments (daily/weekly) 
until the total cost is completed.
1. Setup Instructions 
   Java 17  
   MySQL installed  
Access Swagger UI 
http://localhost:8090/swagger-ui/index.html 
2. API Documentation 
Customer APIs 
   POST /customers → Create customer  
   GET /customers/{id} → Get customer detail 
Device API 
   POST /devices → Register device  
   POST /devices/{id}/assign → Assign device to customer  
   GET /devices/{id}/status → Get device status  
Payment APIs 
   POST /payments → Make payment  
   GET /payments/{customerId} → Get payment history (paginated)  
   GET /payments/getPaidSummary/ /{customerId}→ Get customer totalpaid and 
balance details 
3. Architecture 
The application follows a layered architecture: 
Controller → Service → Repository → Database 
Explanation: 
  Controller: Handles HTTP requests  
  Service: Contains business logic  
  Repository: Handles DB operations  
  Entity: Represents database tables
4. Trade-offs 
  One customer → one device (simplified model)  
  Payment processing is synchronous  
  Device locking handled via scheduler instead of real-time events 
