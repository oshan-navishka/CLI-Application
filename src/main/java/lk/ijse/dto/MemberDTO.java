package lk.ijse.dto;

public class MemberDTO {
    private int id;
    private String name;
    private String membershipType;

    public MemberDTO() {}

    public MemberDTO(int id, String name, String membershipType) {
        this.id = id;
        this.name = name;
        this.membershipType = membershipType;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getMembershipType() { return membershipType; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    @Override
    public String toString() {
        return "MemberDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", membershipType='" + membershipType + '\'' +
                '}';
    }
}