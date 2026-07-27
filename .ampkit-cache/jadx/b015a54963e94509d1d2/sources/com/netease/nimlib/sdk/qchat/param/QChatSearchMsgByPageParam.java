package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.qchat.enums.QChatMessageSearchSortEnum;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSearchMsgByPageParam {
    private Long channelId;
    private String cursor;
    private String fromAccount;
    private Long fromTime;
    private Boolean isIncludeSelf;
    private String keyword;
    private Integer limit;

    @NonNull
    private final List<MsgTypeEnum> msgTypes;
    private Boolean order;
    private final long serverId;
    private QChatMessageSearchSortEnum sort;
    private List<Integer> subTypes;
    private Long toTime;

    public QChatSearchMsgByPageParam(long j, @NonNull List<MsgTypeEnum> list) {
        this.serverId = j;
        this.msgTypes = list;
    }

    public Long getChannelId() {
        return this.channelId;
    }

    public String getCursor() {
        return this.cursor;
    }

    public String getFromAccount() {
        return this.fromAccount;
    }

    public Long getFromTime() {
        return this.fromTime;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public Integer getLimit() {
        return this.limit;
    }

    @NonNull
    public List<MsgTypeEnum> getMsgTypes() {
        return this.msgTypes;
    }

    public Boolean getOrder() {
        return this.order;
    }

    public long getServerId() {
        return this.serverId;
    }

    public QChatMessageSearchSortEnum getSort() {
        return this.sort;
    }

    public List<Integer> getSubTypes() {
        return this.subTypes;
    }

    public Long getToTime() {
        return this.toTime;
    }

    public Boolean isIncludeSelf() {
        return this.isIncludeSelf;
    }

    public void setChannelId(Long l) {
        this.channelId = l;
    }

    public void setCursor(String str) {
        this.cursor = str;
    }

    public void setFromAccount(String str) {
        this.fromAccount = str;
    }

    public void setFromTime(Long l) {
        this.fromTime = l;
    }

    public void setIncludeSelf(Boolean bool) {
        this.isIncludeSelf = bool;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setLimit(Integer num) {
        this.limit = num;
    }

    public void setOrder(Boolean bool) {
        this.order = bool;
    }

    public void setSort(QChatMessageSearchSortEnum qChatMessageSearchSortEnum) {
        this.sort = qChatMessageSearchSortEnum;
    }

    public void setSubTypes(List<Integer> list) {
        this.subTypes = list;
    }

    public void setToTime(Long l) {
        this.toTime = l;
    }

    public QChatSearchMsgByPageParam(String str, long j, Long l, String str2, Long l2, Long l3, @NonNull List<MsgTypeEnum> list, List<Integer> list2, Boolean bool, Boolean bool2, Integer num, QChatMessageSearchSortEnum qChatMessageSearchSortEnum, String str3) {
        this.keyword = str;
        this.serverId = j;
        this.channelId = l;
        this.fromAccount = str2;
        this.fromTime = l2;
        this.toTime = l3;
        this.msgTypes = list;
        this.subTypes = list2;
        this.isIncludeSelf = bool;
        this.order = bool2;
        this.limit = num;
        this.sort = qChatMessageSearchSortEnum;
        this.cursor = str3;
    }
}
