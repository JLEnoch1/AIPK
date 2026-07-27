package io.sentry.rrweb;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.tl2;
import io.sentry.rrweb.RRWebEventType;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RRWebEventType f22770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f22771b;

    public static final class a {
        public boolean a(b bVar, String str, kl2 kl2Var, mf1 mf1Var) throws Exception {
            str.hashCode();
            if (str.equals("type")) {
                bVar.f22770a = (RRWebEventType) tl2.c((RRWebEventType) kl2Var.X(mf1Var, new RRWebEventType.a()), "");
                return true;
            }
            if (!str.equals("timestamp")) {
                return false;
            }
            bVar.f22771b = kl2Var.nextLong();
            return true;
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.b$b, reason: collision with other inner class name */
    public static final class C0696b {
        public void a(b bVar, pl2 pl2Var, mf1 mf1Var) throws IOException {
            pl2Var.f("type").d(mf1Var, bVar.f22770a);
            pl2Var.f("timestamp").a(bVar.f22771b);
        }
    }

    protected b(RRWebEventType rRWebEventType) {
        this.f22770a = rRWebEventType;
        this.f22771b = System.currentTimeMillis();
    }

    public long e() {
        return this.f22771b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f22771b == bVar.f22771b && this.f22770a == bVar.f22770a;
    }

    public void f(long j) {
        this.f22771b = j;
    }

    public RRWebEventType getType() {
        return this.f22770a;
    }

    public int hashCode() {
        return tl2.b(this.f22770a, Long.valueOf(this.f22771b));
    }

    protected b() {
        this(RRWebEventType.Custom);
    }
}
