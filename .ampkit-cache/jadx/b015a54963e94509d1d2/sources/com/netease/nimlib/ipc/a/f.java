package com.netease.nimlib.ipc.a;

import android.text.TextUtils;
import com.netease.nimlib.biz.l;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15222a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15223b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15224c = 0;
    private long d = 0;
    private long e = 0;
    private long f = 0;
    private long g = 0;
    private long h = 0;
    private long i = 0;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private long m = 0;
    private long n = 0;
    private long o = 0;
    private long p = 0;
    private long q = 0;
    private long r = 0;
    private long s = 0;
    private long t = 0;
    private long u = 0;
    private long v = 0;
    private long w = 0;
    private long x = 0;
    private long y = 0;

    public long A() {
        return this.x;
    }

    public long B() {
        return this.y;
    }

    public void a() {
        this.f15222a = l.t();
        this.f15223b = 0L;
        this.f15224c = l.v();
        this.d = l.o();
        this.e = 0L;
        long jX = l.x();
        this.f = jX;
        this.g = l.z();
        this.h = l.y();
        this.i = l.u();
        this.j = l.A();
        this.k = l.B();
        this.l = l.s();
        this.m = l.p();
        if (com.netease.nimlib.c.f().sessionReadAck) {
            this.n = l.l();
        }
        this.o = l.i();
        this.p = l.j();
        this.q = 0L;
        this.r = l.w();
        this.s = l.C();
        this.t = jX;
        this.u = l.q();
        if (com.netease.nimlib.c.f().sessionReadAck) {
            this.v = l.m();
        }
        this.w = l.F();
        if (com.netease.nimlib.c.f().notifyStickTopSession) {
            this.x = l.K();
        }
        this.y = l.L();
    }

    public void b() {
        l.k(0L);
        l.m(0L);
        l.g(0L);
        l.o(0L);
        l.q(0L);
        l.p(0L);
        l.l(0L);
        l.r(0L);
        l.s(0L);
        l.j(0L);
        l.h(0L);
        l.e(0L);
        l.c(0L);
        l.d(0L);
        l.n(0L);
        l.t(0L);
        l.i(0L);
        l.f(0L);
        l.v(0L);
        l.x(0L);
        l.y(0L);
    }

    public String c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("myUserInfoTimeTag", this.f15222a);
            jSONObject.put("unreadMsgTimeTag", this.f15223b);
            jSONObject.put("teamInfoTimeTag", this.f15224c);
            jSONObject.put("noDisturbConfigTimeTag", this.d);
            jSONObject.put("avchatRecordsTimeTag", this.e);
            jSONObject.put("roamingMsgTimeTag", this.f);
            jSONObject.put("blackAndMuteListTimeTag", this.g);
            jSONObject.put("friendListTimeTag", this.h);
            jSONObject.put("friendInfoTimeTag", this.i);
            jSONObject.put("p2pSessionMsgReadTimeTag", this.j);
            jSONObject.put("myTeamMemberListTimeTag", this.k);
            jSONObject.put("dontPushConfigTimeTag", this.l);
            jSONObject.put("revokeMsgTimeTag", this.m);
            jSONObject.put("sessionAckListTimeTag", this.n);
            jSONObject.put("robotListTimeTag", this.o);
            jSONObject.put("lastBroadcastMsgId", this.p);
            jSONObject.put("signallingMsgTimeTag", this.q);
            jSONObject.put("superTeamInfoTimeTag", this.r);
            jSONObject.put("mySuperTeamMemberListTimeTag", this.s);
            jSONObject.put("superTeamRoamingMsgTimeTag", this.t);
            jSONObject.put("superTeamRevokeMsgTimeTag", this.u);
            jSONObject.put("superTeamSessionAckListTimeTag", this.v);
            jSONObject.put("deleteMsgSelfTimeTag", this.w);
            jSONObject.put("stickTopSessionTimeTag", this.x);
            jSONObject.put("sessionHistoryMsgDeleteTimeTag", this.y);
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public long d() {
        return this.f15222a;
    }

    public long e() {
        return this.f15223b;
    }

    public long f() {
        return this.f15224c;
    }

    public long g() {
        return this.d;
    }

    public long h() {
        return this.e;
    }

    public long i() {
        return this.f;
    }

    public long j() {
        return this.g;
    }

    public long k() {
        return this.h;
    }

    public long l() {
        return this.i;
    }

    public long m() {
        return this.j;
    }

    public long n() {
        return this.k;
    }

    public long o() {
        return this.l;
    }

    public long p() {
        return this.m;
    }

    public long q() {
        return this.n;
    }

    public long r() {
        return this.o;
    }

    public long s() {
        return this.p;
    }

    public long t() {
        return this.q;
    }

    public String toString() {
        return "SyncTimeTagData{myUserInfoTimeTag=" + this.f15222a + ", unreadMsgTimeTag=" + this.f15223b + ", teamInfoTimeTag=" + this.f15224c + ", noDisturbConfigTimeTag=" + this.d + ", avchatRecordsTimeTag=" + this.e + ", roamingMsgTimeTag=" + this.f + ", blackAndMuteListTimeTag=" + this.g + ", friendListTimeTag=" + this.h + ", friendInfoTimeTag=" + this.i + ", p2pSessionMsgReadTimeTag=" + this.j + ", myTeamMemberListTimeTag=" + this.k + ", dontPushConfigTimeTag=" + this.l + ", revokeMsgTimeTag=" + this.m + ", sessionAckListTimeTag=" + this.n + ", robotListTimeTag=" + this.o + ", lastBroadcastMsgId=" + this.p + ", signallingMsgTimeTag=" + this.q + ", superTeamInfoTimeTag=" + this.r + ", mySuperTeamMemberListTimeTag=" + this.s + ", superTeamRoamingMsgTimeTag=" + this.t + ", superTeamRevokeMsgTimeTag=" + this.u + ", superTeamSessionAckListTimeTag=" + this.v + ", deleteMsgSelfTimeTag=" + this.w + ", stickTopSessionTimeTag=" + this.x + ", sessionHistoryMsgDeleteTimeTag=" + this.y + '}';
    }

    public long u() {
        return this.r;
    }

    public long v() {
        return this.s;
    }

    public long w() {
        return this.t;
    }

    public long x() {
        return this.u;
    }

    public long y() {
        return this.v;
    }

    public long z() {
        return this.w;
    }

    public static f a(String str) {
        f fVar = new f();
        if (TextUtils.isEmpty(str)) {
            return fVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            fVar.f15222a = jSONObject.optLong("myUserInfoTimeTag", 0L);
            fVar.f15223b = jSONObject.optLong("unreadMsgTimeTag", 0L);
            fVar.f15224c = jSONObject.optLong("teamInfoTimeTag", 0L);
            fVar.d = jSONObject.optLong("noDisturbConfigTimeTag", 0L);
            fVar.e = jSONObject.optLong("avchatRecordsTimeTag", 0L);
            fVar.f = jSONObject.optLong("roamingMsgTimeTag", 0L);
            fVar.g = jSONObject.optLong("blackAndMuteListTimeTag", 0L);
            fVar.h = jSONObject.optLong("friendListTimeTag", 0L);
            fVar.i = jSONObject.optLong("friendInfoTimeTag", 0L);
            fVar.j = jSONObject.optLong("p2pSessionMsgReadTimeTag", 0L);
            fVar.k = jSONObject.optLong("myTeamMemberListTimeTag", 0L);
            fVar.l = jSONObject.optLong("dontPushConfigTimeTag", 0L);
            fVar.m = jSONObject.optLong("revokeMsgTimeTag", 0L);
            fVar.n = jSONObject.optLong("sessionAckListTimeTag", 0L);
            fVar.o = jSONObject.optLong("robotListTimeTag", 0L);
            fVar.p = jSONObject.optLong("lastBroadcastMsgId", 0L);
            fVar.q = jSONObject.optLong("signallingMsgTimeTag", 0L);
            fVar.r = jSONObject.optLong("superTeamInfoTimeTag", 0L);
            fVar.s = jSONObject.optLong("mySuperTeamMemberListTimeTag", 0L);
            fVar.t = jSONObject.optLong("superTeamRoamingMsgTimeTag", 0L);
            fVar.u = jSONObject.optLong("superTeamRevokeMsgTimeTag", 0L);
            fVar.v = jSONObject.optLong("superTeamSessionAckListTimeTag", 0L);
            fVar.w = jSONObject.optLong("deleteMsgSelfTimeTag", 0L);
            fVar.x = jSONObject.optLong("stickTopSessionTimeTag", 0L);
            fVar.y = jSONObject.optLong("sessionHistoryMsgDeleteTimeTag", 0L);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fVar;
    }
}
