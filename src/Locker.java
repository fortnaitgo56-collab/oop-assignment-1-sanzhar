public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size){
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }
        if (number < 1) {
            throw new IllegalArgumentException("Error: locker number must be positive");
        }
        this.size = size;
        this.number = number;
        this.owner = null;
    }
    public boolean isFree() {
        return owner == null;
    }
    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Error: student-null");
        }
        if (!isFree()) {
            throw new IllegalStateException("Error: locker " + number + "is occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("Error: bag is very big");
        }
        this.owner = student;

    }
    public void take() {
        if (isFree()) {
            throw new IllegalStateException("Error: locker " + number + "is already free");
        }
        this.owner = null;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size-owner.getBagSize();
    }
    public int getNumber() {
        return number;
    }
    public int getSize() {
        return size;
    }
    public Student getOwner() {
        return owner;
    }

    public String getStatusText() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName() + ", bag " + owner.getBagSize() + "l, empty " + getEmptySpace() + "l";
    }
}
