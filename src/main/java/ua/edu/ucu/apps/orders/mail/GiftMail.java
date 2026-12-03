package ua.edu.ucu.apps.orders.mail;

public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String subject = "A gift for you";
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        String body = MailTemplate.greeting(client)
                + "\nWe have prepared a special gift for you: " + gift + ".";
        return new Mail(client.getEmail(), subject, body);
    }
}
