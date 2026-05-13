import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Reader[] readers = new Reader[5];
        readers[0] = new Reader("Толстой Л.Н.", 1, "Писатель", 1828, 435678);
        readers[1] = new Reader("Крылов И.А.", 2, "Баснописец", 1769, 786435);
        readers[2] = new Reader("Гоголь Н.В.", 3, "Писатель", 1809, 194536);
        readers[3] = new Reader("Есенин С.А.", 4, "Поэт", 1895, 105647);
        readers[4] = new Reader("Пушкин А.С.", 5, "Поэт", 1799, 748034);
        for (Reader r : readers) {
            System.out.println("Введите количество книг:");
            int a = scan.nextInt();
            r.takeBook(a);
            System.out.println("Введите названия книг:");
            String s = scan.next();
            r.takeBook(s);
            System.out.println("Введите количество книг:");
            int a1 = scan.nextInt();
            r.returnBook(a1);
            System.out.println("Введите названия книг:");
            String s1 = scan.next();
            r.returnBook(s1);
        }
    }
}
class Reader {
    String FIO;
    int bilet;
    String faculty;
    int date;
    int phone;
;    Reader(String FIO, int bilet, String faculty, int date, int phone) {
        this.FIO = FIO;
        this.bilet = bilet;
        this.faculty = faculty;
        this.date = date;
        this.phone = phone;
    }

    void takeBook(int n) {
        System.out.printf("%s взял %d книг(у,и)\n", this.FIO, n);
    }

    void takeBook(String... books) {
        System.out.printf("%s взял книги: ", this.FIO);
        for (int i = 0; i < books.length; i++) {
            System.out.print(books[i]);
        }
        System.out.println();
    }

    void returnBook(int n) {
        System.out.printf("%s вернул %d книг(у,и)\n", this.FIO, n);
    }

    void returnBook(String... books) {
        System.out.printf("%s вернул книги: ", this.FIO);
        for (int i = 0; i < books.length; i++) {
            System.out.print(books[i]);
        }
        System.out.println();
    }
}