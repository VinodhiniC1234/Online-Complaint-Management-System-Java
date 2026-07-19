package repository;


import java.util.ArrayList;

import model.Complaint;



public class ComplaintRepository {



    private ArrayList<Complaint> complaints = new ArrayList<>();



    // Save complaint

    public void saveComplaint(Complaint complaint){


        complaints.add(complaint);


    }




    // Get all complaints

    public ArrayList<Complaint> getAllComplaints(){


        return complaints;


    }




    // Find complaint by ID

    public Complaint findById(String complaintId){



        for(Complaint complaint : complaints){



            if(complaint.getComplaintId().equals(complaintId)){


                return complaint;


            }


        }



        return null;


    }





    // Find complaints by user ID


    public ArrayList<Complaint> findByUserId(int userId){



        ArrayList<Complaint> result = new ArrayList<>();



        for(Complaint complaint : complaints){



            if(complaint.getUserId()==userId){


                result.add(complaint);


            }


        }



        return result;


    }




}