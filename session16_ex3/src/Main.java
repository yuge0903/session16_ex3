import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static List<Message> messages = new ArrayList<>();

    static DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    static DateTimeFormatter dateTimeFormatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");


    public static void sendMessage() {

        System.out.print("Nhập tên người gửi: ");
        String sender = sc.nextLine();

        System.out.print("Nhập nội dung: ");
        String content = sc.nextLine();

        Message message = new Message(
                sender,
                content,
                LocalDateTime.now()
        );

        messages.add(message);

        System.out.println("Gửi thành công.");
    }


    public static void showHistory() {

        if (messages.isEmpty()) {

            System.out.println("Chưa có tin nhắn.");

            return;
        }

        System.out.println("\n===== LỊCH SỬ CHAT =====");

        for (Message m : messages) {

            System.out.println(
                    "Người gửi: " + m.getSender()
            );

            System.out.println(
                    "Nội dung: " + m.getContent()
            );

            System.out.println(
                    "Thời gian: "
                            + m.getTimestamp()
                            .format(dateTimeFormatter)
            );

            System.out.println("-------------------");
        }
    }


    public static void filterBySender() {

        System.out.print(
                "Nhập tên người gửi: "
        );

        String sender = sc.nextLine();

        List<Message> result = messages
                .stream()
                .filter(m ->
                        m.getSender()
                                .equalsIgnoreCase(sender))
                .collect(Collectors.toList());

        if (result.isEmpty()) {

            System.out.println(
                    "Không tìm thấy tin nhắn."
            );

            return;
        }

        System.out.println(
                "\n===== KẾT QUẢ ====="
        );

        result.forEach(System.out::println);
    }


    public static void filterByDate() {

        try {

            System.out.print(
                    "Nhập ngày (dd/MM/yyyy): "
            );

            String input = sc.nextLine();

            LocalDate date =
                    LocalDate.parse(
                            input,
                            dateFormatter
                    );

            List<Message> result =
                    messages.stream()

                            .filter(m ->
                                    m.getTimestamp()
                                            .toLocalDate()
                                            .equals(date))

                            .collect(Collectors.toList());

            if (result.isEmpty()) {

                System.out.println(
                        "Không có tin nhắn."
                );

                return;
            }

            System.out.println(
                    "\n===== KẾT QUẢ ====="
            );

            result.forEach(System.out::println);

        }

        catch (DateTimeParseException e) {

            System.out.println(
                    "Sai định dạng ngày."
            );

            System.out.println(
                    "Định dạng đúng: dd/MM/yyyy"
            );
        }
    }



    public static void main(String[] args) {

        while (true) {

            System.out.println(
                    "\n===== MENU CHAT ====="
            );

            System.out.println(
                    "1. Gửi tin nhắn"
            );

            System.out.println(
                    "2. Xem lịch sử chat"
            );

            System.out.println(
                    "3. Lọc theo người gửi"
            );

            System.out.println(
                    "4. Lọc theo ngày"
            );

            System.out.println(
                    "0. Thoát"
            );

            System.out.print(
                    "Chọn: "
            );

            int choice =
                    Integer.parseInt(
                            sc.nextLine()
                    );

            switch (choice) {

                case 1:

                    sendMessage();

                    break;

                case 2:

                    showHistory();

                    break;

                case 3:

                    filterBySender();

                    break;

                case 4:

                    filterByDate();

                    break;

                case 0:

                    System.out.println(
                            "Kết thúc chương trình."
                    );

                    System.exit(0);

                default:

                    System.out.println(
                            "Lựa chọn không hợp lệ."
                    );
            }
        }
    }
}