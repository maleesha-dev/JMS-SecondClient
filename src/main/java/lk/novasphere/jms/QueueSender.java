package lk.novasphere.jms;

import jakarta.jms.*;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.util.Scanner;

public class QueueSender {
    public static void main(String[] args) {
        try {
            InitialContext context = new InitialContext();
            QueueConnectionFactory factory =
                    (QueueConnectionFactory) context.lookup("jms/myQueueConnectionFactory");

            QueueConnection connection = factory.createQueueConnection();
            connection.start();

            QueueSession session = connection.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
            Queue queue = (Queue) context.lookup("jms/myQueue");

            jakarta.jms.QueueSender sender = session.createSender(queue);

            for (int i=0; i< 100; i++){
                TextMessage message = session.createTextMessage();
                message.setText("Hello World");
                sender.send(message);

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

//            Scanner scanner = new Scanner(System.in);
//            while (true) {
//                String line = scanner.nextLine();
//                if (line.equalsIgnoreCase("exit")) {
//                    break;
//                }
//                TextMessage textMessage = session.createTextMessage(line);
//                sender.send(textMessage);
//            }

        } catch (NamingException | JMSException e) {
            throw new RuntimeException(e);
        }
    }
}
