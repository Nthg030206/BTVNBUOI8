/*
Viết một chương trình nhận một câu làm đầu vào và đảo ngược thứ tự các từ trong câu,
nhưng vẫn giữ nguyên thứ tự các ký tự trong từng từ.
Gợi ý: Sử dụng phương thức split(" ") để tách câu thành một mảng các từ.
Sau đó, duyệt mảng này từ cuối về đầu và dùng StringBuilder để ghép các từ lại thành một câu mới.
Ví dụ:
Input: "Java is fun"
Output: "fun is Java"
 */
package BTVNLec7;
import java.util.Scanner;
public class B1 {public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.print("Nhap chuoi: ");
            String n= sc.nextLine();
            String [] words = n.split(" ");
            StringBuilder ghep = new StringBuilder();
            for(int i=words.length-1;i>=0; i--){
                ghep.append(words[i]);
                if(i!=0){
                    ghep.append(" ");
                }
            }
            System.out.println("Chuoi sau khi dao nguoc: "+ ghep.toString());
}}
