import java.util.Scanner;

public class PrintJobQueueManagement {

    static Scanner input = new Scanner(System.in);

    static CircularArrayQueue queue =
            new CircularArrayQueue();

    static int nextJobId = 101;


    public static String generateJobId() {

        return "J" + nextJobId++;
    }


    public static void addJob() {

        System.out.print("Enter student name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter document name: ");
        String document = input.nextLine().trim();

        if (document.isEmpty()) {
            System.out.println("Document cannot be empty.");
            return;
        }

        System.out.print("Enter number of pages: ");

        int pages;

        try {
            pages = Integer.parseInt(input.nextLine());

            if (pages < 1) {
                System.out.println(
                        "Pages must be a positive number."
                );
                return;
            }

        } catch (NumberFormatException e) {

            System.out.println(
                    "Please enter a valid whole number."
            );

            return;
        }

        String id = generateJobId();

        PrintJob job =
                new PrintJob(id, name, document, pages);

        queue.enqueue(job);
    }

    public static void printNextJob() {

        queue.dequeue();
    }

    public static void displayStatus() {

        System.out.println("\n--- QUEUE STATUS ---");

        System.out.println("Size: " + queue.size());

        System.out.println(
                "Capacity: " + queue.getCapacity()
        );

        System.out.println(
                "Front: " + queue.getFront()
        );

        System.out.println(
                "Rear: " + queue.getRear()
        );

        System.out.println(
                "Is Empty: " + queue.isEmpty()
        );

        System.out.println(
                "Is Full: " + queue.isFull()
        );
    }

    public static void loadSampleJobs() {

        queue = new CircularArrayQueue();
        nextJobId = 101;

        String[] names = {
                "apdalle", "kalthuum", "Fatima",
                "cavani", "shahmaad", "mohamed", "maqsuud"
        };

        String[] documents = {
                "Assignment.docx", "Report.pdf",
                "Presentation.pptx", "Notes.docx",
                "Project.pdf", "CV.docx",
                "LabReport.pdf"
        };

        int[] pages = {5, 3, 8, 2, 6, 1, 4};

        for (int i = 0; i < 7; i++) {

            PrintJob job = new PrintJob(
                    generateJobId(),
                    names[i],
                    documents[i],
                    pages[i]
            );

            queue.enqueue(job);
        }
    }

    public static void runAssignmentTest() {

        queue = new CircularArrayQueue();
        nextJobId = 101;

        System.out.println("\n===== STEP 1 =====");

        System.out.println("Size: " + queue.size());
        System.out.println("Empty: " + queue.isEmpty());

        queue.dequeue();

        System.out.println("\n===== STEP 2 =====");

        loadSampleJobs();

        System.out.println("Size: " + queue.size());
        System.out.println("Full: " + queue.isFull());
        System.out.println("Capacity: " + queue.getCapacity());

        System.out.println("\n===== STEP 3 =====");

        queue.dequeue();
        queue.dequeue();

        System.out.println("Size: " + queue.size());

        System.out.println("\n===== STEP 4 =====");

        queue.enqueue(new PrintJob(
                "J105", "Hodan", "Project.pdf", 6
        ));

        queue.enqueue(new PrintJob(
                "J106", "Abdi", "CV.docx", 1
        ));

        queue.displayStorage();

        System.out.println("\n===== STEP 5 =====");

        queue.enqueue(new PrintJob(
                "J107", "Maryan", "LabReport.pdf", 4
        ));

        queue.displayStorage();

        System.out.println("\n===== STEP 6 =====");

        queue.displayAll();

        while (!queue.isEmpty()) {
            queue.dequeue();
        }

        System.out.println("Final size: " + queue.size());
        System.out.println("Empty: " + queue.isEmpty());

        System.out.println("\n===== STEP 7 =====");

        queue.expandCapacity();

        System.out.println(
                "Capacity: " + queue.getCapacity()
        );

        System.out.println(
                "Size: " + queue.size()
        );

        System.out.println("\nALL TESTS COMPLETED.");
    }

    public static void main(String[] args) {

        int choice=-1;

        do {

            System.out.println(
                    "\n================================"
            );

            System.out.println(
                    "   PRINT JOB QUEUE MANAGEMENT"
            );

            System.out.println(
                    "================================"
            );

            System.out.println("1. Add new print job");
            System.out.println("2. Print next job");
            System.out.println("3. Display all jobs");
            System.out.println("4. Queue status");
            System.out.println("5. Display array storage");
            System.out.println("6. Expand capacity");
            System.out.println("7. Load sample jobs");
            System.out.println("8. Run assignment tests");
            System.out.println("0. Exit");

            System.out.print("\nEnter choice: ");

            try {

                choice = Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid menu choice.");
                continue;
            }

            switch (choice) {

                case 1:
                    addJob();
                    break;

                case 2:
                    printNextJob();
                    break;

                case 3:
                    queue.displayAll();
                    break;

                case 4:
                    displayStatus();
                    break;

                case 5:
                    queue.displayStorage();
                    break;

                case 6:
                    queue.expandCapacity();
                    System.out.println(
                            "Capacity expanded successfully."
                    );
                    break;

                case 7:
                    loadSampleJobs();
                    System.out.println(
                            "Seven sample jobs loaded."
                    );
                    break;

                case 8:
                    runAssignmentTest();
                    break;

                case 0:
                    System.out.println(
                            "Program closed. Thank you!"
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Try again."
                    );
            }

        } while (choice != 0);

        input.close();
    }
}