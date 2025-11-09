package com.agurlap.agri.dto;

import java.util.List;

public class EmailRequestDTO {
    private List<String> recipientsEmails;
    private String subject;
    private String body;
    private String attachmentPath;

    public EmailRequestDTO() {
    }

    public EmailRequestDTO(List<String> recipientsEmails, String subject, String body, String attachmentPath) {
        this.recipientsEmails = recipientsEmails;
        this.subject = subject;
        this.body = body;
        this.attachmentPath = attachmentPath;
    }

    public List<String> getRecipientsEmails() {
        return recipientsEmails;
    }

    public void setRecipientsEmails(List<String> recipientsEmails) {
        this.recipientsEmails = recipientsEmails;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getAttachmentPath() {
        return attachmentPath;
    }

    public void setAttachmentPath(String attachmentPath) {
        this.attachmentPath = attachmentPath;
    }
}
