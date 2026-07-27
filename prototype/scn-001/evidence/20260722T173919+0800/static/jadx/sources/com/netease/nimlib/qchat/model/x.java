package com.netease.nimlib.qchat.model;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatApplyJoinMode;
import com.netease.nimlib.sdk.qchat.enums.QChatInviteMode;
import com.netease.nimlib.sdk.qchat.model.QChatServer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class x implements QChatServer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16607c;
    private String d;
    private String e;
    private int f;
    private boolean i;
    private long j;
    private long k;
    private int l;
    private int m;
    private Integer n;
    private Long p;
    private QChatInviteMode g = QChatInviteMode.AGREE_NEED;
    private QChatApplyJoinMode h = QChatApplyJoinMode.AGREE_NEED_NOT;
    private boolean o = true;

    public static x a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        x xVar = new x();
        xVar.f16605a = cVar.e(1);
        xVar.f16606b = cVar.c(3);
        xVar.f16607c = cVar.c(4);
        xVar.d = cVar.c(5);
        xVar.e = cVar.c(6);
        xVar.f = cVar.d(7);
        xVar.g = QChatInviteMode.typeOfValue(cVar.d(8));
        xVar.h = QChatApplyJoinMode.typeOfValue(cVar.d(9));
        if (cVar.g(10)) {
            xVar.i = cVar.d(10) != 0;
        } else {
            xVar.i = true;
        }
        xVar.j = cVar.e(11);
        xVar.k = cVar.e(12);
        xVar.l = cVar.d(13);
        xVar.m = cVar.d(14);
        if (cVar.g(15)) {
            xVar.n = Integer.valueOf(cVar.d(15));
        }
        if (cVar.g(16)) {
            xVar.o = cVar.d(16) != 0;
        } else {
            xVar.o = true;
        }
        if (cVar.g(17)) {
            xVar.p = Long.valueOf(cVar.e(17));
        }
        return xVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public QChatApplyJoinMode getApplyMode() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public int getChannelCategoryNum() {
        return this.m;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public int getChannelNum() {
        return this.l;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public long getCreateTime() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public String getCustom() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public String getIcon() {
        return this.f16607c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public QChatInviteMode getInviteMode() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public int getMemberNumber() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public String getName() {
        return this.f16606b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public String getOwner() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public Long getReorderWeight() {
        return this.p;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public boolean getSearchEnable() {
        return this.o;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public Integer getSearchType() {
        return this.n;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public long getServerId() {
        return this.f16605a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public long getUpdateTime() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public boolean isValid() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public void setApplyMode(QChatApplyJoinMode qChatApplyJoinMode) {
        this.h = qChatApplyJoinMode;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public void setCustom(String str) {
        this.d = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public void setIcon(String str) {
        this.f16607c = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public void setInviteMode(QChatInviteMode qChatInviteMode) {
        this.g = qChatInviteMode;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public void setName(String str) {
        this.f16606b = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public void setSearchEnable(boolean z) {
        this.o = z;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public void setSearchType(Integer num) {
        this.n = num;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServer
    public void setValid(boolean z) {
        this.i = z;
    }

    public String toString() {
        return "QChatServerImpl{serverId=" + this.f16605a + ", name='" + this.f16606b + "', icon='" + this.f16607c + "', custom='" + this.d + "', owner='" + this.e + "', memberNumber=" + this.f + ", inviteMode=" + this.g + ", applyMode=" + this.h + ", valid=" + this.i + ", createTime=" + this.j + ", updateTime=" + this.k + ", channelNum=" + this.l + ", channelCategoryNum=" + this.m + ", searchType=" + this.n + ", searchEnable=" + this.o + ", reorderWeight=" + this.p + '}';
    }

    public static x a(@NonNull JSONObject jSONObject) {
        x xVar = new x();
        boolean z = true;
        try {
            xVar.f16605a = Long.parseLong(jSONObject.getString(String.valueOf(1)));
        } catch (Exception unused) {
        }
        try {
            xVar.f16606b = jSONObject.getString(String.valueOf(3));
        } catch (Exception unused2) {
        }
        try {
            xVar.f16607c = jSONObject.getString(String.valueOf(4));
        } catch (Exception unused3) {
        }
        try {
            xVar.d = jSONObject.getString(String.valueOf(5));
        } catch (Exception unused4) {
        }
        try {
            xVar.e = jSONObject.getString(String.valueOf(6));
        } catch (Exception unused5) {
        }
        try {
            xVar.f = Integer.parseInt(jSONObject.getString(String.valueOf(7)));
        } catch (Exception unused6) {
        }
        try {
            xVar.g = QChatInviteMode.typeOfValue(Integer.parseInt(jSONObject.getString(String.valueOf(8))));
        } catch (Exception unused7) {
        }
        try {
            xVar.h = QChatApplyJoinMode.typeOfValue(Integer.parseInt(jSONObject.getString(String.valueOf(9))));
        } catch (Exception unused8) {
        }
        try {
            xVar.i = Integer.parseInt(jSONObject.getString(String.valueOf(10))) != 0;
        } catch (Exception unused9) {
            xVar.i = true;
        }
        try {
            xVar.j = Long.parseLong(jSONObject.getString(String.valueOf(11)));
        } catch (Exception unused10) {
        }
        try {
            xVar.k = Long.parseLong(jSONObject.getString(String.valueOf(12)));
        } catch (Exception unused11) {
        }
        try {
            xVar.l = Integer.parseInt(jSONObject.getString(String.valueOf(13)));
        } catch (Exception unused12) {
        }
        try {
            xVar.m = Integer.parseInt(jSONObject.getString(String.valueOf(14)));
        } catch (Exception unused13) {
        }
        try {
            String string = jSONObject.getString(String.valueOf(15));
            if (com.netease.nimlib.o.w.b((CharSequence) string)) {
                xVar.n = Integer.valueOf(Integer.parseInt(string));
            }
        } catch (Exception unused14) {
        }
        try {
            if (Integer.parseInt(jSONObject.getString(String.valueOf(16))) == 0) {
                z = false;
            }
            xVar.o = z;
        } catch (Exception unused15) {
        }
        try {
            xVar.p = Long.valueOf(Long.parseLong(jSONObject.getString(String.valueOf(17))));
        } catch (Exception unused16) {
        }
        return xVar;
    }
}
