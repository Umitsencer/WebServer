import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class NewWebServer {
    public static void main(String[] args) {
        int port = 1989;

        String name = "Ümit Sencer";
        String studentNo = "1240505001";

        // HTML içeriği
        String html = "<!doctype html>\r\n" +
                "<html lang='tr'>\r\n" +
                "<head>\r\n" +
                "  <meta charset='utf-8'>\r\n" +
                "  <title>" + name + "</title>\r\n" +
                "  <style>\r\n" +
                "    body { background:#e6f7ff; font-family:'Segoe UI', Tahoma, Arial, sans-serif; color:#222; padding:30px; }\r\n" +
                "    h1 { color:#2e8b57; font-size:40px; margin-bottom:10px; }\r\n" + // yeşil renk
                "    h2 { color:#333; font-size:28px; margin-top:0; }\r\n" +
                "    p { font-size:18px; line-height:1.7; text-align:justify; }\r\n" +
                "    .highlight { background:#ccf2ff; padding:10px; border-radius:8px; }\r\n" +
                "  </style>\r\n" +
                "</head>\r\n" +
                "<body>\r\n" +
                "  <h1>" + name + "</h1>\r\n" +
                "  <h2>Öğrenci No: " + studentNo + "</h2>\r\n" +
                "  <div class='highlight'>\r\n" +
                "    <p>Ben " + name + ", Kırklareli Üniversitesi Yazılım Mühendisliği öğrencisiyim. Yazılım dünyasında özellikle <strong>web geliştirme</strong>, <strong>socket programlama</strong> ve <strong>Java</strong> ile sistem seviyesinde uygulamalar geliştirmek ilgimi çekiyor.</p>\r\n" +
                "    <p>Amacım; kullanıcı deneyimini ön planda tutan, güvenli ve etkili yazılımlar geliştirmek. Aynı zamanda yeni teknolojileri öğrenmeye, kendimi sürekli geliştirmeye önem veriyorum. Bu sayfa, Java ile yazılmış basit bir <em>socket tabanlı web sunucusunun</em> bir örneğidir.</p>\r\n" +
                "  </div>\r\n" +
                "</body>\r\n" +
                "</html>";

        byte[] body = html.getBytes(StandardCharsets.UTF_8);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Sunucu başlatıldı: http://localhost:" + port);

            while (true) {
                try (Socket client = serverSocket.accept()) {
                    System.out.println("Yeni bağlantı: " + client.getInetAddress());

                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
                    String requestLine = reader.readLine();
                    System.out.println("İstek: " + requestLine);

                    String header;
                    while ((header = reader.readLine()) != null && !header.isEmpty()) {
                        // Header'ları görmek istersen açabilirsin: System.out.println(header);
                    }

                    OutputStream out = client.getOutputStream();
                    String responseHeaders =
                            "HTTP/1.1 200 OK\r\n" +
                                    "Content-Type: text/html; charset=UTF-8\r\n" +
                                    "Content-Length: " + body.length + "\r\n" +
                                    "Connection: close\r\n" +
                                    "\r\n";

                    out.write(responseHeaders.getBytes(StandardCharsets.UTF_8));
                    out.write(body);
                    out.flush();

                } catch (IOException e) {
                    System.err.println("İstek işlenirken hata: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("Sunucu başlatılamadı: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
