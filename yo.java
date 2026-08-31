import java.util.LinkedList;

class yo {
    String name;
    int rollNo;
    String branch;
    int year;

    public yo(String name, int rollNo, String branch, int year) {
        this.name = name;
        this.rollNo = rollNo;
        this.branch = branch;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student[Name=" + name + ", RollNo=" + rollNo + ", Branch=" + branch + ", Year=" + year + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || !(o instanceof yo)) {
            return false;
        }

        yo s = (yo) o;

        return this.rollNo == s.rollNo &&
               this.year == s.year &&
               this.name.equals(s.name) &&
               this.branch.equals(s.branch);
    }
}

class Collection {
    public static void main(String[] args) {
        LinkedList<yo> l = new LinkedList<yo>();

        l.add(new yo("Ravi", 21, "CSE", 4));
        l.add(new yo("Venky", 56, "CSE", 4));
        l.add(new yo("Mohan", 99, "CSE", 4));

        System.out.println("Initial Student List:");

        for (yo s1 : l) {
            System.out.println(s1);
        }

        System.out.println("----------------------------------------------------------------");
        System.out.println("Removing student: Ravi (Roll No: 21)...");

        l.remove(new yo("Ravi", 21, "CSE", 4));

        System.out.println("----------------------------------------------------------------");
        System.out.println("Updated Student List:");

        for (yo s1 : l) {
            System.out.println(s1);
        }
    }
}
