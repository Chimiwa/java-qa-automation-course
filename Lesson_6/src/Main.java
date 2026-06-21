import java.util.*;

class Student {
    String name;
    int group;
    int course;
    List<Integer> grades;


    public Student(String name, int group, int course, List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public double getAverageGrade() {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }

    public void nextCourse() {
        if (getAverageGrade() >= 3) {
            course++;
        }
    }
    public int getGroup() {
        return group;
    }
    public int getCourse() {
        return course;
    }
    public String getName() {
        return name;
    }
}
class PhoneBook {
    private Map<String, List<String>> phoneBook = new HashMap<>();

    public void add(String surname, String phoneNumber) {
        phoneBook.computeIfAbsent(surname, k -> new ArrayList<>()).add(phoneNumber);
    }

    public List<String> get(String surname) {
        return phoneBook.getOrDefault(surname, Collections.emptyList());
    }
}
public class Main {
    public static void dontPass(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getAverageGrade() < 3) {
                iterator.remove();
            }
        }
    }

    public static void pass(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.nextCourse();
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }

    public static void showPass(Set<Student> students) {
        System.out.println("Переведённые студенты на следующий курс:");
        for (Student student : students) {
            if (student.getCourse() > 1) {
                System.out.println(student.getName() + " (" + student.getGroup() + ") теперь на курсе " + student.getCourse());
            }
        }
    }

    public static void showDontPass(Set<Student> students, Set<Student> originalStudents) {
        System.out.println("Отчисленные студенты:");
        for (Student student : originalStudents) {
            if (!students.contains(student)) {
                System.out.println(student.getName() + " (" + student.getGroup() + ") был отчислен.");
            }
        }
    }
    public static  void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Иван", 101, 1, List.of(5, 4, 4, 5)));
        students.add(new Student("Пётр", 102, 1, List.of(2, 3, 2, 3)));
        students.add(new Student("Анна", 201, 2, List.of(5, 5, 4, 4)));
        students.add(new Student("Мария", 202, 2, List.of(3, 3, 3, 3)));
        Set<Student> originalStudents = new HashSet<>(students);
        dontPass(students);
        pass(students);
        System.out.println("Задание 1:");
        showPass(students);
        showDontPass(students, originalStudents);
        System.out.println("Задание 2:");
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иванов", "111-11-11");
        phoneBook.add("Петров", "222-22-22");
        phoneBook.add("Иванов", "333-33-33");
        phoneBook.add("Сидоров", "444-44-44");
        System.out.println("Иванов: " + phoneBook.get("Иванов"));
        System.out.println("Петров: " + phoneBook.get("Петров"));
        System.out.println("Смирнов: " + phoneBook.get("Смирнов"));
    }
}