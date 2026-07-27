package com.mob.commons.a;

import com.mob.commons.ab;
import com.mob.commons.s;
import com.mob.tools.MobLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class g extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.mob.commons.k f13278c;
    private static final String d = s.a("014MehXf ecdhHdci0diddWfYdhVg[dkej");

    public g() {
        super(s.a("002Yffdi"), 0L, s.a("005<ffdiej1dj"), 30L, 0L);
    }

    private void b(long j) {
        if (com.mob.commons.l.a().b()) {
            return;
        }
        g gVar = new g();
        gVar.a(true).b(false).a(new Long[]{3L, Long.valueOf(j)});
        d.a().a(gVar, l(), 0);
    }

    private void m() {
        try {
            HashMap map = (HashMap) ab.a().c(d, null);
            if (map == null || map.isEmpty()) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                long jLongValue = ((Long) entry.getKey()).longValue();
                long jLongValue2 = ((Long) entry.getValue()).longValue();
                HashMap<String, Object> map2 = new HashMap<>();
                map2.put(s.a("005Qdg%eiYdiBg"), Long.valueOf(jLongValue2));
                map2.put(s.a("008<djdg eiEdidf=f0fi"), Long.valueOf(jLongValue2 - jLongValue));
                a("BKIOMT", map2);
            }
            ab.a().b(d);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }

    private static synchronized boolean n() {
        if (f13278c != null) {
            return false;
        }
        f13278c = new com.mob.commons.k() { // from class: com.mob.commons.a.g.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private volatile long f13279a = 0;

            @Override // com.mob.commons.k
            public void a(boolean z, boolean z2, long j) {
                if (z2) {
                    this.f13279a = System.currentTimeMillis();
                    c gVar = new g();
                    gVar.a(new Long[]{0L, Long.valueOf(this.f13279a), Long.valueOf(System.currentTimeMillis())}).b(false).a(true);
                    d.a().a(gVar, 0L, 1);
                }
                if (!z) {
                    if (j > 0) {
                        c gVar2 = new g();
                        gVar2.a(new Long[]{2L, Long.valueOf(this.f13279a), Long.valueOf(System.currentTimeMillis())}).b(false).a(true);
                        d.a().a(gVar2, 0L, 1);
                        return;
                    }
                    return;
                }
                if (z2) {
                    return;
                }
                this.f13279a = System.currentTimeMillis();
                c gVar3 = new g();
                gVar3.a(new Long[]{1L, Long.valueOf(this.f13279a), Long.valueOf(System.currentTimeMillis())}).b(false).a(true);
                d.a().a(gVar3, 0L, 0);
            }
        };
        com.mob.commons.l.a().a(f13278c);
        return true;
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        if (g()) {
            return;
        }
        Long[] lArr = (Long[]) this.f13252b;
        long jLongValue = lArr[0].longValue();
        long jLongValue2 = lArr[1].longValue();
        long jLongValue3 = (jLongValue != 3 || lArr.length >= 3) ? lArr[2].longValue() : System.currentTimeMillis();
        if (jLongValue == 0) {
            m();
            a(jLongValue2, jLongValue3);
            b(jLongValue2);
        } else if (jLongValue == 1 || jLongValue == 3) {
            a(jLongValue2, jLongValue3);
            b(jLongValue2);
        } else if (jLongValue == 2) {
            a(jLongValue2, jLongValue3);
            m();
        }
    }

    @Override // com.mob.commons.a.c
    protected void c() {
        n();
    }

    private void a(long j, long j2) {
        try {
            ab abVarA = ab.a();
            String str = d;
            HashMap map = (HashMap) abVarA.c(str, null);
            if (map == null) {
                map = new HashMap();
            }
            map.put(Long.valueOf(j), Long.valueOf(j2));
            ab.a().b(str, map);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }
}
