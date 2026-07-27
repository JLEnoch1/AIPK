package com.netease.nimlib.sdk.msg.model;

import com.netease.nimlib.o.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class TeamMsgAckInfo {
    private List<String> ackAccountList;
    private int ackCount;
    private final String messageServerId;
    private final String msgId;
    private String newReaderAccount;
    private final String teamId;
    private List<String> unAckAccountList;
    private int unAckCount;

    public TeamMsgAckInfo(String str, String str2, String str3, int i, int i2) {
        this(str, str2, str3, i, i2, null);
    }

    public List<String> getAckAccountList() {
        return this.ackAccountList;
    }

    public int getAckCount() {
        List<String> list = this.ackAccountList;
        return list != null ? list.size() : this.ackCount;
    }

    public String getMessageServerId() {
        return this.messageServerId;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getNewReaderAccount() {
        return this.newReaderAccount;
    }

    public String getTeamId() {
        return this.teamId;
    }

    public List<String> getUnAckAccountList() {
        return this.unAckAccountList;
    }

    public int getUnAckCount() {
        List<String> list = this.unAckAccountList;
        return list != null ? list.size() : this.unAckCount;
    }

    public TeamMsgAckInfo newInstanceFromPartOfAccount(final Set<String> set) {
        if (f.c((Collection) this.ackAccountList) && f.c((Collection) this.unAckAccountList)) {
            return null;
        }
        if (f.c((Collection) set)) {
            return new TeamMsgAckInfo(this.teamId, this.msgId, this.messageServerId, new ArrayList(0), new ArrayList(0));
        }
        List<String> list = this.ackAccountList;
        set.getClass();
        return new TeamMsgAckInfo(this.teamId, this.msgId, this.messageServerId, (List<String>) f.d(list, new f.b() { // from class: at3
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return Boolean.valueOf(set.contains((String) obj));
            }
        }), (List<String>) f.d(this.unAckAccountList, new f.b() { // from class: at3
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return Boolean.valueOf(set.contains((String) obj));
            }
        }));
    }

    public TeamMsgAckInfo(String str, String str2, String str3, int i, int i2, String str4) {
        this.teamId = str;
        this.msgId = str2;
        this.messageServerId = str3;
        this.ackCount = i;
        this.unAckCount = i2;
        this.newReaderAccount = str4;
    }

    public TeamMsgAckInfo(String str, String str2, String str3, List<String> list, List<String> list2) {
        this.teamId = str;
        this.msgId = str2;
        this.messageServerId = str3;
        this.ackAccountList = list;
        this.unAckAccountList = list2;
    }
}
