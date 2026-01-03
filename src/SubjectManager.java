import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SubjectManager<T extends Subject> {
    private List<T> subjects = new ArrayList<>();

    // Them mon hoc
    public void add(T subject) {
        subjects.add(subject);
    }

    // Xoa theo code
    public void remove(String code) throws Exception {
        Optional<T> found = subjects.stream()
                .filter(s -> s.getCode().equals(code))
                .findFirst();

        if (found.isPresent()) {
            subjects.remove(found.get());
        } else {
            throw new Exception("Khong tim thay mon hoc can xoa!");
        }
    }

    // Hien thi
    public void display() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sach mon hoc rong.");
            return;
        }
        subjects.forEach(System.out::println);
    }

    // Tim kiem theo ten (Stream + Optional)
    public void searchByName(String name) {
        Optional<T> result = subjects.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .findFirst();

        if (result.isPresent()) {
            System.out.println(result.get());
        } else {
            System.out.println("Khong co mon hoc phu hop.");
        }
    }

    // Loc mon hoc co credits > 3
    public void filterByCredits() {
        subjects.stream()
                .filter(s -> s.getCredits() > 3)
                .forEach(System.out::println);
    }
}
