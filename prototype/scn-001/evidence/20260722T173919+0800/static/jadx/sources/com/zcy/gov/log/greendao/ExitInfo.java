package com.zcy.gov.log.greendao;

/* JADX INFO: loaded from: classes5.dex */
public class ExitInfo {
    private String bdata;
    private Long createTime;
    private Long id;
    private Long launchId;
    private String logType;
    private String lver;
    private String os;
    private String phoneModel;
    private Integer priority;
    private String tech;
    private String uid;
    private String umEventId;
    private String utmCnt;
    private String utmCnt_a;
    private String uuid;

    public ExitInfo() {
    }

    public String getBdata() {
        return this.bdata;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public Long getId() {
        return this.id;
    }

    public Long getLaunchId() {
        return this.launchId;
    }

    public String getLogType() {
        return this.logType;
    }

    public String getLver() {
        return this.lver;
    }

    public String getOs() {
        return this.os;
    }

    public String getPhoneModel() {
        return this.phoneModel;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public String getTech() {
        return this.tech;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUmEventId() {
        return this.umEventId;
    }

    public String getUtmCnt() {
        return this.utmCnt;
    }

    public String getUtmCnt_a() {
        return this.utmCnt_a;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setBdata(String str) {
        this.bdata = str;
    }

    public void setCreateTime(Long l) {
        this.createTime = l;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setLaunchId(Long l) {
        this.launchId = l;
    }

    public void setLogType(String str) {
        this.logType = str;
    }

    public void setLver(String str) {
        this.lver = str;
    }

    public void setOs(String str) {
        this.os = str;
    }

    public void setPhoneModel(String str) {
        this.phoneModel = str;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setTech(String str) {
        this.tech = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUmEventId(String str) {
        this.umEventId = str;
    }

    public void setUtmCnt(String str) {
        this.utmCnt = str;
    }

    public void setUtmCnt_a(String str) {
        this.utmCnt_a = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public ExitInfo(Long l) {
        this.id = l;
    }

    public ExitInfo(Long l, String str, String str2, String str3, Long l2, String str4, String str5, Integer num, String str6, String str7, Long l3, String str8, String str9, String str10, String str11) {
        this.id = l;
        this.logType = str;
        this.uuid = str2;
        this.uid = str3;
        this.launchId = l2;
        this.utmCnt = str4;
        this.umEventId = str5;
        this.priority = num;
        this.bdata = str6;
        this.tech = str7;
        this.createTime = l3;
        this.lver = str8;
        this.os = str9;
        this.phoneModel = str10;
        this.utmCnt_a = str11;
    }
}
