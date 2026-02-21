package lk.ijse.model;

import lk.ijse.dbc.DBConnection;
import lk.ijse.dto.TrainerDTO;
import lk.ijse.dto.TrainingSessionDTO;
import lk.ijse.util.CrudUtil;

import java.sql.*;
import java.util.ArrayList;

public class TrainingSessionModel {

    private TrainerModel trainerModel = new TrainerModel();


    public boolean assignTrainer(int memberId, int trainerId) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();

        try {
            conn.setAutoCommit(false);

            ResultSet rs = CrudUtil.execute(
                    "SELECT id FROM training_sessions WHERE member_id = ?",
                    memberId
            );

            if (rs.next()) {
                throw new SQLException("Member already has a trainer assigned!");
            }

            TrainerDTO trainer = trainerModel.searchTrainer(trainerId);
            if (trainer == null) {
                throw new SQLException("Trainer not found!");
            }

            if (!trainer.isAvailable()) {
                throw new SQLException("Trainer is full! No available slots.");
            }

            String sql = "INSERT INTO training_sessions 3(member_id, trainer_id) VALUES(?,?)";
            PreparedStatement pstm = conn.prepareStatement(sql);
            pstm.setInt(1, memberId);
            pstm.setInt(2, trainerId);

            int result = pstm.executeUpdate();

            if (result > 0) {
                if (trainerModel.incrementTraineeCount(trainerId)) {
                    conn.commit();
                    return true;
                }
            }

            conn.rollback();
            return false;

        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }


    public boolean cancelSession(int sessionId) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();

        try {
            conn.setAutoCommit(false);

            ResultSet rs = CrudUtil.execute(
                    "SELECT trainer_id FROM training_sessions WHERE id = ?",
                    sessionId
            );

            if (!rs.next()) {
                throw new SQLException("Session not found!");
            }

            int trainerId = rs.getInt("trainer_id");

            boolean deleted = CrudUtil.execute(
                    "DELETE FROM training_sessions WHERE id = ?",
                    sessionId
            );

            if (deleted) {
                if (trainerModel.decrementTraineeCount(trainerId)) {
                    conn.commit();
                    return true;
                }
            }

            conn.rollback();
            return false;

        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }


    public ArrayList<TrainingSessionDTO> getAllSessions() throws SQLException {
        ResultSet rs = CrudUtil.execute(
                "SELECT ts.*, m.name AS member_name, m.membership_type, t.name AS trainer_name " +
                        "FROM training_sessions ts " +
                        "JOIN members m ON ts.member_id = m.id " +
                        "JOIN trainers t ON ts.trainer_id = t.id " +
                        "ORDER BY ts.assigned_date DESC"
        );

        ArrayList<TrainingSessionDTO> list = new ArrayList<>();

        while (rs.next()) {
            TrainingSessionDTO dto = new TrainingSessionDTO();
            dto.setId(rs.getInt("id"));
            dto.setMemberId(rs.getInt("member_id"));
            dto.setTrainerId(rs.getInt("trainer_id"));
            dto.setAssignedDate(rs.getTimestamp("assigned_date"));
            dto.setMemberName(rs.getString("member_name"));
            dto.setTrainerName(rs.getString("trainer_name"));
            dto.setMembershipType(rs.getString("membership_type"));

            list.add(dto);
        }

        return list;
    }

    public TrainingSessionDTO getSessionByMember(int memberId) throws SQLException {
        ResultSet rs = CrudUtil.execute(
                "SELECT ts.*, m.name AS member_name, t.name AS trainer_name " +
                        "FROM training_sessions ts " +
                        "JOIN members m ON ts.member_id = m.id " +
                        "JOIN trainers t ON ts.trainer_id = t.id " +
                        "WHERE ts.member_id = ?",
                memberId
        );

        if (rs.next()) {
            TrainingSessionDTO dto = new TrainingSessionDTO();
            dto.setId(rs.getInt("id"));
            dto.setMemberId(rs.getInt("member_id"));
            dto.setTrainerId(rs.getInt("trainer_id"));
            dto.setAssignedDate(rs.getTimestamp("assigned_date"));
            dto.setMemberName(rs.getString("member_name"));
            dto.setTrainerName(rs.getString("trainer_name"));

            return dto;
        }
        return null;
    }


    public ArrayList<TrainingSessionDTO> getSessionsByTrainer(int trainerId) throws SQLException {
        ResultSet rs = CrudUtil.execute(
                "SELECT ts.*, m.name AS member_name, m.membership_type " +
                        "FROM training_sessions ts " +
                        "JOIN members m ON ts.member_id = m.id " +
                        "WHERE ts.trainer_id = ? " +
                        "ORDER BY ts.assigned_date DESC",
                trainerId
        );

        ArrayList<TrainingSessionDTO> list = new ArrayList<>();

        while (rs.next()) {
            TrainingSessionDTO dto = new TrainingSessionDTO();
            dto.setId(rs.getInt("id"));
            dto.setMemberId(rs.getInt("member_id"));
            dto.setTrainerId(rs.getInt("trainer_id"));
            dto.setAssignedDate(rs.getTimestamp("assigned_date"));
            dto.setMemberName(rs.getString("member_name"));
            dto.setMembershipType(rs.getString("membership_type"));

            list.add(dto);
        }

        return list;
    }
}