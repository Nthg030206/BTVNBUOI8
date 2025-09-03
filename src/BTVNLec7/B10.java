/*
 Viết một phương thức nhận vào 2 chuỗi và tìm chuỗi con dài nhất xuất hiện trong cả hai.
Gợi ý:
Đây là một bài khó.
Cách đơn giản: dùng vòng lặp lồng nhau để sinh tất cả chuỗi con có thể của chuỗi ngắn hơn, 
rồi kiểm tra xem chuỗi con đó có tồn tại trong chuỗi dài hơn không bằng contains().
Luôn theo dõi chuỗi con dài nhất tìm được.
Ví dụ
Input: "ABCDEF" và "XBCYDEFZ"
Output: "CDEF"
 */
package BTVNLec7;
import java.util.Scanner;
public class B10{
    // Hàm tìm chuỗi con chung dài nhất
    public static String findLongestSubstring(String s1, String s2) {
        // Xác định chuỗi ngắn và chuỗi dài
        String shorter = (s1.length() < s2.length()) ? s1 : s2;
        String longer = (s1.length() < s2.length()) ? s2 : s1;
        String longest = "";
        // Sinh tất cả chuỗi con của chuỗi ngắn
        for (int i = 0; i < shorter.length(); i++) {
            for (int j = i + 1; j <= shorter.length(); j++) {
                String sub = shorter.substring(i, j);
                // Nếu dài hơn kết quả hiện tại và tồn tại trong chuỗi dài
                if (longer.contains(sub) && sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi 1: ");
        String s1 = sc.nextLine();

        System.out.print("Nhap chuoi 2: ");
        String s2 = sc.nextLine();

        String result = findLongestSubstring(s1, s2);
        System.out.println("Chuoi con chung dai nhat: " + result);

        sc.close();
    }
}
