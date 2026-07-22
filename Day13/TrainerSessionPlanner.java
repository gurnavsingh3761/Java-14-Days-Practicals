package Day13;

import java.util.Scanner;

class Session {

    String topic;
    int duration;
    String trainer;
    String room;

    Session(String topic, int duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;
    }

   
    Session(String topic, int duration) {
        this(topic, duration, "Mahendra Yadav", "Lab 3");
    }

    
    Session(String topic) {
        this(topic, 2, "Mahendra Yadav", "Lab 3");
    }

   
    void displaySession() {
        System.out.println("\nSESSION DETAILS");
        System.out.println("Topic: " + topic);
        System.out.println("Duration: " + duration + " hours");
        System.out.println("Trainer: " + trainer);
        System.out.println("Room: " + room);
    }
}

public class TrainerSessionPlanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Topic: ");
	        String topic = sc.nextLine();

	        System.out.print("Duration: ");
	        int duration = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Trainer: ");
	        String trainer = sc.nextLine();

	        System.out.print("Room: ");
	        String room = sc.nextLine();

	        // Create object using complete constructor
	        Session s1 = new Session(topic, duration, trainer, room);

	        s1.displaySession();

	        sc.close();

	}

}