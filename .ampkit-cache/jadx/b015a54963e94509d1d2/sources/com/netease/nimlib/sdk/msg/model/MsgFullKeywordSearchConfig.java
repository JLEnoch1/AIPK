package com.netease.nimlib.sdk.msg.model;

import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MsgFullKeywordSearchConfig {
    private boolean asc = false;
    private final long fromTime;
    private final String keyword;
    private int msgLimit;
    private List<Integer> msgSubtypeList;
    private List<MsgTypeEnum> msgTypeList;
    private List<String> p2pList;
    private List<String> senderList;
    private int sessionLimit;
    private List<String> teamList;
    private final long toTime;

    public MsgFullKeywordSearchConfig(String str, long j, long j2) {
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

    @Nullable
    public List<String> getP2pList() {
        return this.p2pList;
    }

    @Nullable
    public List<String> getSenderList() {
        return this.senderList;
    }

    public int getSessionLimit() {
        return this.sessionLimit;
    }

    @Nullable
    public List<String> getTeamList() {
        return this.teamList;
    }

    public long getToTime() {
        return this.toTime;
    }

    public boolean isAsc() {
        return this.asc;
    }

    public void setAsc(boolean z) {
        this.asc = z;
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

    public void setP2pList(@Nullable List<String> list) {
        this.p2pList = list;
    }

    public void setSenderList(@Nullable List<String> list) {
        this.senderList = list;
    }

    public void setSessionLimit(int i) {
        this.sessionLimit = i;
    }

    public void setTeamList(@Nullable List<String> list) {
        this.teamList = list;
    }

    public String toString() {
        return "MsgFullKeywordSearchConfig{keyword='" + this.keyword + "', fromTime=" + this.fromTime + ", toTime=" + this.toTime + ", sessionLimit=" + this.sessionLimit + ", msgLimit=" + this.msgLimit + ", asc=" + this.asc + ", p2pList=" + this.p2pList + ", teamList=" + this.teamList + ", senderList=" + this.senderList + ", msgTypeList=" + this.msgTypeList + ", msgSubtypeList=" + this.msgSubtypeList + '}';
    }
}
