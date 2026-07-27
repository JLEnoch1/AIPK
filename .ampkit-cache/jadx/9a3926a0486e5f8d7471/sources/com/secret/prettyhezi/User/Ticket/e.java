package com.secret.prettyhezi.User.Ticket;

import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.User.Ticket.d;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.PullToRefresh.h;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.share.Fr0m1CD;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class e extends h {

    class a extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7809b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f7809b = i6;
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
            eVar.h0(aVar.items, aVar.pages > this.f7809b);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7811d;

        b(Yclh4J3zF yclh4J3zF) {
            this.f7811d = yclh4J3zF;
        }

        @Override // g4.e
        public void a(View view) {
            this.f7811d.N0(Fr0m1CD.class);
        }
    }

    public e(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8383y.setDividerHeight(g4.h.r(0.5f));
        this.f8383y.setBackgroundColor(-1);
        W();
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public View T() {
        Yclh4J3zF yclh4J3zF = (Yclh4J3zF) getContext();
        if (yclh4J3zF instanceof O3FiaPAJ) {
            ((O3FiaPAJ) yclh4J3zF).f7795s.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textViewC = g4.d.c(getContext(), 16, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        textViewC.setText(Html.fromHtml("<u><font color=\"#000000\">暂时没有卡券，可以通过<font color=\"#ff0000\"><b>邀请用户注册</b></font>获取卡券</font></u>"));
        textViewC.setPadding(0, g4.h.r(20.0f), 0, g4.h.r(10.0f));
        textViewC.setOnClickListener(new b(yclh4J3zF));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public void b0(int i6) {
        j.o(v.f7323a + "user/card/json?page=" + i6, true, new a((Yclh4J3zF) getContext(), i6));
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public boolean d0() {
        return true;
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public c Y(View view, com.secret.prettyhezi.User.Ticket.b bVar) {
        c cVar = (view == null || !(view instanceof c)) ? new c((Yclh4J3zF) getContext()) : (c) view;
        cVar.b(bVar);
        return cVar;
    }
}
