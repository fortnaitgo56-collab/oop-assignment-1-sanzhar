import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        LockerRoom room = new LockerRoom(n);
        String[] sizes = sc.nextLine().trim().split(" ");
        for (String s : sizes) {
            try {
                room.addLocker(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be a number");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] w = line.split(" ");
            try {
                if (w[0].equals("put")) {
                    int size = Integer.parseInt(w[2]);
                    System.out.println(room.put(new Student(w[1], size)));
                } else if (w[0].equals("take")) {
                    System.out.println(room.take(w[1]));
                } else if (w[0].equals("where")) {
                    System.out.println(room.where(w[1]));
                } else if (w[0].equals("status")) {
                    System.out.print(room.status());
                } else if (w[0].equals("report")) {
                    System.out.println(room.report());
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: a bag must have 1-100 l");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: not enough arguments");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}