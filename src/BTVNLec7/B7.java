/*
 Viết một chương trình tạo ra từ viết tắt (acronym) từ một cụm từ cho trước bằng cách lấy chữ cái đầu của mỗi từ và viết hoa nó.
Gợi ý:
Dùng split(" ") để tách cụm từ thành các từ riêng lẻ.
Với mỗi từ, lấy ký tự đầu tiên bằng charAt(0) và nối vào chuỗi kết quả.
Ví dụ:
Input: "Object Oriented Programming"
Output: "OOP"
 */
package BTVNLec7;
import java.util.Scanner;
public class B7 {
    // Hàm tạo từ viết tắt
    public static String makeAcronym(String phrase) {
        String[] words = phrase.split(" "); // Tách câu thành các từ
        StringBuilder acronym = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) { // tránh trường hợp từ rỗng
                char firstChar = word.charAt(0);
                acronym.append(Character.toUpperCase(firstChar));
            }
        }
        return acronym.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap mot cum tu: ");
        String input = sc.nextLine();

        String result = makeAcronym(input);
        System.out.println("Tu viet tat: " + result);
        sc.close();
    }
}
