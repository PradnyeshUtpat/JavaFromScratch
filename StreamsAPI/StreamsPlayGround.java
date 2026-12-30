package StreamsAPI;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsPlayGround {
    static void main() {
        List<Train> trains = List.of(
            new Train(101, "Rajdhani Express", "Pune", "Delhi", List.of(
                new Coach("A1", "AC1", 24, 5, 3500), new Coach("A2", "AC1", 24, 0, 3500),
                new Coach("B1", "AC2", 48, 12, 2200), new Coach("S1", "Sleeper", 72, 30, 900))),
            new Train(102, "Deccan Express", "Pune", "Mumbai", List.of(
                new Coach("C1", "AC Chair", 60, 20, 800), new Coach("D1", "Sleeper", 72, 10, 500), new Coach("D2", "Sleeper", 72, 0, 500))),
            new Train(103, "Shatabdi Express", "Mumbai", "Delhi", List.of(
                new Coach("E1", "Executive", 40, 8, 2800), new Coach("C1", "AC Chair", 60, 15, 1500))),
            new Train(104, "Intercity Express", "Pune", "Bangalore", List.of(
                new Coach("A1", "AC1", 24, 3, 3000), new Coach("B1", "AC2", 48, 18, 1800), new Coach("S1", "Sleeper", 72, 45, 700)))
        );

        // Find all trains departing from Pune.
        List<Train> trains1 = trains.stream().filter(train -> train.getSource().equals("Pune")).toList();

        // Get names of all trains going to Delhi.
        List<String> trains2 = trains.stream().filter(train -> train.getDestination().equals("Delhi")).map(Train::getTrainName).toList();

        // Find trains whose train number is greater than 101.
        List<Train> trains3 = trains.stream().filter(train -> train.getTrainNumber()>101).toList();

        // Sort trains by train number in descending order.
        List<Train> trains4 = trains.stream().sorted(Comparator.comparing(Train::getTrainNumber).reversed()).toList();

        // Get all Coaches across all Trains
        List<List<Coach>> coaches = trains.stream().map(Train::getCoaches).toList();
        for(List<Coach> coach : coaches) {
            System.out.println(coach);
        }

        List<Coach> coachesFlatMap = trains.stream().flatMap(train -> train.getCoaches().stream()).toList();
        for(Coach coachFlatMap : coachesFlatMap) {
            System.out.print(coachFlatMap + " ");
        }

        // Get all train names
        List<String> trainNames = trains.stream().map(Train::getTrainName).toList();

        // Get all coaches across all trains
        List<Coach> coachList1 = trains.stream().flatMap(train -> train.getCoaches().stream()).toList();

        // Get seat number available in each coach
        List<Integer> seats = trains.stream().flatMap(train -> train.getCoaches().stream()).mapToInt(Coach::getAvailableSeats).boxed().toList();

        // Get total available seats across all trains
        int total = trains.stream().flatMap(train -> train.getCoaches().stream()).mapToInt(Coach::getAvailableSeats).sum();

        // Get available seats only for coaches having more than 15 available seats
        List<Integer> seats1 = trains.stream().flatMap(train -> train.getCoaches().stream()).filter(coach -> coach.getAvailableSeats()>15).mapToInt(Coach::getAvailableSeats).boxed().toList();

        // Get the ticket prices of all coaches
        List<Double> ticketPrices = trains.stream().flatMap(train -> train.getCoaches().stream()).mapToDouble(Coach::getTicketPrice).boxed().toList();

        // Calculate the average ticket price across all coaches.
        double avg = trains.stream().flatMap(train -> train.getCoaches().stream()).mapToDouble(Coach::getTicketPrice).average().orElse(0.0);

        // Get all coach numbers across all trains.
        List<String> coachNumbers = trains.stream().flatMap(train -> train.getCoaches().stream()).map(Coach::getCoachNumber).toList();

        // Get the total number of coaches across all trains.
        Long totalCoaches = trains.stream().flatMap(train -> train.getCoaches().stream()).count();

        // Get the total number of available seats in coaches belonging to trains departing from Pune.
        int totalSeats = trains.stream().filter(train -> train.getSource().equals("Pune")).flatMap(train -> train.getCoaches().stream()).mapToInt(Coach::getAvailableSeats).sum();

        // Get all available coach numbers where available seats are greater than 10.
        List<String> coachNumbers1 = trains.stream().flatMap(train ->  train.getCoaches().stream()).filter(coach -> coach.getAvailableSeats()>10).map(Coach::getCoachNumber).toList();

        // Get all coach ticket prices where the coach class is "Sleeper"
        List<Double> ticketPrices1 = trains.stream().flatMap(train -> train.getCoaches().stream()).filter(coach -> coach.getCoachClass().equals("Sleeper")).mapToDouble(Coach::getTicketPrice).boxed().toList();

        // Find the total number of seats (not available seats) across all coaches.
        int total_no_seats = trains.stream().flatMap(train -> train.getCoaches().stream()).mapToInt(Coach::getTotalSeats).sum();

        // Get the names of trains that have at least one coach with zero available seats
        List<String> trainMatch = trains.stream()
                .filter(train -> train.getCoaches().stream()
                        .anyMatch(coach -> coach.getAvailableSeats() == 0))
                .map(Train::getTrainName)
                .toList();

        // Find the maximum available seats among all coaches.
        int maxAvSeats = trains.stream().flatMap(train -> train.getCoaches().stream()).mapToInt(Coach::getAvailableSeats).max().orElse(0);

        // Find the minimum ticket price among all coaches
        double minTicketPrice = trains.stream().flatMap(train -> train.getCoaches().stream()).mapToDouble(Coach::getTicketPrice).min().orElse(0.0);

        // Get all distinct coach classes across all trains
        List<String> distinctCoaches = trains.stream().flatMap(train -> train.getCoaches().stream()).map(Coach::getCoachClass).distinct().toList();

        // Calculate the total ticket price of all AC1 coaches.
        double totalTicketPrices = trains.stream().flatMap(train -> train.getCoaches().stream()).filter(coach -> coach.getCoachClass().equals("AC1")).mapToDouble(Coach::getTicketPrice).sum();

        // Find the first train whose destination is Delhi. Store the result in Optional<Train>
        Optional<Train> optionalTrain = trains.stream().filter(train -> train.getDestination().equals("Delhi")).findFirst();

        // Find any train departing from Mumbai. Store the result in Optional<Train>
        Optional<Train> optionalTrain1 = trains.stream().filter(train -> train.getSource().equals("Mumbai")).findAny();

        // Find the first coach with zero available seats. Store the result in Optional<Coach>
        Optional<Coach> optionalCoach = trains.stream().flatMap(train -> train.getCoaches().stream()).filter(coach -> coach.getAvailableSeats()==0).findFirst();

        // Find the first train whose train number is greater than 105. If no such train exists, return null using orElse().
        Train firstTrain = trains.stream().filter(train -> train.getTrainNumber()>105).findFirst().orElse(null);

        // Find any Sleeper coach and throw an exception if no such coach exists, using orElseThrow().
        Coach sleeperCoach = trains.stream().flatMap(train -> train.getCoaches().stream()).filter(coach -> coach.getCoachClass().equals("Sleeper")).findAny().orElseThrow();

        // Output of this -> Optional<String>
        Optional<String> name = trains.stream()
                .filter(t -> t.getDestination().equals("Delhi"))
                .map(Train::getTrainName)
                .findFirst();

        // key takeaways : findFirst, findAny, return Optional. average, max, min also return Optional

        // Q1 Extract its train name using map().
        // Expected type: Optional<String>.
        Optional<Train> trainQ1 = trains.stream().filter(t -> t.getTrainNumber() == 101).findFirst();
        Optional<String> nameQ1 = trainQ1.map(Train::getTrainName);

        // Using the same train Optional, retrieve its first available coach using flatMap().
        // Expected type: Optional<Coach>
        Optional<Coach> coachQ1 = trainQ1.flatMap(Train::getFirstAvailableCoach);

        // trainQ1.map(Train::getTrainNumber);
        // return type will be Optional<Integer>

        // train.map(Train::getFirstAvailableCoach);
        // Optional<Optional<Coach>>

        // Rewrite above using flatMap() so that the final type is Optional<Coach>
        Optional<Coach> optionalCoach2 = trainQ1.flatMap(Train::getFirstAvailableCoach);

        // Given Optional<Train> trainQ1, retain the train only if its destination is Delhi.
        trainQ1 = trainQ1.filter(train->train.getDestination().equals("Delhi"));

        // orElse orElseGet ifPresentOrElse(void) or()
        Train newTrain1 = trainQ1.orElseGet(()->new Train(1,"new" , "Pune" , "Delhi" , Arrays.asList(new Coach("A1","Sleeper" , 23, 2, 30.0))));
        Train newTrain = trainQ1.orElse(new Train(1,"new" , "Pune" , "Delhi" , Arrays.asList(new Coach("A1","Sleeper" , 23, 2, 30.0))));
        trainQ1.ifPresentOrElse(t-> System.out.println(t.getTrainName()) , ()-> System.out.println("Not Present"));
        trainQ1.or(()->Optional.of(newTrain));

        // Extract all train names into a List<String> using collect()
        List<String> allTrainNames = trains.stream().map(Train::getTrainName).collect(Collectors.toList());

        // Extract all train names into a Set<String> using collect()
        Set<String> allTrainNames1 = trains.stream().map(Train::getTrainName).collect(Collectors.toSet());

        // Extract all available seat counts from every coach into a List<Integer>
        List<Integer> allTrainNumbers = trains.stream().flatMap(train -> train.getCoaches().stream()).map(Coach::getAvailableSeats).collect(Collectors.toList());

        // collect() intermediate or terminal? Ans: collect is terminal operation. Terminal operation are the operations that trigger the pipeline intermediate first then terminal

        // toMap()
        Map<Integer, String> trainMap = trains.stream().collect(Collectors.toMap(Train::getTrainNumber, Train::getTrainName, (existing, replacement) -> existing));

        // Group trains by destination
        Map<String,List<Train>> trainDestMap = trains.stream().collect(Collectors.groupingBy(Train::getDestination));

        // Group all coaches by their coach classes
        Map<String, List<Coach>> coachClassGroup = trains.stream().flatMap(train -> train.getCoaches().stream()).collect(Collectors.groupingBy(Coach::getCoachClass));

        // Group all coaches:
        //1. First by coach class.
        //2. Then by total seats.
        Map<String, Map<Integer, List<Coach>>> nestedGroup = trains.stream().flatMap(train -> train.getCoaches().stream()).collect(Collectors.groupingBy(Coach::getCoachClass,Collectors.groupingBy(Coach::getTotalSeats)));

        // Calculate the total ticket price for each coach class.
        Map<String,Double> totalTicketPriceMap = trains.stream().flatMap(train -> train.getCoaches().stream()).collect(Collectors.groupingBy(Coach::getCoachClass,Collectors.summingDouble(Coach::getTicketPrice)));

        // Calculate the average available seats for each coach class.
        Map<String, Double> averageAvailableSeats = trains.stream().flatMap(train -> train.getCoaches().stream()).collect(Collectors.groupingBy(Coach::getCoachClass,Collectors.averagingInt(Coach::getAvailableSeats)));

        // Count the number of coaches in each class.
        Map<String, Long> totalCoachesCount = trains.stream().flatMap(train -> train.getCoaches().stream()).collect(Collectors.groupingBy(Coach::getCoachClass,Collectors.counting()));
    }


}
