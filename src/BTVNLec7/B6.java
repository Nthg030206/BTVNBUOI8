/*
 Viết một phương thức nhận một câu (sentence) làm đầu vào và tìm từ dài nhất trong câu đó.
Nếu có nhiều từ cùng độ dài lớn nhất thì trả về từ đầu tiên tìm thấy.
Gợi ý:
Dùng split(" ") để tách câu thành mảng các từ.
Duyệt mảng, theo dõi từ có độ dài lớn nhất bằng length().
Ví dụ:
Input: "The quick brown fox jumps over the lazy dog"
Output: "quick"
 */
package BTVNLec7;
import java.util.Scanner;
public class B6 {
    // Hàm tìm từ dài nhất trong câu
    public static String findLongestWord(String sentence) {
        String[] words = sentence.split(" "); // Tách câu thành các từ
        String longest = words[0];            // Giả sử từ đầu tiên là dài nhất

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word; // Cập nhật nếu gặp từ dài hơn
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap mot cau: ");
        String input = sc.nextLine();
        String result = findLongestWord(input);
        System.out.println("Tu dai nhat la: " + result);
        sc.close();
    }
}
