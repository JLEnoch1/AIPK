package com.netease.nimlib.sdk.chatroom.model;

import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GetMessagesByTagsParam {
    private Long fromTime;
    private Integer limit;
    private Boolean reverse;
    private final long roomId;
    private final List<String> tags;
    private Long toTime;
    private List<MsgTypeEnum> types;

    public GetMessagesByTagsParam(long j, List<String> list) {
        this.roomId = j;
        this.tags = list;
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

    public long getRoomId() {
        return this.roomId;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public Long getToTime() {
        return this.toTime;
    }

    public List<MsgTypeEnum> getTypes() {
        return this.types;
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

    public void setTypes(List<MsgTypeEnum> list) {
        this.types = list;
    }

    public String toString() {
        return "GetMessagesByTagsParam{roomId=" + this.roomId + ", tags=" + this.tags + ", messageTypes=" + this.types + ", fromTime=" + this.fromTime + ", toTime=" + this.toTime + ", limit=" + this.limit + ", reverse=" + this.reverse + '}';
    }
}
