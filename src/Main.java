import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial date (dd/MM/yyyy): ");
        Date n1 = sdf.parse(sc.next());
        System.out.print("Enter the final date (dd/MM/yyyy): ");
        Date n2 = sdf.parse(sc.next());
        long result = (n2.getTime() - n1.getTime());
        System.out.println(TimeUnit.DAYS.convert(result, TimeUnit.MILLISECONDS) + " dia(s);");
        }
    }