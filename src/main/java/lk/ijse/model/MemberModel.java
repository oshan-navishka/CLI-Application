package lk.ijse.model;

import lk.ijse.dto.MemberDTO;
import lk.ijse.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberModel {


    public boolean saveMember(MemberDTO dto) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO members (name, membership_type) VALUES(?,?)",
                dto.getName(),
                dto.getMembershipType()
        );
    }


    public MemberDTO searchMember(int id) throws SQLException {
        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM members WHERE id = ?",
                id
        );

        if (rs.next()) {
            return new MemberDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("membership_type")
            );
        }
        return null;
    }


    public boolean updateMember(MemberDTO dto) throws SQLException {
        return CrudUtil.execute(
                "UPDATE members SET name=?, membership_type=? WHERE id=?",
                dto.getName(),
                dto.getMembershipType(),
                dto.getId()
        );
    }


    public boolean deleteMember(int id) throws SQLException {
        return CrudUtil.execute(
                "DELETE FROM members WHERE id = ?",
                id
        );
    }

    public ArrayList<MemberDTO> getAllMembers() throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM members ORDER BY id DESC");
        ArrayList<MemberDTO> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new MemberDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("membership_type")
            ));
        }
        return list;
    }


    public ArrayList<MemberDTO> searchMembersByName(String name) throws SQLException {
        String search = "%" + name + "%";
        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM members WHERE name LIKE ?",
                search
        );

        ArrayList<MemberDTO> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new MemberDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("membership_type")
            ));
        }
        return list;
    }


    public ArrayList<MemberDTO> getMembersByType(String type) throws SQLException {
        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM members WHERE membership_type = ?",
                type
        );

        ArrayList<MemberDTO> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new MemberDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("membership_type")
            ));
        }
        return list;
    }
}