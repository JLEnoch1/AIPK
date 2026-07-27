package com.netease.nimlib.qchat.model;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatMemberType;
import com.netease.nimlib.sdk.qchat.model.QChatServerMember;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class y implements QChatServerMember {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f16608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f16609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f16610c;
    protected String d;
    protected String e;
    protected QChatMemberType f = QChatMemberType.Normal;
    protected long g;
    protected String h;
    protected boolean i;
    protected long j;
    protected long k;

    public static QChatServerMember a(@NonNull JSONObject jSONObject) {
        y yVar = new y();
        try {
            yVar.f16608a = Long.parseLong(jSONObject.getString(String.valueOf(1)));
        } catch (Exception unused) {
        }
        try {
            yVar.f16609b = jSONObject.getString(String.valueOf(3));
        } catch (Exception unused2) {
        }
        try {
            yVar.f16610c = jSONObject.getString(String.valueOf(4));
        } catch (Exception unused3) {
        }
        try {
            yVar.d = jSONObject.getString(String.valueOf(5));
        } catch (Exception unused4) {
        }
        try {
            yVar.e = jSONObject.getString(String.valueOf(6));
        } catch (Exception unused5) {
        }
        try {
            yVar.f = QChatMemberType.typeOfValue(Integer.parseInt(jSONObject.getString(String.valueOf(7))));
        } catch (Exception unused6) {
        }
        try {
            yVar.g = Long.parseLong(jSONObject.getString(String.valueOf(8)));
        } catch (Exception unused7) {
        }
        try {
            yVar.h = jSONObject.getString(String.valueOf(9));
        } catch (Exception unused8) {
        }
        try {
            yVar.i = Integer.parseInt(jSONObject.getString(String.valueOf(10))) != 0;
        } catch (Exception unused9) {
            yVar.i = true;
        }
        try {
            yVar.j = Long.parseLong(jSONObject.getString(String.valueOf(11)));
        } catch (Exception unused10) {
        }
        try {
            yVar.k = Long.parseLong(jSONObject.getString(String.valueOf(12)));
        } catch (Exception unused11) {
        }
        return yVar;
    }

    public static y b(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        y yVar = new y();
        yVar.f16608a = cVar.e(1);
        yVar.f16609b = cVar.c(3);
        yVar.f16610c = cVar.c(4);
        yVar.d = cVar.c(5);
        yVar.e = cVar.c(6);
        yVar.f = QChatMemberType.typeOfValue(cVar.d(7));
        yVar.g = cVar.e(8);
        yVar.h = cVar.c(9);
        if (cVar.g(10)) {
            yVar.i = cVar.d(10) != 0;
        } else {
            yVar.i = true;
        }
        yVar.j = cVar.e(11);
        yVar.k = cVar.e(12);
        return yVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public String getAccid() {
        return this.f16609b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public String getAvatar() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public long getCreateTime() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public String getCustom() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public String getInviter() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public long getJoinTime() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public String getNick() {
        return this.f16610c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public long getServerId() {
        return this.f16608a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public QChatMemberType getType() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public long getUpdateTime() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public boolean isValid() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public void setAvatar(String str) {
        this.d = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public void setCustom(String str) {
        this.e = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public void setNick(String str) {
        this.f16610c = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public void setType(QChatMemberType qChatMemberType) {
        this.f = qChatMemberType;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerMember
    public void setValid(boolean z) {
        this.i = z;
    }

    public String toString() {
        return "QChatServerMemberImpl{serverId=" + this.f16608a + ", accid='" + this.f16609b + "', nick='" + this.f16610c + "', avatar='" + this.d + "', custom='" + this.e + "', type=" + this.f + ", joinTime=" + this.g + ", inviter='" + this.h + "', valid=" + this.i + ", createTime=" + this.j + ", updateTime=" + this.k + '}';
    }
}
