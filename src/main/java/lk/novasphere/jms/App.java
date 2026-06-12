package lk.novasphere.jms;

import jakarta.jms.*;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try {
            InitialContext context = new InitialContext();
            TopicConnectionFactory factory =
                    (TopicConnectionFactory) context.lookup("jms/myTopicConnectionFactory");

            TopicConnection connection = factory.createTopicConnection();
            connection.start();

            TopicSession session = connection.createTopicSession(false, TopicSession.AUTO_ACKNOWLEDGE);
            Topic topic = (Topic) context.lookup("myTopic");
            TopicPublisher publisher = session.createPublisher(topic);

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter message or type 'exit' to exit: ");

            while (true) {
                String line = sc.nextLine();
                if (line.equalsIgnoreCase("exit")) {
                    break;
                }
                TextMessage textMessage = session.createTextMessage();
                textMessage.setText(line);
                publisher.publish(textMessage);
            }

        } catch (NamingException | JMSException e) {
            throw new RuntimeException(e);
        }
    }
}
