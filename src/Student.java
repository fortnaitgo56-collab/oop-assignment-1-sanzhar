public class Student {
    private String name;
    private int bagSize;
    public Student(String name, int bagSize) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Error: student name not correct");
        }
        setBagSize(bagSize);
        this.name = name.trim();
    }
    public String getName() {
        return name;
    }
    public int getBagSize() {
        return bagSize;
    }
    public void setBagSize(int bagSize) {
        if (bagSize < 1 || bagSize > 100) {
            throw new IllegalArgumentException("Error: a bag size only 1-100");
        }
        this.bagSize = bagSize;
    }
}
