package com.zcy.gov.log.greendao;

/* JADX INFO: loaded from: classes5.dex */
public class EventInfo {
    private String bdata;
    private Long createTime;
    private String evt;
    private Long id;
    private Long launchId;
    private String logType;
    private String lver;
    private Double mx;
    private Double my;
    private String os;
    private String phoneModel;
    private Integer priority;
    private String scr;
    private String tech;
    private String uid;
    private String umEventId;
    private String utmCnt_a;
    private String utmCnt_b;
    private String utmCnt_c;
    private String utmCnt_d;
    private Long utmCnt_e;
    private String uuid;

    public EventInfo() {
    }

    public String getBdata() {
        return this.bdata;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public String getEvt() {
        return this.evt;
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

    public Double getMx() {
        return this.mx;
    }

    public Double getMy() {
        return this.my;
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

    public String getScr() {
        return this.scr;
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

    public String getUtmCnt_c() {
        return this.utmCnt_c;
    }

    public String getUtmCnt_d() {
        return this.utmCnt_d;
    }

    public Long getUtmCnt_e() {
        return this.utmCnt_e;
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

    public void setEvt(String str) {
        this.evt = str;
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

    public void setMx(Double d) {
        this.mx = d;
    }

    public void setMy(Double d) {
        this.my = d;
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

    public void setScr(String str) {
        this.scr = str;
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

    public void setUtmCnt_c(String str) {
        this.utmCnt_c = str;
    }

    public void setUtmCnt_d(String str) {
        this.utmCnt_d = str;
    }

    public void setUtmCnt_e(Long l) {
        this.utmCnt_e = l;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public EventInfo(Long l) {
        this.id = l;
    }

    public EventInfo(Long l, String str, String str2, String str3, Double d, Double d2, String str4, String str5, String str6, String str7, String str8, String str9, Long l2, Long l3, String str10, Integer num, String str11, String str12, Long l4, String str13, String str14, String str15) {
        this.id = l;
        this.utmCnt_b = str;
        this.utmCnt_a = str2;
        this.scr = str3;
        this.mx = d;
        this.my = d2;
        this.uuid = str4;
        this.uid = str5;
        this.evt = str6;
        this.logType = str7;
        this.utmCnt_c = str8;
        this.utmCnt_d = str9;
        this.utmCnt_e = l2;
        this.launchId = l3;
        this.umEventId = str10;
        this.priority = num;
        this.bdata = str11;
        this.tech = str12;
        this.createTime = l4;
        this.lver = str13;
        this.os = str14;
        this.phoneModel = str15;
    }
}
