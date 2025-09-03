/*
 Cho một chuỗi các chữ số, hãy viết chương trình sử dụng StringBuilder để chèn dấu phẩy (,) làm dấu phân cách hàng nghìn.
Gợi ý:
Sử dụng StringBuilder và một vòng lặp chạy ngược từ cuối chuỗi.
Dùng phương thức insert(index, ",") sau mỗi 3 ký tự.
Ví dụ:
Input: "1234567890"
Output: "1,234,567,890"
 */
package BTVNLec7;
import java.util.Scanner;
public class B9 {
    public static String addCommas(String number) {
        StringBuilder sb = new StringBuilder(number);

        // Đếm từ cuối chuỗi, cứ 3 số thì chèn dấu phẩy
        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, ",");
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so: ");
        String input = sc.nextLine();
        String result = addCommas(input);
        System.out.println("So sau khi chen dau phay: " + result);
        sc.close();
    }
}

