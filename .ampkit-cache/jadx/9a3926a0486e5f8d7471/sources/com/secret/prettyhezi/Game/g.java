package com.secret.prettyhezi.Game;

import c.abc;
import com.secret.prettyhezi.Server.o;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class g extends com.secret.prettyhezi.View.t {

    class a extends t.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f6668c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.View.t tVar, int i6) {
            super(yclh4J3zF, tVar);
            this.f6668c = i6;
        }

        @Override // com.secret.prettyhezi.t.d, com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            super.a(iOException);
            ((com.secret.prettyhezi.View.t) g.this).I = false;
        }

        @Override // com.secret.prettyhezi.t.d, com.secret.prettyhezi.j.e
        public void b(int i6) {
            super.b(i6);
            ((com.secret.prettyhezi.View.t) g.this).I = false;
        }

        @Override // com.secret.prettyhezi.t.d
        public void f(String str) {
            com.secret.prettyhezi.Server.o oVarC = com.secret.prettyhezi.f.c(str, e.class);
            if (oVarC.code != 200) {
                e(oVarC.err);
                return;
            }
            int i6 = oVarC.data.total;
            if (i6 > 0 && this.f6668c == 1) {
                g.this.E(i6);
            }
            g gVar = g.this;
            o.a aVar = oVarC.data;
            gVar.f8130c = aVar.pages;
            gVar.k(aVar.items);
        }
    }

    static class b implements Serializable {
        String key = abc.c(7);
        int page;

        public b(int i6) {
            this.page = i6;
        }
    }

    public g(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, e.class);
        this.f8150w = false;
        this.f8134g = g4.h.r(4.0f);
        this.f8141n = 3;
        this.f8140m = j.a();
        g("api/bonus/wall/json?page=999");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public f l(Yclh4J3zF yclh4J3zF, e eVar, int i6) {
        return new f(yclh4J3zF);
    }

    @Override // com.secret.prettyhezi.View.t
    protected int a() {
        return 1;
    }

    @Override // com.secret.prettyhezi.View.t
    protected void q() {
        com.secret.prettyhezi.j.t(this.f8140m + "api/bonus/wall/json", com.secret.prettyhezi.f.e(new b(this.f8131d)), null, this.f8141n, new a(this.f8129b, this, this.f8131d));
    }
}
