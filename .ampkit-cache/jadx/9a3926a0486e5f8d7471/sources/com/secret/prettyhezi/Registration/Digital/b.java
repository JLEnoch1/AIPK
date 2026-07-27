package com.secret.prettyhezi.Registration.Digital;

import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.e;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ArrayList f7115b = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f7114a = -1;

    class a extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f7116b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Yclh4J3zF yclh4J3zF, e eVar) {
            super(yclh4J3zF);
            this.f7116b = eVar;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Registration.Digital.a aVar = (com.secret.prettyhezi.Registration.Digital.a) f.d(str, com.secret.prettyhezi.Registration.Digital.a.class);
            if (aVar.code != 200) {
                com.secret.prettyhezi.Registration.f.a();
                d(aVar.err);
                return;
            }
            b.f7114a = -1L;
            b.f7115b.clear();
            for (c cVar : aVar.data) {
                b.f7115b.add(cVar);
                if (cVar.status == 0) {
                    b.f7114a = cVar.id;
                }
            }
            this.f7116b.a(200);
        }
    }

    public static c a(long j6) {
        for (c cVar : f7115b) {
            if (cVar.id == j6) {
                return cVar;
            }
        }
        return null;
    }

    public static void b(Yclh4J3zF yclh4J3zF, e eVar) {
        j.o(v.f7323a + "shop/reg/list", true, new a(yclh4J3zF, eVar));
    }
}
