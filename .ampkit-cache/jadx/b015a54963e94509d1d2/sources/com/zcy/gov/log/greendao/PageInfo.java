package com.zcy.gov.log.greendao;

/* JADX INFO: loaded from: classes5.dex */
public class PageInfo {
    private String bdata;
    private Long createTime;
    private Long id;
    private Long launchId;
    private String logType;
    private String lver;
    private String os;
    private String pageName;
    private String phoneModel;
    private Integer priority;
    private String tech;
    private String uid;
    private String umEventId;
    private String utmCnt_a;
    private String utmCnt_b;
    private Long utmCnt_e;
    private String utmUrl;
    private String uuid;

    public PageInfo() {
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

    public String getPageName() {
        return this.pageName;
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

    public String getUtmCnt_a() {
        return this.utmCnt_a;
    }

    public String getUtmCnt_b() {
        return this.utmCnt_b;
    }

    public Long getUtmCnt_e() {
        return this.utmCnt_e;
    }

    public String getUtmUrl() {
        return this.utmUrl;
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

    public void setPageName(String str) {
        this.pageName = str;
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

    public void setUtmCnt_a(String str) {
        this.utmCnt_a = str;
    }

    public void setUtmCnt_b(String str) {
        this.utmCnt_b = str;
    }

    public void setUtmCnt_e(Long l) {
        this.utmCnt_e = l;
    }

    public void setUtmUrl(String str) {
        this.utmUrl = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public PageInfo(Long l) {
        this.id = l;
    }

    public PageInfo(Long l, String str, String str2, String str3, String str4, String str5, Long l2, Long l3, String str6, String str7, Integer num, String str8, String str9, Long l4, String str10, String str11, String str12, String str13) {
        this.id = l;
        this.utmCnt_b = str;
        this.utmCnt_a = str2;
        this.uuid = str3;
        this.utmUrl = str4;
        this.logType = str5;
        this.launchId = l2;
        this.utmCnt_e = l3;
        this.umEventId = str6;
        this.pageName = str7;
        this.priority = num;
        this.bdata = str8;
        this.tech = str9;
        this.createTime = l4;
        this.lver = str10;
        this.os = str11;
        this.phoneModel = str12;
        this.uid = str13;
    }
}
