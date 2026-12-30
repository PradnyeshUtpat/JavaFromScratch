package StreamsAPI;
import java.util.List;
import java.util.Optional;

class Train {
    private int trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private List<Coach> coaches;

    public Train(int trainNumber, String trainName,
                 String source, String destination,
                 List<Coach> coaches) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.coaches = coaches;
    }

    public int getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public List<Coach> getCoaches() { return coaches; }
    public Optional<Coach> getFirstAvailableCoach() {
        return coaches.stream()
                .filter(coach -> coach.getAvailableSeats() > 0)
                .findFirst();
    }
}