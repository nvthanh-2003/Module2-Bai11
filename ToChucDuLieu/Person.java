package ToChucDuLieu;

import java.util.LinkedList;
import java.util.Queue;

class Person {
    String hoTen;
    String gioiTinh;
    String ngaySinh;

    public Person(String hoTen, String gioiTinh, String ngaySinh) {
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
    }

    @Override
    public String toString() {
        return hoTen + " | " + gioiTinh + " | " + ngaySinh;
    }
}

    class PersonnelManager {
    public static void main(String[] args) {
        Person[] records = {
                new Person("An", "Nam", "1990-01-01"),
                new Person("Bình", "Nữ", "1992-05-10"),
                new Person("Chi", "Nữ", "1995-03-20"),
                new Person("Danh", "Nam", "1998-12-25")
        };

        Queue<Person> nuQueue = new LinkedList<>();
        Queue<Person> namQueue = new LinkedList<>();

        for (Person p : records) {
            if (p.gioiTinh.equalsIgnoreCase("Nữ")) {
                nuQueue.add(p);
            } else {
                namQueue.add(p);
            }
        }

        System.out.println("Dữ liệu sau khi tổ chức lại:");

        while (!nuQueue.isEmpty()) {
            System.out.println(nuQueue.poll());
        }

        while (!namQueue.isEmpty()) {
            System.out.println(namQueue.poll());
        }
    }
}
