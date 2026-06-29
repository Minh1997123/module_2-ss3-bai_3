import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int select = 0;
        int totalEmployee = 0;
        double totalSalary = 0;
        double totalBonus = 0;
        double avgSalary = 0;
        double maxSalary = 0;
        double minSalary = Double.MAX_VALUE;
        while (select != 4) {

            System.out.println("***** Menu nhap luong *****");
            System.out.println("1.\tNhap luong nhan vien");
            System.out.println("2.\tHien thi thong ke");
            System.out.println("3.\tTinh tong so tien thuong cho nhan vien");
            System.out.println("4.\tThoat");
            System.out.print("lua chon cua ban : ");
            select = Integer.parseInt(scanner.nextLine());
            switch (select) {
                case 1:
                    double salary = 0;
                    double bonus = 0;
                    while (salary != (-1)) {
                        String salaryType = "Phan loai la: ";
                        System.out.print("Nhap luong : ");
                        salary = Double.parseDouble(scanner.nextLine());
                        if (salary == (-1)) {
                            select = 0;
                            break;
                        }
                        if (salary > 500000000 || salary < 0) {
                            System.out.println("Muc luong khong hop le");
                            continue;
                        }
                        if (salary < 5000000) {
                            salaryType += "thap";
                            bonus = 5;
                        } else if (salary < 15000000) {
                            salaryType += "trung binh";
                            bonus = 10;
                        }

                        else if (salary < 50000000) {
                            salaryType += " kha";
                            bonus = 15;
                        }

                        else if (salary >= 50000000) {
                            salaryType += "cao";
                            bonus = salary > 100000000 ? 25 : 20;

                        }
                        totalEmployee++;
                        totalSalary += salary;
                        avgSalary = totalSalary / totalEmployee;
                        totalBonus = totalBonus + (salary * ((bonus / 100) + 1));
                        if (salary > maxSalary) {
                            maxSalary = salary;
                        }
                        if (salary < minSalary) {
                            minSalary = salary;
                        }
                        System.out.println(salaryType);
                    }
                    break;
                case 2:
                    if (totalEmployee == 0) {
                        System.out.println("Chua co du lieu");
                        select = 0;
                        continue;
                    }
                    System.out.println("So nhan vien: " + totalEmployee);
                    System.out.println("Tong luong: " + totalSalary);
                    System.out.println("Luong trung binh : " + String.valueOf(avgSalary) + " VND");
                    System.out.println("Luong cao nhat: " + String.valueOf(maxSalary) + " VND");
                    System.out.println("Luong thap nhat: " + String.valueOf(minSalary) + " VND");

                    break;

                case 3:
                    if (totalEmployee == 0) {
                        System.out.println("Chua co du lieu");
                        select = 0;
                        continue;
                    }
                    System.out.println("---Tinh tong so tien thuong nhan vien---");
                    System.out.printf("Tong tien thuong nhan vien la : %.2f vnd \n", totalBonus);

                    break;
                case 4:
                    System.out.println("ket thuc chuong trinh");
                    System.exit(0);
            }
        }
    }
}
