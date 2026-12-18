public class Main {

    // Method with no parameters
    static void welcome() {
        System.out.println("Welcome to my Java life simulation.\n");
    }

    // Method with a single parameter
    static void name(String name) {
        System.out.format("Name: %s\n\n", name);
    }

    // Method with multiple parameters
    static void profile(String city, String rank, int age) {
        System.out.format("City: %s\nROTC Rank: %s\nAge: %d\n\n", city, rank, age);
    }

    // Method with return value
    static String faithLevel(String situation, int stress, int prayer) {
        System.out.format("Life Situation: %s\n", situation);

        if (prayer >= stress) {
            return "Faith is stronger than the battle.";
        } else {
            return "Need more time with God. Stay grounded.";
        }
    }

    // Method with multiple subjects and returns average
    static double computeAverage(String student, int it, int math, int life) {
        double ave = (it + math + life) / 3.0;
        System.out.format("\nStudent: %s\nAverage: %.2f\n", student, ave);
        if (ave >= 75) {
            System.out.println("Status: PASSED");
        } else {
            System.out.println("Status: FAILED");
        }
        return ave;
    }

    public static void main(String[] args) {

        welcome();

        name("Steven P. Payapaya");

        profile("Cabadbaran City", "3rd Class Officer", 19);

        String reflection = faithLevel("Overthinking but staying strong", 6, 9);
        System.out.println("Reflection: " + reflection + "\n");

        computeAverage("Steven P. Payapaya", 89, 92, 87);
        System.out.println("Final Average: " + computeAverage("Steven P. Payapaya", 89, 92, 87));
    }
}