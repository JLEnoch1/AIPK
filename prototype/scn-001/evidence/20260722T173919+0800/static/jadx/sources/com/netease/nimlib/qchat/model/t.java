package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;
import com.netease.nimlib.sdk.qchat.model.QChatPushConfig;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class t implements QChatPushConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16598c;
    private int d;
    private int e;
    private int f;
    private QChatPushMsgType g;
    private boolean h;

    private int[] a(String str) {
        try {
            String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            if (i < 0 || i > 24 || i2 < 0 || i2 >= 60) {
                i2 = 0;
                i = 0;
            }
            return new int[]{i, i2};
        } catch (Exception unused) {
            return null;
        }
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }

    public boolean e() {
        return this.h;
    }

    public boolean f() {
        return !this.f16597b && this.f16598c == 0 && this.d == 0 && this.e == 0 && this.f == 0 && this.g == null;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public QChatPushMsgType getPushMsgType() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public String getStartTimeString() {
        return String.format("%s:%s", String.format("%02d", Integer.valueOf(this.f16598c)), String.format("%02d", Integer.valueOf(this.d)));
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public String getStopTimeString() {
        return String.format("%s:%s", String.format("%02d", Integer.valueOf(this.e)), String.format("%02d", Integer.valueOf(this.f)));
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public boolean isNoDisturbOpen() {
        return this.f16597b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public boolean isPushShowNoDetail() {
        return this.f16596a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public void setNoDisturbOpen(boolean z) {
        this.f16597b = z;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public void setPushMsgType(QChatPushMsgType qChatPushMsgType) {
        this.g = qChatPushMsgType;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public void setPushShowNoDetail(boolean z) {
        this.f16596a = z;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public void setStartTime(String str) {
        int[] iArrA = a(str);
        if (iArrA == null || iArrA.length != 2) {
            return;
        }
        this.f16598c = iArrA[0];
        this.d = iArrA[1];
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatPushConfig
    public void setStopTime(String str) {
        int[] iArrA = a(str);
        if (iArrA == null || iArrA.length != 2) {
            return;
        }
        this.e = iArrA[0];
        this.f = iArrA[1];
    }

    public String toString() {
        return "QChatPushConfigImpl{isPushShowNoDetail=" + this.f16596a + ", isNoDisturbOpen=" + this.f16597b + ", startHour=" + this.f16598c + ", startMin=" + this.d + ", stopHour=" + this.e + ", stopMin=" + this.f + ", pushMsgType=" + this.g + ", pushDndValid=" + this.h + '}';
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(int i) {
        this.f = i;
    }

    public int a() {
        return this.f16598c;
    }

    public void a(int i) {
        this.f16598c = i;
    }

    public void a(boolean z) {
        this.h = z;
    }
}
