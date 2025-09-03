/*
 Cho một chuỗi URL, hãy viết chương trình để tách các thành phần của nó: giao thức (protocol), tên miền (domain) và đường dẫn (path).
Gợi ý:
Dùng indexOf("://") để tìm vị trí kết thúc của giao thức.
Dùng indexOf("/", startIndex) để tìm vị trí kết thúc của tên miền.
substring() là công cụ chính để cắt chuỗi.
Ví dụ:
Input:
https://dtu.edu.vn/portals/0/home.aspx
Output:
Protocol: https
Domain: dtu.edu.vn
Path: /portals/0/home.aspx
 */
package BTVNLec7;
import java.util.Scanner;
public class B5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap URL: ");
        String url = sc.nextLine();
        // Tìm vị trí "://"
        int protocolEnd = url.indexOf("://");
        String protocol = url.substring(0, protocolEnd);
        // Vị trí bắt đầu domain
        int domainStart = protocolEnd + 3;
        // Tìm dấu '/' đầu tiên sau domain
        int domainEnd = url.indexOf("/", domainStart);
        String domain, path;
        if (domainEnd == -1) {
            // Nếu không có path thì domain kéo tới hết
            domain = url.substring(domainStart);
            path = "/";
        } else {
            domain = url.substring(domainStart, domainEnd);
            path = url.substring(domainEnd);
        }
        // In kết quả
        System.out.println("Protocol: " + protocol);
        System.out.println("Domain: " + domain);
        System.out.println("Path: " + path);
        sc.close();
    }
}


