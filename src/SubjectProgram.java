import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SubjectProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SubjectManager<Subject> manager = new SubjectManager<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Hien thi danh sach mon hoc");
            System.out.println("2. Them mon hoc");
            System.out.println("3. Xoa mon hoc");
            System.out.println("4. Tim kiem mon hoc theo ten");
            System.out.println("5. Loc mon hoc theo tin chi");
            System.out.println("6. Thoat");
            System.out.print("Chon: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        manager.display();
                        break;

                    case 2:
                        System.out.print("Nhap code: ");
                        String code = sc.nextLine();

                        System.out.print("Nhap ten mon hoc: ");
                        String name = sc.nextLine();

                        System.out.print("Nhap so tin chi: ");
                        int credits = Integer.parseInt(sc.nextLine());
                        if (credits < 0 || credits > 10) {
                            throw new InvalidCreditsException("So tin chi khong hop le!");
                        }

                        System.out.print("Nhap ngay bat dau (dd-MM-yyyy): ");
                        LocalDate date = LocalDate.parse(sc.nextLine(), formatter);

                        manager.add(new Subject(code, name, credits, date));
                        System.out.println("Them mon hoc thanh cong.");
                        break;

                    case 3:
                        System.out.print("Nhap code mon hoc can xoa: ");
                        manager.remove(sc.nextLine());
                        System.out.println("Xoa mon hoc thanh cong.");
                        break;

                    case 4:
                        System.out.print("Nhap ten mon hoc can tim: ");
                        manager.searchByName(sc.nextLine());
                        break;

                    case 5:
                        manager.filterByCredits();
                        break;

                    case 6:
                        System.out.println("Thoat chuong trinh.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (InvalidCreditsException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap dung dinh dang so!");
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }
    }
}
