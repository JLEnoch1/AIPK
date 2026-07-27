package com.netease.nimlib.v2.i.a;

import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MsgDirectionEnum f17265b;
    private boolean d;
    private String e;
    private boolean f;
    private MsgStatusEnum g;
    private AttachStatusEnum h;
    private long j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17266c = 1;
    private boolean i = false;

    public void a(String str) {
        this.f17264a = str;
    }

    public void b(String str) {
        this.e = str;
    }

    public boolean c() {
        return this.f;
    }

    public AttachStatusEnum d() {
        AttachStatusEnum attachStatusEnum = this.h;
        return attachStatusEnum == null ? AttachStatusEnum.def : attachStatusEnum;
    }

    public boolean e() {
        return this.i;
    }

    public MsgDirectionEnum getDirect() {
        return this.f17265b;
    }

    public long getQuickCommentUpdateTime() {
        return this.j;
    }

    public String getSessionId() {
        return this.f17264a;
    }

    public MsgStatusEnum getStatus() {
        return this.g;
    }

    public boolean isInBlackList() {
        return this.d;
    }

    public void setInBlackList(boolean z) {
        this.d = z;
    }

    public void setStatus(MsgStatusEnum msgStatusEnum) {
        this.g = msgStatusEnum;
    }

    public void setYidunAntiSpamRes(String str) {
    }

    public void a(MsgDirectionEnum msgDirectionEnum) {
        this.f17265b = msgDirectionEnum;
    }

    public String b() {
        return this.e;
    }

    public int a() {
        return this.f17266c;
    }

    public void b(boolean z) {
        this.i = z;
    }

    public void a(int i) {
        this.f17266c = i;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public void a(AttachStatusEnum attachStatusEnum) {
        this.h = attachStatusEnum;
    }

    public void a(long j) {
        this.j = j;
    }
}
