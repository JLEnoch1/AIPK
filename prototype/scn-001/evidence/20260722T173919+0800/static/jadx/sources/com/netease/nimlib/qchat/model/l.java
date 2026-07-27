package com.netease.nimlib.qchat.model;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatInviteApplyRecordStatus;
import com.netease.nimlib.sdk.qchat.enums.QChatInviteApplyRecordType;
import com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord;
import com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatInviteApplyRecordData;

/* JADX INFO: loaded from: classes4.dex */
public class l implements QChatInviteApplyRecord {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QChatInviteApplyRecordType f16578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16579c;
    private QChatInviteApplyRecordStatus d;
    private long e;
    private long f;
    private long g;
    private long h;
    private QChatInviteApplyRecordData i;
    private String j;
    private long k;

    public String a() {
        return this.j;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public String getAccid() {
        return this.f16577a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public long getCreateTime() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public QChatInviteApplyRecordData getData() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public long getExpireTime() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public long getRecordId() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public long getRequestId() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public long getServerId() {
        return this.f16579c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public QChatInviteApplyRecordStatus getStatus() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public QChatInviteApplyRecordType getType() {
        return this.f16578b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyRecord
    public long getUpdateTime() {
        return this.g;
    }

    public String toString() {
        return "QChatInviteApplyHistoryRecord{accid='" + this.f16577a + "', type=" + this.f16578b + ", serverId=" + this.f16579c + ", status=" + this.d + ", requestId=" + this.e + ", createTime=" + this.f + ", updateTime=" + this.g + ", expireTime=" + this.h + ", data='" + this.i + "', recordId=" + this.k + '}';
    }

    @NonNull
    public static l a(com.netease.nimlib.push.packet.b.c cVar) {
        l lVar = new l();
        if (cVar.g(1)) {
            lVar.f16577a = cVar.c(1);
        }
        if (cVar.g(2)) {
            lVar.f16578b = QChatInviteApplyRecordType.typeOfValue(cVar.d(2));
        }
        if (cVar.g(3)) {
            lVar.f16579c = cVar.e(3);
        }
        if (cVar.g(4)) {
            lVar.d = QChatInviteApplyRecordStatus.typeOfValue(cVar.d(4));
        }
        if (cVar.g(5)) {
            lVar.e = cVar.e(5);
        }
        if (cVar.g(6)) {
            lVar.f = cVar.e(6);
        }
        if (cVar.g(7)) {
            lVar.g = cVar.e(7);
        }
        if (cVar.g(8)) {
            lVar.h = cVar.e(8);
        }
        if (cVar.g(9)) {
            lVar.j = cVar.c(9);
        }
        if (cVar.g(10)) {
            lVar.k = cVar.e(10);
        }
        lVar.i = k.a(lVar);
        return lVar;
    }
}
