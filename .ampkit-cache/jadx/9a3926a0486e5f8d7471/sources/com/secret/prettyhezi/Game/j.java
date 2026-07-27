package com.secret.prettyhezi.Game;

import com.secret.prettyhezi.Game.Number.GFccD2FL;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static m0 f6687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f6688b;

    class a extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.e f6690b;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Game.j$a$a, reason: collision with other inner class name */
        class RunnableC0085a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f6691a;

            RunnableC0085a(c cVar) {
                this.f6691a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                Yclh4J3zF yclh4J3zF = a.this.f6689a;
                if (yclh4J3zF instanceof GFccD2FL) {
                    long j6 = this.f6691a.data.loss;
                    if (j6 > 0) {
                        j.c(yclh4J3zF, j6);
                    }
                }
                a.this.f6690b.a(200);
            }
        }

        a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
            this.f6689a = yclh4J3zF;
            this.f6690b = eVar;
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            c cVar = (c) com.secret.prettyhezi.f.d(str, c.class);
            if (cVar.code == 200) {
                j.f6687a.integral = cVar.data.integral;
                if (this.f6689a.isFinishing() || this.f6689a.isDestroyed()) {
                    return;
                }
                this.f6689a.runOnUiThread(new RunnableC0085a(cVar));
            }
        }
    }

    public static class b implements Serializable {
    }

    public static class c extends com.secret.prettyhezi.Server.w {
        public a data;

        public static class a implements Serializable {
            public int integral;
            public long loss;
        }
    }

    public static String a() {
        return MainApplication.f6868r.p(16);
    }

    public static void b(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
        com.secret.prettyhezi.j.t(a() + "auth/integral/json", com.secret.prettyhezi.f.e(new b()), f6687a.token.token, 3, new a(yclh4J3zF, eVar));
    }

    static void c(Yclh4J3zF yclh4J3zF, long j6) {
        if (j6 > f6688b) {
            f6688b = j6;
            yclh4J3zF.z("你今日已经输掉超过" + j6 + "金币，请注意心态");
        }
    }
}
