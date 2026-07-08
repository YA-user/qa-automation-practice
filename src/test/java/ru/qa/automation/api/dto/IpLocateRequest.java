package ru.qa.automation.api.dto;

public class IpLocateRequest {

    private final String ip;

    public IpLocateRequest(String ip) {
        this.ip = ip;
    }

    public String getIp() {
        return ip;
    }
}
