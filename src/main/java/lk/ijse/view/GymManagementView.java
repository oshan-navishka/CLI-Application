package lk.ijse.view;

import lk.ijse.cotroller.GymManagementController;
import lk.ijse.dto.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class GymManagementView {

    private Scanner scanner = new Scanner(System.in);
    private GymManagementController controller = new GymManagementController();



    public void start() {
        System.out.println("\nWelcome to Gym Management System\n");

        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: manageMembersMenu(); break;
                case 2: manageTrainersMenu(); break;
                case 3: assignTrainerMenu(); break;
                case 4: removeAssignmentMenu(); break;
                case 5: viewTrainerLoadMenu(); break;
                case 6:
                    System.out.println("\nThank you for using Gym Management System!");
                    System.exit(0);
                default:
                    System.out.println("\nInvalid choice! Please try again.\n");
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("=".repeat(50));
        System.out.println("       GYM MANAGEMENT SYSTEM - MAIN MENU");
        System.out.println("=".repeat(50));
        System.out.println("1. Manage Members");
        System.out.println("2. Manage Trainers");
        System.out.println("3. Assign Trainer to Member");
        System.out.println("4. Remove Assignment");
        System.out.println("5. View Trainer Load");
        System.out.println("6. Exit");
        System.out.println("=".repeat(50));
    }


    private void manageMembersMenu() {
        while (true) {
            System.out.println("\n--- MANAGE MEMBERS ---");
            System.out.println("1. Add Member");
            System.out.println("2. View All Members");
            System.out.println("3. Search Member");
            System.out.println("4. Update Member");
            System.out.println("5. Delete Member");
            System.out.println("6. Back");

            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1: addMember(); break;
                case 2: viewAllMembers(); break;
                case 3: searchMember(); break;
                case 4: updateMember(); break;
                case 5: deleteMember(); break;
                case 6: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void addMember() {
        System.out.println("\n--- ADD MEMBER ---");
        String name = getStringInput("Enter Member Name: ");

        System.out.println("1. Basic\n2. Premium\n3. VIP");
        int type = getIntInput("Select Type: ");

        String membershipType = type == 1 ? "Basic" : type == 2 ? "Premium" : "VIP";

        try {
            if (controller.saveMember(name, membershipType)) {
                System.out.println("Member saved successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewAllMembers() {
        System.out.println("\n--- ALL MEMBERS ---");
        try {
            ArrayList<MemberDTO> members = controller.getAllMembers();

            if (members.isEmpty()) {
                System.out.println("No members found!");
                return;
            }

            System.out.println("\n" + "-".repeat(70));
            System.out.printf("%-10s %-30s %-20s%n", "ID", "NAME", "TYPE");
            System.out.println("-".repeat(70));

            for (MemberDTO m : members) {
                System.out.printf("%-10d %-30s %-20s%n", m.getId(), m.getName(), m.getMembershipType());
            }
            System.out.println("-".repeat(70));
            System.out.println("Total: " + members.size());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void searchMember() {
        System.out.println("\n--- SEARCH MEMBER ---");
        String name = getStringInput("Enter name: ");

        try {
            ArrayList<MemberDTO> members = controller.searchMembersByName(name);

            if (members.isEmpty()) {
                System.out.println("No members found!");
                return;
            }

            System.out.println("\n" + "-".repeat(70));
            System.out.printf("%-10s %-30s %-20s%n", "ID", "NAME", "TYPE");
            System.out.println("-".repeat(70));

            for (MemberDTO m : members) {
                System.out.printf("%-10d %-30s %-20s%n", m.getId(), m.getName(), m.getMembershipType());
            }
            System.out.println("-".repeat(70));

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateMember() {
        System.out.println("\n--- UPDATE MEMBER ---");
        int id = getIntInput("Enter Member ID: ");

        try {
            MemberDTO existing = controller.searchMember(id);
            if (existing == null) {
                System.out.println("Member not found!");
                return;
            }

            System.out.println("Current: " + existing.getName() + " - " + existing.getMembershipType());

            String name = getStringInput("New name (Enter to skip): ");
            if (name.isEmpty()) name = existing.getName();

            System.out.println("1. Basic\n2. Premium\n3. VIP\n4. Keep current");
            int type = getIntInput("Select: ");

            String membershipType = existing.getMembershipType();
            if (type == 1) membershipType = "Basic";
            else if (type == 2) membershipType = "Premium";
            else if (type == 3) membershipType = "VIP";

            if (controller.updateMember(id, name, membershipType)) {
                System.out.println("Member updated!");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteMember() {
        System.out.println("\n--- DELETE MEMBER ---");
        int id = getIntInput("Enter Member ID: ");

        try {
            MemberDTO existing = controller.searchMember(id);
            if (existing == null) {
                System.out.println("Member not found!");
                return;
            }

            System.out.println("Member: " + existing.getName());
            String confirm = getStringInput("Delete? (yes/no): ");

            if (confirm.equalsIgnoreCase("yes")) {
                if (controller.deleteMember(id)) {
                    System.out.println("Member deleted!");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }



    private void manageTrainersMenu() {
        while (true) {
            System.out.println("\n--- MANAGE TRAINERS ---");
            System.out.println("1. Add Trainer");
            System.out.println("2. View All Trainers");
            System.out.println("3. Update Trainer");
            System.out.println("4. Delete Trainer");
            System.out.println("5. Back");

            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1: addTrainer(); break;
                case 2: viewAllTrainers(); break;
                case 3: updateTrainer(); break;
                case 4: deleteTrainer(); break;
                case 5: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void addTrainer() {
        System.out.println("\n--- ADD TRAINER ---");
        String name = getStringInput("Enter Trainer Name: ");
        int max = getIntInput("Max Trainees: ");

        try {
            if (controller.saveTrainer(name, max)) {
                System.out.println("Trainer saved!");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewAllTrainers() {
        System.out.println("\n--- ALL TRAINERS ---");
        try {
            ArrayList<TrainerDTO> trainers = controller.getAllTrainers();

            if (trainers.isEmpty()) {
                System.out.println("No trainers found!");
                return;
            }

            System.out.println("\n" + "-".repeat(80));
            System.out.printf("%-8s %-25s %-12s %-12s %-12s%n",
                    "ID", "NAME", "MAX", "CURRENT", "AVAILABLE");
            System.out.println("-".repeat(80));

            for (TrainerDTO t : trainers) {
                System.out.printf("%-8d %-25s %-12d %-12d %-12d%n",
                        t.getId(), t.getName(), t.getMaxTrainees(),
                        t.getCurrentTraineeCount(), t.getAvailableSlots());
            }
            System.out.println("-".repeat(80));
            System.out.println("Total: " + trainers.size());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateTrainer() {
        System.out.println("\n--- UPDATE TRAINER ---");
        int id = getIntInput("Enter Trainer ID: ");

        try {
            TrainerDTO existing = controller.searchTrainer(id);
            if (existing == null) {
                System.out.println("Trainer not found!");
                return;
            }

            System.out.println("Current: " + existing.getName() + " | Max: " + existing.getMaxTrainees());

            String name = getStringInput("New name (Enter to skip): ");
            if (name.isEmpty()) name = existing.getName();

            int max = getIntInput("New max (current " + existing.getMaxTrainees() + "): ");

            if (controller.updateTrainer(id, name, max, existing.getCurrentTraineeCount())) {
                System.out.println("Trainer updated!");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteTrainer() {
        System.out.println("\n--- DELETE TRAINER ---");
        int id = getIntInput("Enter Trainer ID: ");

        try {
            TrainerDTO existing = controller.searchTrainer(id);
            if (existing == null) {
                System.out.println("Trainer not found!");
                return;
            }

            if (existing.getCurrentTraineeCount() > 0) {
                System.out.println("Cannot delete! Has " + existing.getCurrentTraineeCount() + " trainees.");
                return;
            }

            System.out.println("Trainer: " + existing.getName());
            String confirm = getStringInput("Delete? (yes/no): ");

            if (confirm.equalsIgnoreCase("yes")) {
                if (controller.deleteTrainer(id)) {
                    System.out.println("Trainer deleted!");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void assignTrainerMenu() {
        System.out.println("\n--- ASSIGN TRAINER TO MEMBER ---");

        try {
            ArrayList<MemberDTO> unassigned = controller.getUnassignedMembers();

            if (unassigned.isEmpty()) {
                System.out.println("All members already assigned!");
                return;
            }

            System.out.println("\nUnassigned Members:");
            System.out.println("-".repeat(60));
            for (MemberDTO m : unassigned) {
                System.out.printf("ID: %d | %s (%s)%n", m.getId(), m.getName(), m.getMembershipType());
            }
            System.out.println("-".repeat(60));

            ArrayList<TrainerDTO> available = controller.getAvailableTrainers();

            if (available.isEmpty()) {
                System.out.println("No available trainers!");
                return;
            }

            System.out.println("\nAvailable Trainers:");
            System.out.println("-".repeat(70));
            for (TrainerDTO t : available) {
                System.out.printf("ID: %d | %s | Available: %d%n",
                        t.getId(), t.getName(), t.getAvailableSlots());
            }
            System.out.println("-".repeat(70));

            int memberId = getIntInput("\nEnter Member ID: ");
            int trainerId = getIntInput("Enter Trainer ID: ");

            String confirm = getStringInput("Confirm assignment? (yes/no): ");

            if (confirm.equalsIgnoreCase("yes")) {
                if (controller.assignTrainer(memberId, trainerId)) {
                    System.out.println("Assignment successful!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }



    private void removeAssignmentMenu() {
        System.out.println("\n--- REMOVE ASSIGNMENT ---");

        try {
            ArrayList<TrainingSessionDTO> sessions = controller.getAllSessions();

            if (sessions.isEmpty()) {
                System.out.println("No assignments found!");
                return;
            }

            System.out.println("\n" + "-".repeat(90));
            System.out.printf("%-8s %-20s %-20s%n", "ID", "MEMBER", "TRAINER");
            System.out.println("-".repeat(90));

            for (TrainingSessionDTO s : sessions) {
                System.out.printf("%-8d %-20s %-20s%n",
                        s.getId(), s.getMemberName(), s.getTrainerName());
            }
            System.out.println("-".repeat(90));

            int sessionId = getIntInput("\nEnter Session ID to remove: ");
            String confirm = getStringInput("Confirm removal? (yes/no): ");

            if (confirm.equalsIgnoreCase("yes")) {
                if (controller.removeAssignment(sessionId)) {
                    System.out.println("Assignment removed!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }



    private void viewTrainerLoadMenu() {
        while (true) {
            System.out.println("\n--- VIEW TRAINER LOAD ---");
            System.out.println("1. View All Sessions");
            System.out.println("2. Search Sessions");
            System.out.println("3. Back");

            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1: viewAllSessions(); break;
                case 2: searchSessions(); break;
                case 3: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void viewAllSessions() {
        System.out.println("\n--- ALL TRAINING SESSIONS ---");
        try {
            ArrayList<TrainingSessionDTO> sessions = controller.getAllSessions();

            if (sessions.isEmpty()) {
                System.out.println("No sessions found!");
                return;
            }

            System.out.println("\n" + "-".repeat(110));
            System.out.printf("%-8s %-10s %-25s %-10s %-25s %-20s%n",
                    "ID", "MEM_ID", "MEMBER", "TRN_ID", "TRAINER", "DATE");
            System.out.println("-".repeat(110));

            for (TrainingSessionDTO s : sessions) {
                System.out.printf("%-8d %-10d %-25s %-10d %-25s %-20s%n",
                        s.getId(), s.getMemberId(), truncate(s.getMemberName(), 25),
                        s.getTrainerId(), truncate(s.getTrainerName(), 25),
                        s.getAssignedDate().toString().substring(0, 19));
            }
            System.out.println("-".repeat(110));
            System.out.println("Total: " + sessions.size());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void searchSessions() {
        System.out.println("\n--- SEARCH SESSIONS ---");
        String search = getStringInput("Enter member/trainer name or ID: ");

        try {
            ArrayList<TrainingSessionDTO> sessions = controller.searchSessions(search);

            if (sessions.isEmpty()) {
                System.out.println("No sessions found!");
                return;
            }

            System.out.println("\n" + "-".repeat(110));
            System.out.printf("%-8s %-10s %-25s %-10s %-25s %-20s%n",
                    "ID", "MEM_ID", "MEMBER", "TRN_ID", "TRAINER", "DATE");
            System.out.println("-".repeat(110));

            for (TrainingSessionDTO s : sessions) {
                System.out.printf("%-8d %-10d %-25s %-10d %-25s %-20s%n",
                        s.getId(), s.getMemberId(), truncate(s.getMemberName(), 25),
                        s.getTrainerId(), truncate(s.getTrainerName(), 25),
                        s.getAssignedDate().toString().substring(0, 19));
            }
            System.out.println("-".repeat(110));
            System.out.println("Found: " + sessions.size());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number!");
            }
        }
    }

    private String truncate(String text, int max) {
        if (text == null) return "";
        return text.length() > max ? text.substring(0, max - 3) + "..." : text;
    }
}