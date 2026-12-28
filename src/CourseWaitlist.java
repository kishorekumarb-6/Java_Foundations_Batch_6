import java.util.*;
public class CourseWaitlist {
    // COURSE CLASS
    static class Course {
        String courseName;
        int capacity;
        Course(String courseName, int capacity) {
            this.courseName = courseName;
            this.capacity = capacity;
        }
        @Override
        public String toString() {
            return courseName + " - Capacity: " + capacity;
        }
    }

    // LEARNER CLASS
    static class Learner implements Comparable<Learner> {

        int learnerId;
        String name;
        int score;
        boolean senior;
        long registrationTime;
        String courseName;

        Learner(int learnerId, String name, int score, boolean senior, long registrationTime, String courseName) {
            this.learnerId = learnerId;
            this.name = name;
            this.score = score;
            this.senior = senior;
            this.registrationTime = registrationTime;
            this.courseName = courseName;
        }

        // Comparable - Natural ordering by score
        @Override
        public int compareTo(Learner other) {
            return Integer.compare(this.score, other.score);
        }

        // HashSet duplicate identification
        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof Learner)) {
                return false;
            }
            Learner l = (Learner) obj;
            return learnerId == l.learnerId && courseName.equalsIgnoreCase(l.courseName);
        }

        @Override
        public int hashCode() {
            return Objects.hash(learnerId, courseName.toLowerCase());
        }

        @Override
        public String toString() {
            return "ID: " + learnerId
                    + ", Name: " + name
                    + ", Score: " + score
                    + ", Senior: " + senior
                    + ", Course: " + courseName;
        }
    }

    // GENERIC WILDCARD METHOD
    static int calculateTotalCapacity(
            List<? extends Course> courses) {
        int total = 0;
        for (Course c : courses) {
            total += c.capacity;
        }
        return total;
    }

    public static void main(String[] args) {

        System.out.println("===== COURSE WAITLIST =====");

        // COURSE DATA

        List<Course> courses = new ArrayList<>();

        courses.add(new Course("Java", 2));
        courses.add(new Course("Python", 3));
        courses.add(new Course("SQL", 2));
        courses.add(new Course("Spring Boot", 4));

        // LEARNER REGISTRATION DATA

        List<Learner> registrations = new ArrayList<>();

        registrations.add(new Learner(1, "Arun", 85, false, 3000, "Java"));
        registrations.add(new Learner(2, "Bala", 92, true, 2000, "Python"));
        registrations.add(new Learner(3, "Charan", 78, false, 1000, "Java"));
        registrations.add(new Learner(4, "Divya", 95, true, 4000, "SQL"));
        registrations.add(new Learner(5, "Ezhil", 88, false, 5000, "Python"));
        registrations.add(new Learner(6, "Farhan", 90, true, 1500, "Spring Boot"));
        registrations.add(new Learner(7, "Gokul", 75, false, 6000, "SQL"));
        registrations.add(new Learner(8, "Hari", 89, true, 2500, "Java"));
        registrations.add(new Learner(9, "Isha", 82, false, 7000, "Spring Boot"));
        registrations.add(new Learner(10, "Jaya", 96, true, 1800, "Python"));

        // Duplicate registration
        registrations.add(new Learner(1, "Arun", 85, false, 3000, "Java"));

        // TASK 1: PRIORITY QUEUE
        System.out.println("\n1. Priority Queue - Waitlist Promotion");
        PriorityQueue<Learner> waitlist =
                new PriorityQueue<>(Comparator.comparing((Learner l) -> l.senior).reversed()
                                .thenComparingLong(l -> l.registrationTime)
                                .thenComparingInt(l -> l.learnerId)
                );
        waitlist.addAll(registrations);
        while (!waitlist.isEmpty()) {
            System.out.println("Promoted: " + waitlist.poll());
        }

        // TASK 2: HASHSET - REMOVE DUPLICATES
        System.out.println("\n2. Removing Duplicate Registrations");
        int originalCount = registrations.size();
        HashSet<Learner> uniqueLearners = new HashSet<>(registrations);
        int removedCount = originalCount - uniqueLearners.size();

        System.out.println("Original registrations: " + originalCount);
        System.out.println("Unique registrations: " + uniqueLearners.size());
        System.out.println("Duplicates removed: " + removedCount);

        List<Learner> finalRoster = new ArrayList<>(uniqueLearners);

        // TASK 3: COMPARATOR - SORT BY COURSE,
        // SCORE AND NAME
        System.out.println("\n3. Comparator - Final Roster");

        Comparator<Learner> rosterComparator = Comparator.comparing((Learner l) -> l.courseName)
                        .thenComparing(Comparator.comparingInt((Learner l) -> l.score).reversed())
                        .thenComparing(l -> l.name);

        finalRoster.sort(rosterComparator);

        for (Learner l : finalRoster) {
            System.out.println(l);
        }

        // COMPARABLE - NATURAL ORDERING BY SCORE
        System.out.println("\nComparable - Score Sorting");
        List<Learner> scoreList = new ArrayList<>(finalRoster);
        Collections.sort(scoreList);
        for (Learner l : scoreList) {
            System.out.println(l.name + " - " + l.score);
        }

        // TASK 4: TREESET - SORT LEARNERS BY SCORE
        System.out.println("\n4. TreeSet - Learners Sorted By Score");
        TreeSet<Learner> scoreSet =
                new TreeSet<>(Comparator.comparingInt((Learner l) -> l.score).reversed()
                                .thenComparing(l -> l.name)
                                .thenComparingInt(l -> l.learnerId)
                );

        scoreSet.addAll(finalRoster);
        for (Learner l : scoreSet) {
            System.out.println(l.name + " - " + l.score);
        }

        // GENERIC WILDCARD METHOD
        System.out.println("\nTotal Course Capacity");
        int totalCapacity = calculateTotalCapacity(courses);
        System.out.println("Total Capacity: " + totalCapacity);

        // TASK 5: ARRAYS UTILITY METHODS
        System.out.println("\n5. Arrays Utility Methods");
        int[] scores = {85, 92, 78, 95, 88, 90, 75};

        // Arrays.sort()
        Arrays.sort(scores);
        System.out.println("Sorted Scores: " + Arrays.toString(scores));

        // Arrays.binarySearch()
        int searchScore = 88;
        int position = Arrays.binarySearch(scores, searchScore);
        System.out.println("Score " + searchScore + " found at index: " + position);

        // COLLECTIONS UTILITY METHODS
        // Collections.sort()
        System.out.println("\nCollections.sort() - Name Sorting");
        Collections.sort(finalRoster, Comparator.comparing(l -> l.name));

        for (Learner l : finalRoster) {
            System.out.println(l.name);
        }

        // Collections.binarySearch()
        int searchIndex = Collections.binarySearch(scoreList,
                new Learner(99, "Test", 88, false, 0, "Java")
        );

        System.out.println("\nCollections.binarySearch(): " + searchIndex);

        // Collections.reverse()
        System.out.println("\nCollections.reverse()");
        Collections.reverse(finalRoster);
        for (Learner l : finalRoster) {
            System.out.println(l.name);
        }

        // Collections.unmodifiableList()
        System.out.println("\nCollections.unmodifiableList()");
        List<Learner> readOnlyRoster = Collections.unmodifiableList(finalRoster);
        for (Learner l : readOnlyRoster) {
            System.out.println(l.name);
        }
    }
}
