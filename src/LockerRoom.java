public class LockerRoom {
    private Locker[] lockers;
    private int count;
    public LockerRoom( int capacity ) {
        if (capacity < 1 ) {
            throw new IllegalArgumentException("Error: capacity must be at least 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }
    public void addLocker( int size) {
        if (count >= lockers.length) {
            throw new IllegalStateException("Error: locker room is full");
        }
        Locker locker = new Locker(count +1, size );
        lockers[count] = locker;
        count ++;
    }
    public String put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < count; i++ ) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(student.getName())) {
                return "Error: already has a locker";
            }
        }
        int bestIndex = -1;
        for (int i=0; i <count; i++) {
            Locker cur= lockers[i];
            if (cur.isFree() && cur.getSize() >= student.getBagSize()) {
                if (bestIndex == -1 || cur.getSize() < lockers[bestIndex].getSize()) {
                    bestIndex = i;
                }
            }
        }
        if (bestIndex == -1) {
            return "Error: no free locker";
        }
        lockers[bestIndex].put(student);
        Locker c =lockers[bestIndex];
        return student.getName() + " -> locker " + c.getNumber() + " (" + c.getSize() + "l)";
    }
    public String take(String name) {
        if (name == null || name.isBlank()) {
            return "Error: no student empty";
        }
        String target = name.trim();
        for (int i =0; i <count; i++) {
            Locker c = lockers[i];
            if (!c.isFree() && c.getOwner().getName().equals(target)) {
                c.take();
                return target + " took the bag from locker " + c.getNumber();
            }
        }
        return "Error: " + target + " has no locker";

    }
    public String status() {
        String s = "";
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) s += l.getStatusText() + "\n";
            else s += "Locker " + l.getNumber() + " (" + l.getSize() + " l): " + l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l\n";
        }
        return s;
    }
    public String where(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return name + ": locker " + lockers[i].getNumber();
            }
        }
        return "Error: " + name + " has no locker";
    }
    public String report() {
        String s = "";
        int occupied = 0, freeVol = 0, occVol = 0, bags = 0;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            s += l.getStatusText() + "\n";
            if (l.isFree()) freeVol += l.getSize();
            else { occupied++; occVol += l.getSize(); bags += l.getOwner().getBagSize(); }
        }
        s += "Occupied lockers: " + occupied + " of " + count + "\n";
        s += "Free volume: " + freeVol + " l\n";
        s += "Occupied volume: " + occVol + " l (bags " + bags + " l, empty " + (occVol - bags) + " l)";
        return s;
    }
}
