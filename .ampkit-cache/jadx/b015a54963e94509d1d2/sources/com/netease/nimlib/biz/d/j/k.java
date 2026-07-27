package com.netease.nimlib.biz.d.j;

import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.team.model.IMMessageFilter;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SessionTypeEnum f14502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14503c;
    private long d;
    private long e;
    private long f;
    private int g;
    private boolean h;
    private boolean i;
    private MsgTypeEnum[] j;
    private boolean k;
    private IMMessageFilter l;
    private boolean m;

    public k(String str, SessionTypeEnum sessionTypeEnum, long j, long j2, long j3, int i, boolean z, boolean z2, MsgTypeEnum[] msgTypeEnumArr, boolean z3, IMMessageFilter iMMessageFilter, boolean z4) {
        this.f14503c = str;
        this.f14502b = sessionTypeEnum;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = i;
        this.h = z;
        this.i = z2;
        this.j = msgTypeEnumArr;
        this.k = z3;
        this.l = iMMessageFilter;
        this.m = z4;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        SessionTypeEnum sessionTypeEnum = this.f14502b;
        if (sessionTypeEnum == SessionTypeEnum.Team || sessionTypeEnum == SessionTypeEnum.SUPER_TEAM) {
            bVar.b(this.f14503c);
        } else {
            bVar.a(this.f14503c);
        }
        bVar.a(this.d);
        bVar.a(this.e);
        bVar.a(this.f);
        bVar.a(this.g);
        bVar.a(this.h);
        MsgTypeEnum[] msgTypeEnumArr = this.j;
        if (msgTypeEnumArr != null && msgTypeEnumArr.length > 0) {
            bVar.b(msgTypeEnumArr.length);
            int length = this.j.length;
            for (int i = 0; i < length; i++) {
                bVar.a(r1[i].getValue());
            }
        }
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        SessionTypeEnum sessionTypeEnum = this.f14502b;
        return sessionTypeEnum == SessionTypeEnum.Team ? com.netease.nimlib.v2.l.a.b(m()) : sessionTypeEnum == SessionTypeEnum.SUPER_TEAM ? com.netease.nimlib.v2.l.a.c(m()) : com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        SessionTypeEnum sessionTypeEnum = this.f14502b;
        if (sessionTypeEnum == SessionTypeEnum.Team) {
            return (byte) 23;
        }
        if (sessionTypeEnum == SessionTypeEnum.SUPER_TEAM) {
            return ei.l;
        }
        return (byte) 6;
    }

    public boolean d() {
        return this.h;
    }

    public boolean e() {
        return this.i;
    }

    public MsgTypeEnum[] f() {
        return this.j;
    }

    public boolean g() {
        return this.k;
    }

    public IMMessageFilter h() {
        return this.l;
    }

    public boolean n() {
        return this.m;
    }
}
