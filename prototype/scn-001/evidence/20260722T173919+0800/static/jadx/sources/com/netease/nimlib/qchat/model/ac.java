package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ac implements QChatServerUnreadInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16539c;
    private int d;

    public ac() {
    }

    public void a(int i) {
        this.f16538b = i;
    }

    public void b(int i) {
        this.f16539c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return this.f16537a == acVar.f16537a && this.f16538b == acVar.f16538b && this.f16539c == acVar.f16539c && this.d == acVar.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo
    public int getMaxCount() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo
    public int getMentionedCount() {
        return this.f16539c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo
    public long getServerId() {
        return this.f16537a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo
    public int getUnreadCount() {
        return this.f16538b;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f16537a), Integer.valueOf(this.f16538b), Integer.valueOf(this.f16539c), Integer.valueOf(this.d));
    }

    public ac(long j, int i, int i2, int i3) {
        this.f16537a = j;
        this.f16538b = i;
        this.f16539c = i2;
        this.d = i3;
    }
}
