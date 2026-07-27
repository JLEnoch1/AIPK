package com.netease.nimlib.session.a;

import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.GetMessageDirectionEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.session.j;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f16664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SessionTypeEnum f16666c;
    private long d;
    private String e;
    private long f;
    private long g;
    private String h;
    private long i;

    public e(String str, SessionTypeEnum sessionTypeEnum) {
        this(null, str, sessionTypeEnum, 0L, null, 0L, 0L, null, 0L);
    }

    @Nullable
    public static e a(a aVar) {
        if (aVar == null || !aVar.m()) {
            return null;
        }
        e eVar = new e(aVar.a(), aVar.b());
        eVar.a(aVar.c(), 0L, (String) null);
        long jD = aVar.d();
        if (aVar.h() == GetMessageDirectionEnum.BACKWARD || w.a((CharSequence) aVar.f())) {
            eVar.b(jD <= 0 ? 0L : jD - 1, 0L, null);
        } else {
            eVar.b(jD, 0L, null);
        }
        return eVar;
    }

    public void b(long j, long j2, @Nullable String str) {
        this.i = j;
        this.g = j2;
        this.h = str;
    }

    public boolean c() {
        return this.g > 0 && w.b((CharSequence) this.h);
    }

    public String d() {
        return j.a(g(), f());
    }

    public Long e() {
        return this.f16664a;
    }

    public String f() {
        return this.f16665b;
    }

    public SessionTypeEnum g() {
        return this.f16666c;
    }

    public long h() {
        return this.d;
    }

    public String i() {
        return this.e;
    }

    public long j() {
        return this.f;
    }

    public long k() {
        return this.g;
    }

    public String l() {
        return this.h;
    }

    public long m() {
        return this.i;
    }

    public String toString() {
        return "SessionReliableInfo{sessionId='" + this.f16665b + "', sessionType=" + this.f16666c + ", startMessageIdServer=" + this.d + ", startMessageIdClient='" + this.e + "', startTime=" + this.f + ", stopMessageIdServer=" + this.g + ", stopMessageIdClient='" + this.h + "', stopTime=" + this.i + '}';
    }

    public e(Long l, String str, SessionTypeEnum sessionTypeEnum) {
        this(l, str, sessionTypeEnum, 0L, null, 0L, 0L, null, 0L);
    }

    private e(Long l, String str, SessionTypeEnum sessionTypeEnum, long j, String str2, long j2, long j3, String str3, long j4) {
        this.f16664a = l;
        this.f16665b = str;
        this.f16666c = sessionTypeEnum;
        this.d = j;
        this.e = str2;
        this.f = j2;
        this.g = j3;
        this.h = str3;
        this.i = j4;
    }

    public boolean b() {
        return this.i > 0;
    }

    public boolean b(e eVar) {
        boolean z = false;
        if (eVar == null) {
            return false;
        }
        long j = eVar.j();
        String strI = eVar.i();
        long jH = eVar.h();
        long jM = eVar.m();
        String strL = eVar.l();
        long jK = eVar.k();
        if (j > 0 && jM >= j) {
            long j2 = j();
            String strI2 = i();
            long jH2 = h();
            long jM2 = m();
            String strL2 = l();
            long jK2 = k();
            if (jM2 >= j && j2 <= jM) {
                z = true;
                if (j2 == jM && jH2 == jK && Objects.equals(strI2, strL)) {
                    a(j, jH, strI);
                    return true;
                }
                if (jM2 == j && jK2 == jH && Objects.equals(strL2, strI)) {
                    b(jM, jK, strL);
                    return true;
                }
                if (j2 > j) {
                    a(j, jH, strI);
                } else if (j2 == j && jH2 <= 0 && w.a((CharSequence) strI2)) {
                    a(j, jH, strI);
                }
                if (jM2 < jM) {
                    b(jM, jK, strL);
                } else if (jM2 == jM && jK2 <= 0 && w.a((CharSequence) strL2)) {
                    b(jM, jK, strL);
                }
            }
        }
        return z;
    }

    @Nullable
    public static e a(List<? extends IMMessage> list, boolean z) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return null;
        }
        IMMessage iMMessage = list.get(0);
        IMMessage iMMessage2 = list.get(list.size() - 1);
        e eVar = new e(iMMessage.getSessionId(), iMMessage.getSessionType());
        if (z) {
            eVar.a(iMMessage.getTime(), iMMessage.getServerId(), iMMessage.getUuid());
            eVar.b(iMMessage2.getTime(), iMMessage2.getServerId(), iMMessage2.getUuid());
        } else {
            eVar.a(iMMessage2.getTime(), iMMessage2.getServerId(), iMMessage2.getUuid());
            eVar.b(iMMessage.getTime(), iMMessage.getServerId(), iMMessage.getUuid());
        }
        return eVar;
    }

    @Nullable
    public static e a(String str, SessionTypeEnum sessionTypeEnum, long j, long j2, String str2) {
        if (w.a((CharSequence) str) || sessionTypeEnum == null || j < 0 || w.a((CharSequence) str2)) {
            return null;
        }
        e eVar = new e(str, sessionTypeEnum);
        eVar.a(j, j2, str2);
        eVar.b(j, j2, str2);
        return eVar;
    }

    @Nullable
    public static e a(String str, SessionTypeEnum sessionTypeEnum, long j) {
        if (w.a((CharSequence) str) || sessionTypeEnum == null || j < 0) {
            return null;
        }
        e eVar = new e(str, sessionTypeEnum);
        eVar.a(j, 0L, (String) null);
        eVar.b(j, 0L, null);
        return eVar;
    }

    public void a(Long l) {
        this.f16664a = l;
    }

    public void a(long j, long j2, @Nullable String str) {
        this.f = j;
        this.d = j2;
        this.e = str;
    }

    public boolean a() {
        return this.f > 0;
    }

    public boolean a(e eVar) {
        boolean z;
        boolean z2 = false;
        if (eVar == null) {
            return false;
        }
        long j = eVar.j();
        long jM = eVar.m();
        if (j > 0) {
            long j2 = this.f;
            if (j2 <= j && jM > 0) {
                long j3 = this.i;
                if (j3 >= jM) {
                    if (j2 != j && j3 != jM) {
                        return true;
                    }
                    if (j2 == j) {
                        z = (Objects.equals(this.e, eVar.i()) && this.d == eVar.h()) & true;
                    } else {
                        z = true;
                    }
                    if (this.i != jM) {
                        return z;
                    }
                    if (Objects.equals(this.h, eVar.l()) && this.g == eVar.k()) {
                        z2 = true;
                    }
                    return z & z2;
                }
            }
        }
        return false;
    }
}
