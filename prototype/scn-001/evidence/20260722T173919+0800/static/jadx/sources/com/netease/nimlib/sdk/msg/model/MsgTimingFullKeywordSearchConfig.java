package com.netease.nimlib.sdk.msg.model;

import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MsgTimingFullKeywordSearchConfig {
    private final long fromTime;
    private final String keyword;
    private List<Integer> msgSubtypeList;
    private List<MsgTypeEnum> msgTypeList;
    private List<String> p2pList;
    private List<String> senderList;
    private List<String> teamList;
    private final long toTime;
    private int msgLimit = 20;
    private SearchOrderEnum order = SearchOrderEnum.DESC;

    public MsgTimingFullKeywordSearchConfig(String str, long j, long j2) {
        this.keyword = str;
        this.fromTime = j;
        this.toTime = j2;
    }

    public long getFromTime() {
        return this.fromTime;
    }

    @Nullable
    public String getKeyword() {
        return this.keyword;
    }

    public int getMsgLimit() {
        return this.msgLimit;
    }

    @Nullable
    public List<Integer> getMsgSubtypeList() {
        return this.msgSubtypeList;
    }

    @Nullable
    public List<MsgTypeEnum> getMsgTypeList() {
        return this.msgTypeList;
    }

    public SearchOrderEnum getOrder() {
        return this.order;
    }

    @Nullable
    public List<String> getP2pList() {
        return this.p2pList;
    }

    @Nullable
    public List<String> getSenderList() {
        return this.senderList;
    }

    @Nullable
    public List<String> getTeamList() {
        return this.teamList;
    }

    public long getToTime() {
        return this.toTime;
    }

    public void setMsgLimit(int i) {
        this.msgLimit = i;
    }

    public void setMsgSubtypeList(@Nullable List<Integer> list) {
        this.msgSubtypeList = list;
    }

    public void setMsgTypeList(@Nullable List<MsgTypeEnum> list) {
        this.msgTypeList = list;
    }

    public void setOrder(SearchOrderEnum searchOrderEnum) {
        this.order = searchOrderEnum;
    }

    public void setP2pList(@Nullable List<String> list) {
        this.p2pList = list;
    }

    public void setSenderList(@Nullable List<String> list) {
        this.senderList = list;
    }

    public void setTeamList(@Nullable List<String> list) {
        this.teamList = list;
    }

    public String toString() {
        return "MsgFullKeywordSearchConfig{keyword='" + this.keyword + "', fromTime=" + this.fromTime + ", toTime=" + this.toTime + ", msgLimit=" + this.msgLimit + ", order=" + this.order + ", p2pList=" + this.p2pList + ", teamList=" + this.teamList + ", senderList=" + this.senderList + ", msgTypeList=" + this.msgTypeList + ", msgSubtypeList=" + this.msgSubtypeList + '}';
    }
}
