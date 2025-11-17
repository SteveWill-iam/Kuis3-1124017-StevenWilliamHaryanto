
import java.util.*;

class EmptyListException extends Exception {

    public EmptyListException(String message) {
        super(message);
    }
}

class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}

class ListUtil<T extends Number> {

    private List<T> list = new ArrayList<>();

    public List<T> listSort() {
        List<T> sorted = new ArrayList<>(list);
        sorted.sort(Comparator.comparingDouble(Number::doubleValue));
        return sorted;
    }
}

class CLIUtil {

    Scanner scan = new Scanner(System.in);

    public Number getNumber() throws InvalidInputException {
        String input = scan.nextLine().trim();
        try {
            if (input.contains(".")) {
                return Double.parseDouble(input);
            } else {
                return Integer.parseInt(input);
            }
        } catch (Exception e) {
            throw new InvalidInputException("Error : Input bukan Angka");
        }
    }
}

class StatisticList<T> {

    private List<T> data = new ArrayList<>();

    public void add(T value) {
        data.add(value);
    }

    public double getAverage() throws EmptyListException {
        if (data.isEmpty()) {
            throw new EmptyListException("Error : List kosong");
        }

        double sum = 0;
        for (T value : data) {
            sum += ((Double) value);
        }
        return sum / data.size();
    }

    public T getMax() throws EmptyListException {
        if (data.isEmpty()) {
            throw new EmptyListException("Error : List kosong");
        }
    }

    public T getMin() throws EmptyListException {
        if (data.isEmpty()) {
            throw new EmptyListException("Error : List kosong");
        }
    }

    public double getMedian() throws EmptyListException {
        if (data.isEmpty()) {
            throw new EmptyListException("Error : List kosong");
        }
    }

    public List<T> getAll() {
        return data;
    }

}

public class Quiz3 {
    public static void main(String[] args) {
        StatisticList<Number> list = new StatisticList<>();
        Scanner scan = new Scanner(System.in);

        OUTER:
        while (true) {
            System.out.println("___________________________");
            System.out.println("Menu Utama :");
            System.out.println("1. Tambah Angka");
            System.out.println("2. Tampilkan Rata-Rata");
            System.out.println("3. Tampilkan Nilai Maksimum");
            System.out.println("4. Tampilkan Nilai Minimum");
            System.out.println("5. Tampilkan Median");
            System.out.println("6. Tampilkan Daftar (Sorted)");
            System.out.println("0. Keluar");
            int pilihan = scan.nextInt();
            switch (pilihan) {
                case 0:
                    System.out.println("Keluar Menu");
                    break OUTER;
                case 1:
                    System.out.println("Masukan Angka :");
                    int input = scan.nextInt();
                    list.add(input);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    System.out.println("\nDaftar Angka yang dimasukkan: " + list.getAll());
                    break;
                default:
                    System.out.println("Input menu utama salah coba ulang!");
                    break;
            }
        }


    }
}
