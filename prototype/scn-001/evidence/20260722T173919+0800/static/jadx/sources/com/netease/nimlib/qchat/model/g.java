package com.netease.nimlib.qchat.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelMode;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelSyncMode;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelType;
import com.netease.nimlib.sdk.qchat.enums.QChatVisitorMode;
import com.netease.nimlib.sdk.qchat.model.QChatChannel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g implements QChatChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16564c;
    private String d;
    private String e;
    private boolean g;
    private long h;
    private long i;
    private String j;
    private QChatChannelMode k;
    private Long l;
    private QChatChannelSyncMode m;
    private Long n;
    private int f = QChatChannelType.MessageChannel.getValue();
    private QChatVisitorMode o = QChatVisitorMode.FOLLOW;

    public static g a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        g gVar = new g();
        gVar.f16562a = cVar.e(1);
        gVar.f16563b = cVar.e(2);
        gVar.f16564c = cVar.c(4);
        gVar.d = cVar.c(5);
        gVar.e = cVar.c(6);
        gVar.f = cVar.d(7);
        if (cVar.g(8)) {
            gVar.g = cVar.d(8) != 0;
        } else {
            gVar.g = true;
        }
        gVar.h = cVar.e(9);
        gVar.i = cVar.e(10);
        gVar.j = cVar.c(11);
        gVar.k = QChatChannelMode.typeOfValue(cVar.d(12));
        if (cVar.g(13)) {
            gVar.l = Long.valueOf(cVar.e(13));
        }
        if (cVar.g(14)) {
            gVar.m = QChatChannelSyncMode.typeOfValue(cVar.d(14));
        }
        if (cVar.g(15)) {
            gVar.n = Long.valueOf(cVar.e(15));
        }
        if (cVar.g(16)) {
            gVar.o = QChatVisitorMode.typeOfValue(cVar.d(16));
        }
        return gVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public Long getCategoryId() {
        return this.l;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public long getChannelId() {
        return this.f16562a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public long getCreateTime() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public String getCustom() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public String getName() {
        return this.f16564c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public String getOwner() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public Long getReorderWeight() {
        return this.n;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public long getServerId() {
        return this.f16563b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public QChatChannelSyncMode getSyncMode() {
        return this.m;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public String getTopic() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public QChatChannelType getType() {
        return QChatChannelType.typeOfValue(this.f);
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public long getUpdateTime() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public QChatChannelMode getViewMode() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public QChatVisitorMode getVisitorMode() {
        return this.o;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public boolean isValid() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public void setCustom(String str) {
        this.e = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public void setName(String str) {
        this.f16564c = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public void setTopic(String str) {
        this.d = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public void setType(QChatChannelType qChatChannelType) {
        if (qChatChannelType == null) {
            return;
        }
        this.f = qChatChannelType.getValue();
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public void setValid(boolean z) {
        this.g = z;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatChannel
    public void setViewMode(QChatChannelMode qChatChannelMode) {
        this.k = qChatChannelMode;
    }

    public String toString() {
        return "QChatChannelImpl{channelId=" + this.f16562a + ", serverId=" + this.f16563b + ", name='" + this.f16564c + "', topic='" + this.d + "', custom='" + this.e + "', type=" + this.f + ", validFlag=" + this.g + ", createTime=" + this.h + ", updateTime=" + this.i + ", owner='" + this.j + "', viewMode=" + this.k + ", categoryId=" + this.l + ", syncMode=" + this.m + ", reorderWeight=" + this.n + ", visitorMode=" + this.o + '}';
    }

    public static QChatChannel a(@NonNull JSONObject jSONObject) {
        g gVar = new g();
        boolean z = true;
        try {
            String strOptString = jSONObject.optString(String.valueOf(1));
            if (!TextUtils.isEmpty(strOptString)) {
                gVar.f16562a = Long.parseLong(strOptString);
            }
        } catch (Exception unused) {
        }
        try {
            String strOptString2 = jSONObject.optString(String.valueOf(2));
            if (!TextUtils.isEmpty(strOptString2)) {
                gVar.f16563b = Long.parseLong(strOptString2);
            }
        } catch (Exception unused2) {
        }
        try {
            gVar.f16564c = jSONObject.optString(String.valueOf(4));
        } catch (Exception unused3) {
        }
        try {
            gVar.d = jSONObject.optString(String.valueOf(5));
        } catch (Exception unused4) {
        }
        try {
            gVar.e = jSONObject.optString(String.valueOf(6));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            String strOptString3 = jSONObject.optString(String.valueOf(7));
            if (!TextUtils.isEmpty(strOptString3)) {
                gVar.f = Integer.parseInt(strOptString3);
            }
        } catch (Exception unused5) {
        }
        try {
            String strOptString4 = jSONObject.optString(String.valueOf(8));
            if (!TextUtils.isEmpty(strOptString4)) {
                if (Integer.parseInt(strOptString4) == 0) {
                    z = false;
                }
                gVar.g = z;
            } else {
                gVar.g = true;
            }
        } catch (Exception unused6) {
        }
        try {
            String strOptString5 = jSONObject.optString(String.valueOf(9));
            if (!TextUtils.isEmpty(strOptString5)) {
                gVar.h = Long.parseLong(strOptString5);
            }
        } catch (Exception unused7) {
        }
        try {
            String strOptString6 = jSONObject.optString(String.valueOf(10));
            if (!TextUtils.isEmpty(strOptString6)) {
                gVar.i = Long.parseLong(strOptString6);
            }
        } catch (Exception unused8) {
        }
        try {
            gVar.j = jSONObject.optString(String.valueOf(11));
        } catch (Exception unused9) {
        }
        try {
            String strOptString7 = jSONObject.optString(String.valueOf(12));
            if (!TextUtils.isEmpty(strOptString7)) {
                gVar.k = QChatChannelMode.typeOfValue(Integer.parseInt(strOptString7));
            }
        } catch (Exception unused10) {
        }
        try {
            String strOptString8 = jSONObject.optString(String.valueOf(13));
            if (!TextUtils.isEmpty(strOptString8)) {
                gVar.l = Long.valueOf(Long.parseLong(strOptString8));
            }
        } catch (Exception unused11) {
        }
        try {
            String strOptString9 = jSONObject.optString(String.valueOf(14));
            if (!TextUtils.isEmpty(strOptString9)) {
                gVar.m = QChatChannelSyncMode.typeOfValue(Integer.parseInt(strOptString9));
            }
        } catch (Exception unused12) {
        }
        try {
            gVar.n = Long.valueOf(Long.parseLong(jSONObject.getString(String.valueOf(15))));
        } catch (Exception unused13) {
        }
        try {
            String strOptString10 = jSONObject.optString(String.valueOf(16));
            if (!TextUtils.isEmpty(strOptString10)) {
                gVar.o = QChatVisitorMode.typeOfValue(Integer.parseInt(strOptString10));
            }
        } catch (Exception unused14) {
        }
        return gVar;
    }
}
