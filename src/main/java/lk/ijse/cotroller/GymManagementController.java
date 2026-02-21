package lk.ijse.cotroller;

import lk.ijse.dto.*;
import lk.ijse.model.*;
import java.sql.SQLException;
import java.util.ArrayList;

public class GymManagementController {

    private MemberModel memberModel = new MemberModel();
    private TrainerModel trainerModel = new TrainerModel();
    private TrainingSessionModel sessionModel = new TrainingSessionModel();

    public boolean saveMember(String name, String membershipType) throws SQLException {
        MemberDTO dto = new MemberDTO();
        dto.setName(name);
        dto.setMembershipType(membershipType);
        return memberModel.saveMember(dto);
    }

    public boolean updateMember(int id, String name, String membershipType) throws SQLException {
        MemberDTO dto = new MemberDTO();
        dto.setId(id);
        dto.setName(name);
        dto.setMembershipType(membershipType);
        return memberModel.updateMember(dto);
    }

    public boolean deleteMember(int id) throws SQLException {
        return memberModel.deleteMember(id);
    }

    public ArrayList<MemberDTO> getAllMembers() throws SQLException {
        return memberModel.getAllMembers();
    }

    public ArrayList<MemberDTO> searchMembersByName(String name) throws SQLException {
        return memberModel.searchMembersByName(name);
    }

    public MemberDTO searchMember(int id) throws SQLException {
        return memberModel.searchMember(id);
    }

    public boolean saveTrainer(String name, int maxTrainees) throws SQLException {
        TrainerDTO dto = new TrainerDTO();
        dto.setName(name);
        dto.setMaxTrainees(maxTrainees);
        dto.setCurrentTraineeCount(0);
        return trainerModel.saveTrainer(dto);
    }

    public boolean updateTrainer(int id, String name, int maxTrainees, int currentCount) throws SQLException {
        TrainerDTO dto = new TrainerDTO();
        dto.setId(id);
        dto.setName(name);
        dto.setMaxTrainees(maxTrainees);
        dto.setCurrentTraineeCount(currentCount);
        return trainerModel.updateTrainer(dto);
    }

    public boolean deleteTrainer(int id) throws SQLException {
        return trainerModel.deleteTrainer(id);
    }

    public ArrayList<TrainerDTO> getAllTrainers() throws SQLException {
        return trainerModel.getAllTrainers();
    }

    public TrainerDTO searchTrainer(int id) throws SQLException {
        return trainerModel.searchTrainer(id);
    }

    public ArrayList<TrainerDTO> getAvailableTrainers() throws SQLException {
        return trainerModel.getAvailableTrainers();
    }

    public boolean assignTrainer(int memberId, int trainerId) throws SQLException {
        return sessionModel.assignTrainer(memberId, trainerId);
    }

    public boolean removeAssignment(int sessionId) throws SQLException {
        return sessionModel.cancelSession(sessionId);
    }

    public ArrayList<TrainingSessionDTO> getAllSessions() throws SQLException {
        return sessionModel.getAllSessions();
    }

    public ArrayList<TrainingSessionDTO> searchSessions(String searchText) throws SQLException {
        ArrayList<TrainingSessionDTO> allSessions = sessionModel.getAllSessions();
        ArrayList<TrainingSessionDTO> filtered = new ArrayList<>();
        String search = searchText.toLowerCase();

        for (TrainingSessionDTO session : allSessions) {
            if (session.getMemberName().toLowerCase().contains(search) ||
                    session.getTrainerName().toLowerCase().contains(search) ||
                    String.valueOf(session.getMemberId()).contains(search) ||
                    String.valueOf(session.getTrainerId()).contains(search)) {
                filtered.add(session);
            }
        }
        return filtered;
    }

    public ArrayList<MemberDTO> getUnassignedMembers() throws SQLException {
        ArrayList<MemberDTO> allMembers = memberModel.getAllMembers();
        ArrayList<MemberDTO> unassigned = new ArrayList<>();

        for (MemberDTO member : allMembers) {
            TrainingSessionDTO session = sessionModel.getSessionByMember(member.getId());
            if (session == null) {
                unassigned.add(member);
            }
        }
        return unassigned;
    }
}


