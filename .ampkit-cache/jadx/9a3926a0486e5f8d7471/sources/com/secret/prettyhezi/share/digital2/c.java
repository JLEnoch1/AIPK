package com.secret.prettyhezi.share.digital2;

import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ArrayList f9201b = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f9200a = -1;

    class a extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.e f9202b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
            super(yclh4J3zF);
            this.f9202b = eVar;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            b bVar = (b) f.d(str, b.class);
            if (bVar.code != 200) {
                d(bVar.err);
                return;
            }
            c.f9200a = -1L;
            c.f9201b.clear();
            for (d dVar : bVar.data) {
                c.f9201b.add(dVar);
                if (dVar.status == 0) {
                    c.f9200a = dVar.id;
                }
            }
            this.f9202b.a(200);
        }
    }

    public static d a(long j6) {
        for (d dVar : f9201b) {
            if (dVar.id == j6) {
                return dVar;
            }
        }
        return null;
    }

    public static void b(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
        j.o(v.f7323a + "shop/score/list", true, new a(yclh4J3zF, eVar));
    }
}
