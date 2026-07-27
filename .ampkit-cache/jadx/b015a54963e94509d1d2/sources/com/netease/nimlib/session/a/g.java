package com.netease.nimlib.session.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.x;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SessionTypeEnum f16671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f16672c;
    private long d;

    @Nullable
    private String e;
    private long f;
    private long g;

    @Nullable
    private String h;
    private long i;
    private long j;

    @Nullable
    private String k;
    private long l;
    private boolean m;
    private boolean n;
    private boolean o;

    private g(String str, SessionTypeEnum sessionTypeEnum, x xVar) {
        this.f16670a = str;
        this.f16671b = sessionTypeEnum;
        this.f16672c = xVar;
    }

    public static g a(com.netease.nimlib.push.packet.b.c cVar) {
        g gVar = new g(cVar.c(2), cVar.d(1) == 2 ? SessionTypeEnum.Team : SessionTypeEnum.P2P, x.a(cVar.d(3)));
        gVar.a(cVar.e(4));
        gVar.a(cVar.c(5));
        gVar.b(cVar.e(6));
        gVar.c(cVar.e(7));
        gVar.b(cVar.c(8));
        gVar.d(cVar.e(9));
        gVar.e(cVar.e(10));
        gVar.c(cVar.c(11));
        gVar.f(cVar.e(12));
        gVar.a(cVar.d(13) > 0);
        gVar.b(cVar.d(14) > 0);
        gVar.c(cVar.d(15) > 0);
        return gVar;
    }

    public String b() {
        return this.f16670a;
    }

    public SessionTypeEnum c() {
        return this.f16671b;
    }

    public long d() {
        return this.d;
    }

    @Nullable
    public String e() {
        return this.e;
    }

    public long f() {
        return this.f;
    }

    public long g() {
        return this.g;
    }

    @Nullable
    public String h() {
        return this.h;
    }

    public long i() {
        return this.i;
    }

    public long j() {
        return this.j;
    }

    @Nullable
    public String k() {
        return this.k;
    }

    public long l() {
        return this.l;
    }

    public boolean m() {
        return this.i > 0 && w.b((CharSequence) this.h) && this.g > 0;
    }

    public boolean n() {
        return this.f > 0 && w.b((CharSequence) this.e) && this.d > 0;
    }

    public boolean o() {
        return this.l > 0 && w.b((CharSequence) this.k) && this.j > 0;
    }

    public boolean p() {
        return this.m;
    }

    public boolean q() {
        return this.n;
    }

    @NonNull
    public String toString() {
        return "SyncSessionReliableInfo{sessionId='" + this.f16670a + "', sessionType=" + this.f16671b + ", syncStatus=" + this.f16672c + ", syncStartMessageTime=" + this.i + ", syncStartMessageIdServer=" + this.g + ", syncStartMessageIdClient='" + this.h + "', syncStopMessageTime=" + this.f + ", syncStopMessageIdServer=" + this.d + ", syncStopMessageIdClient='" + this.e + "', nextMessageTime=" + this.l + ", nextMessageIdServer=" + this.j + ", nextMessageIdClient='" + this.k + "', syncRoamMsg=" + this.m + ", syncOfflineMsg=" + this.n + ", syncNetCallOfflineMsg=" + this.o + '}';
    }

    public void b(long j) {
        this.f = j;
    }

    public void c(long j) {
        this.g = j;
    }

    public void d(long j) {
        this.i = j;
    }

    public void e(long j) {
        this.j = j;
    }

    public void f(long j) {
        this.l = j;
    }

    public void b(@Nullable String str) {
        this.h = str;
    }

    public void c(@Nullable String str) {
        this.k = str;
    }

    private void b(boolean z) {
        this.n = z;
    }

    private void c(boolean z) {
        this.o = z;
    }

    @NonNull
    public e a() {
        boolean z;
        e eVarQueryLastSessionReliableInfo;
        String strB = b();
        SessionTypeEnum sessionTypeEnumC = c();
        e eVar = new e(strB, sessionTypeEnumC);
        if (w.a((CharSequence) strB) || sessionTypeEnumC == null || !o() || (eVarQueryLastSessionReliableInfo = MsgDBHelper.queryLastSessionReliableInfo(strB, sessionTypeEnumC)) == null || !eVarQueryLastSessionReliableInfo.a(e.a(strB, sessionTypeEnumC, l(), j(), k()))) {
            z = false;
        } else {
            eVar.a(l(), j(), k());
            z = true;
        }
        if (!z) {
            if (!m()) {
                return eVar;
            }
            eVar.a(i(), g(), h());
        }
        if (n()) {
            eVar.b(f(), d(), e());
        } else if (z) {
            eVar.b(l(), j(), k());
        }
        return eVar;
    }

    public void a(long j) {
        this.d = j;
    }

    public void a(@Nullable String str) {
        this.e = str;
    }

    private void a(boolean z) {
        this.m = z;
    }
}
