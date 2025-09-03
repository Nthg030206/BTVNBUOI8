/*
 Viết một chương trình để nén một chuỗi bằng cách thay thế các ký tự lặp lại liên tiếp bằng ký tự đó kèm theo số lần lặp.
Gợi ý: Duyệt qua chuỗi, sử dụng một biến đếm để theo dõi số lần lặp lại của ký tự hiện tại. Khi ký tự thay đổi, 
thêm ký tự trước đó và số lần lặp vào StringBuilder.
Ví dụ:
Input: "AAABBCDDDD"
Output: "A3B2C1D4"
 */
package BTVNLec7;
import java.util.Scanner;
public class B3 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: "); // Gọi hàm nén và in kết quả
        String chuoi= sc.nextLine();
        String ketQua = compress(chuoi);
        System.out.print("Chuoi da nen: " + ketQua);
        sc.close(); // đóng Scanner để tránh leak tài nguyên
    }
    public static String compress(String s) {
        StringBuilder result = new StringBuilder(); // Dùng StringBuilder để ghép chuỗi kết quả
        int count = 1; // Biến đếm số lần xuất hiện liên tiếp của ký tự hiện tại

        for (int i = 0; i < s.length(); i++) { // Duyệt từng ký tự trong chuỗi
            // Nếu chưa phải ký tự cuối và ký tự hiện tại == ký tự kế tiếp
            if (i < s.length() - 1 && s.charAt(i) == s.charAt(i + 1)) {
                count++; // tăng biến đếm nếu ký tự trùng nhau
            } else {
                // Nếu khác (hoặc đã đến cuối chuỗi) → thêm ký tự + số lần lặp vào kết quả
                result.append(s.charAt(i)).append(count);
                count = 1; // reset lại biến đếm để chuẩn bị cho ký tự mới
            }
        }
        return result.toString(); // Trả về chuỗi sau khi nén
    }
}

