package ua.edu.ucu.apps.orders.mail;

public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String subject = "Happy birthday!";
        String body = MailTemplate.greeting(client)
                + "\nWishing you a wonderful birthday!";
        return new Mail(client.getEmail(), subject, body);
    }
}
