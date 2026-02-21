package lk.ijse.model;

import lk.ijse.dto.TrainerDTO;
import lk.ijse.util.CrudUtil;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TrainerModel {

    public boolean saveTrainer(TrainerDTO dto) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO trainers (name, max_trainees, current_trainee_count) VALUES(?,?,?)",
                dto.getName(), dto.getMaxTrainees(), dto.getCurrentTraineeCount()
        );
    }

    public TrainerDTO searchTrainer(int id) throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM trainers WHERE id = ?", id);
        if (rs.next()) {
            return new TrainerDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("max_trainees"),
                    rs.getInt("current_trainee_count")
            );
        }
        return null;
    }

    public boolean updateTrainer(TrainerDTO dto) throws SQLException {
        return CrudUtil.execute(
                "UPDATE trainers SET name=?, max_trainees=?, current_trainee_count=? WHERE id=?",
                dto.getName(), dto.getMaxTrainees(), dto.getCurrentTraineeCount(), dto.getId()
        );
    }

    public boolean deleteTrainer(int id) throws SQLException {
        return CrudUtil.execute("DELETE FROM trainers WHERE id = ?", id);
    }

    public ArrayList<TrainerDTO> getAllTrainers() throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM trainers ORDER BY id");
        ArrayList<TrainerDTO> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new TrainerDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("max_trainees"),
                    rs.getInt("current_trainee_count")
            ));
        }
        return list;
    }

    public ArrayList<TrainerDTO> getAvailableTrainers() throws SQLException {
        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM trainers WHERE current_trainee_count < max_trainees ORDER BY current_trainee_count"
        );
        ArrayList<TrainerDTO> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new TrainerDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("max_trainees"),
                    rs.getInt("current_trainee_count")
            ));
        }
        return list;
    }

    public boolean incrementTraineeCount(int trainerId) throws SQLException {
        return CrudUtil.execute(
                "UPDATE trainers SET current_trainee_count = current_trainee_count + 1 WHERE id = ?",
                trainerId
        );
    }

    public boolean decrementTraineeCount(int trainerId) throws SQLException {
        return CrudUtil.execute(
                "UPDATE trainers SET current_trainee_count = current_trainee_count - 1 WHERE id = ? AND current_trainee_count > 0",
                trainerId
        );
    }
}

