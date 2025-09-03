/*
 Người dùng nhập tên có thể bị thừa khoảng trắng và viết hoa/viết thường lộn xộn.
Mục tiêu: Tên chuẩn → mỗi từ viết hoa chữ cái đầu, các chữ cái còn lại viết thường.
Ví dụ:
Input: " ngUYen vAn a "
Output: "Nguyen Van A"
 */
package BTVNLec7;
import java.util.Scanner;
public class B2 {public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.println("Nhap ten: ");
            String n=sc.nextLine();
            n=n.trim(); //Loại bỏ khoảng trắng đầu cuối
            String [] words = n.split("\\s+");//tạo 1 mảng các ptu là các từ trong chuỗi,tách theo khoảng trắng
            StringBuilder doi = new StringBuilder(); //StringBuidel giúp nối chuỗi hiệu quả hơn +
            for(String thay: words){
                //Vòng lặp for: duyệt lần lượt từng phần tử trong mảng words.
               //Mỗi lần lặp, thay sẽ là một từ.
                if(thay.length()>0){
                    String formatted= thay.substring(0,1).toUpperCase() 
                            + thay.substring(1).toLowerCase(); 
                    /*substring(0,1) → lấy ký tự đầu tiên của từ.
                      toUpperCase() → chuyển thành chữ hoa.
                      substring(1) → lấy các ký tự còn lại (từ vị trí 1 đến hết).
                      toLowerCase() → chuyển các ký tự còn lại thành chữ thường.*/
                    doi.append(formatted).append(" ");
                    //Nối từ đã chuẩn hóa (formatted) vào doi.
                    //Sau đó nối thêm " " để ngăn cách với từ tiếp theo.
            }  
}
             System.out.println("Ten sau khi chuan hoa: " + doi.toString().trim());
}
}
