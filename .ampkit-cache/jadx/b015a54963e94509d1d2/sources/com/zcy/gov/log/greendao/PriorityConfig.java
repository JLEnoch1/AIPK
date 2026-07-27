package com.zcy.gov.log.greendao;

/* JADX INFO: loaded from: classes5.dex */
public class PriorityConfig {
    private Long id;
    private String name;
    private Integer priority;
    private String type;

    public PriorityConfig() {
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public String getType() {
        return this.type;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setType(String str) {
        this.type = str;
    }

    public PriorityConfig(Long l) {
        this.id = l;
    }

    public PriorityConfig(Long l, String str, String str2, Integer num) {
        this.id = l;
        this.type = str;
        this.name = str2;
        this.priority = num;
    }
}
