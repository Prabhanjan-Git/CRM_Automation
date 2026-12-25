package model;

import java.time.LocalDateTime;

public class SmsNotificationAudit {

    private long id;

    private String notificationId;
    private String messageId;
    private String requestId;

    private String senderMsisdn;
    private String customerMsisdn;

    private String notificationText;

    private String templateId;
    private String templateMasterId;

    private String status;
    private String errorCode;
    private String error;

    private String providerName;
    private String providerReferenceId;

    private String srNumber;

    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(
            String notificationId) {

        this.notificationId = notificationId;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(
            String messageId) {

        this.messageId = messageId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(
            String requestId) {

        this.requestId = requestId;
    }

    public String getSenderMsisdn() {
        return senderMsisdn;
    }

    public void setSenderMsisdn(
            String senderMsisdn) {

        this.senderMsisdn = senderMsisdn;
    }

    public String getCustomerMsisdn() {
        return customerMsisdn;
    }

    public void setCustomerMsisdn(
            String customerMsisdn) {

        this.customerMsisdn = customerMsisdn;
    }

    public String getNotificationText() {
        return notificationText;
    }

    public void setNotificationText(
            String notificationText) {

        this.notificationText = notificationText;
    }

    public String getTemplateId() {
        return templateId;
    }

    public void setTemplateId(
            String templateId) {

        this.templateId = templateId;
    }

    public String getTemplateMasterId() {
        return templateMasterId;
    }

    public void setTemplateMasterId(
            String templateMasterId) {

        this.templateMasterId = templateMasterId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(
            String errorCode) {

        this.errorCode = errorCode;
    }

    public String getError() {
        return error;
    }

    public void setError(
            String error) {

        this.error = error;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(
            String providerName) {

        this.providerName = providerName;
    }

    public String getProviderReferenceId() {
        return providerReferenceId;
    }

    public void setProviderReferenceId(
            String providerReferenceId) {

        this.providerReferenceId =
                providerReferenceId;
    }

    public String getSrNumber() {
        return srNumber;
    }

    public void setSrNumber(
            String srNumber) {

        this.srNumber = srNumber;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(
            LocalDateTime createdOn) {

        this.createdOn = createdOn;
    }

    public LocalDateTime getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(
            LocalDateTime updatedOn) {

        this.updatedOn = updatedOn;
    }
}
