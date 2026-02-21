package lk.ijse.dto;

public class TrainerDTO {
    private int id;
    private String name;
    private int maxTrainees;
    private int currentTraineeCount;

    public TrainerDTO() {}

    public TrainerDTO(int id, String name, int maxTrainees, int currentTraineeCount) {
        this.id = id;
        this.name = name;
        this.maxTrainees = maxTrainees;
        this.currentTraineeCount = currentTraineeCount;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getMaxTrainees() { return maxTrainees; }
    public int getCurrentTraineeCount() { return currentTraineeCount; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setMaxTrainees(int maxTrainees) { this.maxTrainees = maxTrainees; }
    public void setCurrentTraineeCount(int count) { this.currentTraineeCount = count; }

    public boolean isAvailable() {
        return currentTraineeCount < maxTrainees;
    }

    public int getAvailableSlots() {
        return maxTrainees - currentTraineeCount;
    }

    @Override
    public String toString() {
        return "TrainerDTO{id=" + id + ", name='" + name + "', max=" + maxTrainees +
                ", current=" + currentTraineeCount + ", available=" + getAvailableSlots() + "}";
    }
}

