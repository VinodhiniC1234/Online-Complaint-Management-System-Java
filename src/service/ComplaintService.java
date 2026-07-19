package service;


import java.util.ArrayList;


import model.Complaint;
import model.ComplaintCategory;
import model.ComplaintPriority;
import model.ComplaintStatus;


import repository.ComplaintRepository;



public class ComplaintService {



    private ComplaintRepository complaintRepository;


    private int complaintCounter = 1001;



    public ComplaintService(){


        complaintRepository = new ComplaintRepository();


    }





    // Submit complaint


    public Complaint submitComplaint(
            int userId,
            String title,
            String description,
            ComplaintCategory category,
            ComplaintPriority priority
    ){



        String complaintId =
                "CMP" + complaintCounter++;



        Complaint complaint =
                new Complaint(
                        complaintId,
                        userId,
                        title,
                        description,
                        category,
                        priority
                );



        complaintRepository.saveComplaint(complaint);



        System.out.println(
                "Generated Complaint ID : "
                + complaintId
        );



        return complaint;


    }





    // View all complaints


    public void viewAllComplaints(){


        ArrayList<Complaint> complaints =
                complaintRepository.getAllComplaints();



        if(complaints.isEmpty()){


            System.out.println("No complaints available");


            return;

        }



        for(Complaint complaint : complaints){


            System.out.println("----------------------");

            System.out.println(complaint);


        }


    }






    // View user complaints


    public void viewUserComplaints(int userId){



        ArrayList<Complaint> complaints =
                complaintRepository.findByUserId(userId);



        if(complaints.isEmpty()){


            System.out.println("No complaints found");


            return;

        }




        for(Complaint complaint : complaints){


            System.out.println("----------------------");

            System.out.println(complaint);


        }



    }






    // Update complaint status


    public boolean updateStatus(
            String complaintId,
            ComplaintStatus status
    ){



        Complaint complaint =
                complaintRepository.findById(complaintId);



        if(complaint!=null){



            complaint.setStatus(status);



            return true;


        }



        return false;


    }







    // Assign complaint


    public boolean assignComplaint(
            String complaintId,
            String person
    ){



        Complaint complaint =
                complaintRepository.findById(complaintId);



        if(complaint!=null){



            complaint.setAssignedPerson(person);



            complaint.setStatus(
                    ComplaintStatus.ASSIGNED
            );



            return true;


        }



        return false;


    }






    // Add resolution


    public boolean addResolution(
            String complaintId,
            String resolution
    ){



        Complaint complaint =
                complaintRepository.findById(complaintId);



        if(complaint!=null){



            complaint.setResolution(resolution);



            complaint.setStatus(
                    ComplaintStatus.RESOLVED
            );



            return true;


        }



        return false;


    }







    // Close complaint


    public boolean closeComplaint(
            String complaintId
    ){



        Complaint complaint =
                complaintRepository.findById(complaintId);



        if(complaint!=null){



            complaint.setStatus(
                    ComplaintStatus.CLOSED
            );



            return true;


        }



        return false;


    }





    // Search complaint


    public Complaint searchComplaint(
            String complaintId
    ){


        return complaintRepository.findById(complaintId);


    }


}