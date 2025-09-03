/*
Viết một chương trình đếm chính xác số lượng từ trong một chuỗi, bỏ qua các khoảng trắng thừa ở đầu, cuối hoặc giữa các từ.
Gợi ý
Dùng trim() để xóa khoảng trắng ở đầu và cuối chuỗi.
Dùng split("\\s+") để tách chuỗi thành các từ dựa trên một hoặc nhiều khoảng trắng.
Độ dài của mảng kết quả chính là số lượng từ.
Ví dụ:
Input: " Java is a powerful language "
Output: Số từ trong chuỗi là: 5
 */
package BTVNLec7;
import java.util.Scanner;
public class B8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String input = sc.nextLine();

        // Xóa khoảng trắng thừa ở đầu và cuối
        String trimmed = input.trim();

        // Nếu chuỗi rỗng sau khi trim thì có 0 từ
        if (trimmed.isEmpty()) {
            System.out.println("So tu trong chuoi la: 0");
        } else {
            // Tách chuỗi theo khoảng trắng (một hoặc nhiều)
            String[] words = trimmed.split("\\s+");
            System.out.println("So tu trong chuoi la: " + words.length);
        }

        sc.close();
    }
}

