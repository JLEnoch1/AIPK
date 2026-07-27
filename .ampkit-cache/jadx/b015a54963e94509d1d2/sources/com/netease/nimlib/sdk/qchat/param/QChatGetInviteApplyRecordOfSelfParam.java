package com.netease.nimlib.sdk.qchat.param;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetInviteApplyRecordOfSelfParam {
    private Long excludeRecordId;
    private Long fromTime;
    private Integer limit;
    private Boolean reverse;
    private Long toTime;

    public QChatGetInviteApplyRecordOfSelfParam() {
    }

    public Long getExcludeRecordId() {
        return this.excludeRecordId;
    }

    public Long getFromTime() {
        return this.fromTime;
    }

    public Integer getLimit() {
        return this.limit;
    }

    public Boolean getReverse() {
        return this.reverse;
    }

    public Long getToTime() {
        return this.toTime;
    }

    public boolean isValid() {
        Long l = this.fromTime;
        if (l != null && l.longValue() < 0) {
            return false;
        }
        Long l2 = this.toTime;
        if (l2 != null && l2.longValue() < 0) {
            return false;
        }
        Integer num = this.limit;
        return num == null || num.intValue() >= 0;
    }

    public void setExcludeRecordId(Long l) {
        this.excludeRecordId = l;
    }

    public void setFromTime(Long l) {
        this.fromTime = l;
    }

    public void setLimit(Integer num) {
        this.limit = num;
    }

    public void setReverse(Boolean bool) {
        this.reverse = bool;
    }

    public void setToTime(Long l) {
        this.toTime = l;
    }

    public String toString() {
        return "QChatGetInviteApplyRecordOfSelfParam{fromTime=" + this.fromTime + ", toTime=" + this.toTime + ", reverse=" + this.reverse + ", limit=" + this.limit + ", excludeRecordId=" + this.excludeRecordId + '}';
    }

    public QChatGetInviteApplyRecordOfSelfParam(Long l, Long l2, Boolean bool, Integer num, Long l3) {
        this.fromTime = l;
        this.toTime = l2;
        this.reverse = bool;
        this.limit = num;
        this.excludeRecordId = l3;
    }
}
