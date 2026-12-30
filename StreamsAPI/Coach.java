package StreamsAPI;

class Coach {
    private String coachNumber;
    private String coachClass;
    private int totalSeats;
    private int availableSeats;
    private double ticketPrice;

    public Coach(String coachNumber, String coachClass,
                 int totalSeats, int availableSeats,
                 double ticketPrice) {
        this.coachNumber = coachNumber;
        this.coachClass = coachClass;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
    }

    public String getCoachNumber() { return coachNumber; }
    public String getCoachClass() { return coachClass; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public double getTicketPrice() { return ticketPrice; }
    @Override
    public String toString() {
       return coachNumber;
    }
}