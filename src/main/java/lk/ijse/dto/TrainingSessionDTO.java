package lk.ijse.dto;

import java.sql.Timestamp;

public class TrainingSessionDTO {
    private int id;
    private int memberId;
    private int trainerId;
    private Timestamp assignedDate;

    private String memberName;
    private String trainerName;
    private String membershipType;

    public TrainingSessionDTO() {}

    public TrainingSessionDTO(int id, int memberId, int trainerId, Timestamp assignedDate) {
        this.id = id;
        this.memberId = memberId;
        this.trainerId = trainerId;
        this.assignedDate = assignedDate;
    }

    public int getId() { return id; }
    public int getMemberId() { return memberId; }
    public int getTrainerId() { return trainerId; }
    public Timestamp getAssignedDate() { return assignedDate; }
    public String getMemberName() { return memberName; }
    public String getTrainerName() { return trainerName; }
    public String getMembershipType() { return membershipType; }

    public void setId(int id) { this.id = id; }
    public void setMemberId(int memberId) { this.memberId = memberId; }
    public void setTrainerId(int trainerId) { this.trainerId = trainerId; }
    public void setAssignedDate(Timestamp assignedDate) { this.assignedDate = assignedDate; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setTrainerName(String trainerName) { this.trainerName = trainerName; }
    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    @Override
    public String toString() {
        return "TrainingSessionDTO{" +
                "id=" + id +
                ", memberId=" + memberId +
                ", trainerId=" + trainerId +
                ", memberName='" + memberName + '\'' +
                ", trainerName='" + trainerName + '\'' +
                ", assignedDate=" + assignedDate +
                '}';
    }
}