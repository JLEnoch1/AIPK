package xyz.adscope.amps.report.model;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSReportDBModel {
    public String eventCode = "";
    public String eventId = "";
    public long eventTime = 0;
    public String eventJsonStr = "";

    public String getEventCode() {
        return this.eventCode;
    }

    public String getEventId() {
        return this.eventId;
    }

    public String getEventJsonStr() {
        return this.eventJsonStr;
    }

    public long getEventTime() {
        return this.eventTime;
    }

    public void setEventCode(String str) {
        this.eventCode = str;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setEventJsonStr(String str) {
        this.eventJsonStr = str;
    }

    public void setEventTime(long j) {
        this.eventTime = j;
    }

    public String toString() {
        return "{\"eventCode\":\"" + this.eventCode + "\", \"eventId\":\"" + this.eventId + "\", \"eventTime\":" + this.eventTime + ", \"eventJsonStr\":\"" + this.eventJsonStr + "\"}";
    }
}
