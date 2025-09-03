/*
 Hai chuỗi được gọi là Anagram nếu chúng chứa cùng các ký tự với cùng số lượng,
nhưng có thể theo thứ tự khác nhau. Hãy viết một phương thức để kiểm tra xem hai chuỗi có phải là Anagram hay không.
Gợi ý:
Chuyển cả hai chuỗi thành chữ thường.
Chuyển chúng thành mảng ký tự bằng toCharArray().
Sắp xếp cả hai mảng bằng Arrays.sort().
Cuối cùng, so sánh hai mảng đã sắp xếp.
Ví dụ:
Input: "listen" và "silent"
Output: Hai chuỗi là Anagram.
Input: "hello" và "world"
Output: Hai chuỗi không phải là Anagram.
 */
package BTVNLec7;
import java.util.Arrays;
import java.util.Scanner;
public class B4 {
    // Hàm kiểm tra hai chuỗi có phải Anagram không
    public static boolean isAnagram(String str1, String str2) {
        // Bỏ khoảng trắng, chuyển về chữ thường
        str1 = str1.replaceAll("\\s+", "").toLowerCase();
        str2 = str2.replaceAll("\\s+", "").toLowerCase();
        // Nếu độ dài khác nhau thì chắc chắn không phải Anagram
        if (str1.length() != str2.length()) {
            return false;
        }
        // Chuyển chuỗi thành mảng ký tự
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        // Sắp xếp 2 mảng ký tự
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        // So sánh sau khi sắp xếp
        return Arrays.equals(arr1, arr2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Nhập 2 chuỗi từ bàn phím
        System.out.print("Nhap chuoi 1: ");
        String s1 = sc.nextLine();
        System.out.print("Nhap chuoi 2: ");
        String s2 = sc.nextLine();
        // Gọi hàm kiểm tra
        if (isAnagram(s1, s2)) {
            System.out.println("Hai chuoi la Anagram.");
        } else {
            System.out.println("Hai chuoi khong la Anagram.");
        }
        sc.close();
    }
}

