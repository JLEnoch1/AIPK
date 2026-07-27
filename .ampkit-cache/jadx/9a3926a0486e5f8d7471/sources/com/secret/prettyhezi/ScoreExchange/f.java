package com.secret.prettyhezi.ScoreExchange;

import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b.a f7289a;

    class a extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.e f7291b;

        /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.f$a$a, reason: collision with other inner class name */
        class RunnableC0110a implements Runnable {
            RunnableC0110a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f7291b.a(0);
            }
        }

        a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
            this.f7290a = yclh4J3zF;
            this.f7291b = eVar;
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            b bVar = (b) com.secret.prettyhezi.f.d(str, b.class);
            if (bVar.code == 200) {
                f.f7289a = bVar.data;
                if (this.f7290a.isFinishing() && this.f7290a.isDestroyed()) {
                    return;
                }
                this.f7290a.runOnUiThread(new RunnableC0110a());
            }
        }
    }

    public static class b extends w {
        public a data;

        public static class a implements Serializable {
            public c[] news;
            public d[] types;
        }
    }

    public static class c extends d {
        public float cny;
    }

    public static class d implements Serializable {
        public int amount;
        public long id;
    }

    public static void a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
        if (f7289a != null) {
            eVar.a(0);
            return;
        }
        j.o(v.f7323a + "transaction/load/json", true, new a(yclh4J3zF, eVar));
    }
}
