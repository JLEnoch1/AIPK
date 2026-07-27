package com.secret.prettyhezi.message;

import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile com.secret.prettyhezi.message.a[] f8741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f8742b;

    class a extends j.e {

        /* JADX INFO: renamed from: com.secret.prettyhezi.message.c$a$a, reason: collision with other inner class name */
        class RunnableC0132a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Yclh4J3zF f8743a;

            RunnableC0132a(Yclh4J3zF yclh4J3zF) {
                this.f8743a = yclh4J3zF;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((Did3OM) this.f8743a).Z0();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ZIgnJ.N.f8280r.l();
            }
        }

        /* JADX INFO: renamed from: com.secret.prettyhezi.message.c$a$c, reason: collision with other inner class name */
        class RunnableC0133c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Yclh4J3zF f8746a;

            RunnableC0133c(Yclh4J3zF yclh4J3zF) {
                this.f8746a = yclh4J3zF;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((LN8s2nY) this.f8746a).m1();
            }
        }

        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.secret.prettyhezi.i.p();
            }
        }

        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
        @Override // com.secret.prettyhezi.j.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void c(String str) {
            Runnable runnableC0133c;
            b bVar = (b) com.secret.prettyhezi.f.d(str, b.class);
            if (bVar.code != 200) {
                return;
            }
            c.a(bVar.data);
            Yclh4J3zF yclh4J3zFJ = g4.h.j();
            if (yclh4J3zFJ instanceof Did3OM) {
                runnableC0133c = new RunnableC0132a(yclh4J3zFJ);
            } else {
                if (!(yclh4J3zFJ instanceof ZIgnJ)) {
                    if (yclh4J3zFJ instanceof LN8s2nY) {
                        runnableC0133c = new RunnableC0133c(yclh4J3zFJ);
                    }
                    if (c.e() <= 0) {
                        yclh4J3zFJ.runOnUiThread(new d());
                        return;
                    }
                    return;
                }
                runnableC0133c = new b();
            }
            yclh4J3zFJ.runOnUiThread(runnableC0133c);
            if (c.e() <= 0) {
            }
        }
    }

    static class b extends w {
        com.secret.prettyhezi.message.a[] data;

        b() {
        }
    }

    static void a(com.secret.prettyhezi.message.a[] aVarArr) {
        if (aVarArr == null || f8741a == null) {
            f8741a = aVarArr;
        }
        if (f8741a.length != aVarArr.length) {
            f8741a = aVarArr;
        }
        for (com.secret.prettyhezi.message.a aVar : aVarArr) {
            com.secret.prettyhezi.message.a aVarD = d(aVar.id);
            if (aVarD == null) {
                f8741a = aVarArr;
                return;
            }
            aVarD.msgs = aVar.msgs;
        }
    }

    public static void b() {
        f8742b = System.currentTimeMillis();
        com.secret.prettyhezi.j.o(v.f7323a + "chat/json", true, new a());
    }

    public static void c() {
        long jCurrentTimeMillis = System.currentTimeMillis() - f8742b;
        if (jCurrentTimeMillis < 60000) {
            return;
        }
        if (f() || jCurrentTimeMillis >= 600000) {
            b();
        }
    }

    public static com.secret.prettyhezi.message.a d(long j6) {
        if (f8741a == null) {
            return null;
        }
        for (com.secret.prettyhezi.message.a aVar : f8741a) {
            if (aVar.id == j6) {
                return aVar;
            }
        }
        return null;
    }

    public static int e() {
        if (f8741a == null) {
            return 0;
        }
        int i6 = 0;
        for (com.secret.prettyhezi.message.a aVar : f8741a) {
            i6 += aVar.msgs;
        }
        return i6;
    }

    public static boolean f() {
        return f8741a != null && f8741a.length > 0;
    }
}
