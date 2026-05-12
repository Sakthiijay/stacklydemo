package services;

public class EmailService {
    private String smtpHost;
    private int smtpPort;
    private int emailsSent;
    private long createdTimestamp;
    
    public EmailService() {
        System.out.println("    EmailService: Constructor called");
        this.emailsSent = 0;
    }
    
    public void setSmtpHost(String smtpHost) {
        this.smtpHost = smtpHost;
    }
    
    public void setSmtpPort(int smtpPort) {
        this.smtpPort = smtpPort;
    }
    
    public void setCreatedTimestamp(long createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }
    
    public void sendEmail(String to, String subject, String body) {
        emailsSent++;
        System.out.println("    EmailService: Sending email to: " + to);
        System.out.println("      Subject: " + subject);
        System.out.println("      SMTP: " + smtpHost + ":" + smtpPort);
        System.out.println("      Total sent: " + emailsSent);
    }
    
    public void displayInfo() {
        System.out.println("    EmailService Info - SMTP: " + smtpHost + ":" + smtpPort + 
                         ", Emails Sent: " + emailsSent +
                         ", Created: " + createdTimestamp);
    }
}