package com.secret.prettyhezi.Registration;

import android.view.View;
import com.secret.prettyhezi.Registration.d;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.secret.prettyhezi.controls.PullToRefresh.h {
    int E;

    class a extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7212b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f7212b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            e.this.X();
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            d dVar = (d) com.secret.prettyhezi.f.d(str, d.class);
            if (dVar.code != 200) {
                f(dVar.err);
                return;
            }
            e eVar = e.this;
            d.a aVar = dVar.data;
            eVar.h0(aVar.items, aVar.pages > this.f7212b);
        }
    }

    public e(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        this.E = i6;
        this.f8383y.setDividerHeight(g4.h.r(0.5f));
        this.f8383y.setBackgroundColor(-1);
        W();
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public void b0(int i6) {
        com.secret.prettyhezi.j.o(v.f7323a + "user/registration/code/json?t=" + this.E + "&page=" + i6, true, new a((Yclh4J3zF) getContext(), i6));
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public boolean d0() {
        return true;
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public c Y(View view, b bVar) {
        c cVar = (view == null || !(view instanceof c)) ? new c((Yclh4J3zF) getContext()) : (c) view;
        cVar.b(bVar);
        return cVar;
    }
}
