package model;

import java.io.Serializable;
import java.time.LocalDateTime;


public class Complaint implements Serializable {


    private static final long serialVersionUID = 1L;


    private String complaintId;

    private int userId;

    private String title;

    private String description;

    private ComplaintCategory category;

    private ComplaintPriority priority;

    private ComplaintStatus status;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    private String assignedPerson;

    private String resolution;



    public Complaint(
            String complaintId,
            int userId,
            String title,
            String description,
            ComplaintCategory category,
            ComplaintPriority priority
    ) {


        this.complaintId = complaintId;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;

        this.status = ComplaintStatus.OPEN;

        this.createdDate = LocalDateTime.now();

        this.updatedDate = LocalDateTime.now();

        this.assignedPerson = "Not Assigned";

        this.resolution = "Pending";

    }



    public String getComplaintId() {

        return complaintId;

    }



    public int getUserId() {

        return userId;

    }



    public String getTitle() {

        return title;

    }



    public String getDescription() {

        return description;

    }



    public ComplaintCategory getCategory() {

        return category;

    }



    public ComplaintPriority getPriority() {

        return priority;

    }



    public ComplaintStatus getStatus() {

        return status;

    }



    public LocalDateTime getCreatedDate() {

        return createdDate;

    }



    public LocalDateTime getUpdatedDate() {

        return updatedDate;

    }



    public String getAssignedPerson() {

        return assignedPerson;

    }



    public String getResolution() {

        return resolution;

    }




    public void setStatus(ComplaintStatus status) {

        this.status = status;

        this.updatedDate = LocalDateTime.now();

    }




    public void setPriority(ComplaintPriority priority) {

        this.priority = priority;

    }




    public void setAssignedPerson(String assignedPerson) {

        this.assignedPerson = assignedPerson;

    }




    public void setResolution(String resolution) {

        this.resolution = resolution;

    }




    @Override
    public String toString() {


        return

        "Complaint ID: " + complaintId +
        "\nUser ID: " + userId +
        "\nTitle: " + title +
        "\nDescription: " + description +
        "\nCategory: " + category +
        "\nPriority: " + priority +
        "\nStatus: " + status +
        "\nAssigned To: " + assignedPerson +
        "\nResolution: " + resolution +
        "\nCreated Date: " + createdDate +
        "\nUpdated Date: " + updatedDate;


    }


}