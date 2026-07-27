package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class XqHnBW extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f8210r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f8211s;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f8212d;

        a(e eVar) {
            this.f8212d = eVar;
        }

        @Override // g4.e
        public void a(View view) {
            XqHnBW xqHnBW = XqHnBW.this;
            e eVar = this.f8212d;
            T02FXV.U0(xqHnBW, eVar.name, eVar.url);
        }
    }

    class b extends t.g {
        b(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            d dVar = (d) f.d(str, d.class);
            if (dVar.code == 200) {
                XqHnBW.this.V0(dVar.data);
            } else {
                f(dVar.err);
            }
        }
    }

    class c extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8215a;

        c(int i6) {
            this.f8215a = i6;
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            d dVar = (d) f.d(str, d.class);
            dVar.version = this.f8215a;
            g4.f.a().q("keyAboutCt", f.e(dVar));
        }
    }

    static class d extends com.secret.prettyhezi.Server.w {
        e[] data;
        int version;

        d() {
        }
    }

    static class e implements Serializable {
        public String name;
        public String url;
        public String value;

        e() {
        }
    }

    public static void T0() {
        String strI = g4.f.a().i("keyAboutCt", HttpUrl.FRAGMENT_ENCODE_SET);
        int i6 = strI.length() > 0 ? ((d) f.d(strI, d.class)).version : 0;
        int i7 = MainApplication.f6868r.k().sys.about;
        if (i7 > i6) {
            j.q(com.secret.prettyhezi.Server.v.f7324b + "about", null, 0, new c(i7));
        }
    }

    void U0() {
        j.q(com.secret.prettyhezi.Server.v.f7324b + "about", null, 0, new b(this));
    }

    void V0(e[] eVarArr) {
        this.f8211s.removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
        for (e eVar : eVarArr) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
            linearLayout.setGravity(16);
            this.f8211s.addView(linearLayout, layoutParams);
            linearLayout.addView(g4.d.b(this, 16.0f, -16777216, eVar.name), new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout.addView(g4.d.b(this, 14.0f, -16777216, eVar.value), new LinearLayout.LayoutParams(-2, -2));
            linearLayout.setBackground(g4.h.f(0, Color.parseColor("#a0a0a0")));
            linearLayout.setOnClickListener(new a(eVar));
            X(this.f8211s, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f8210r = linearLayoutD0;
        N(linearLayoutD0, t0(R.string.About));
        LinearLayout linearLayoutE = e(this.f8210r);
        this.f8211s = linearLayoutE;
        linearLayoutE.setGravity(1);
        String strI = g4.f.a().i("keyAboutCt", HttpUrl.FRAGMENT_ENCODE_SET);
        if (strI.length() > 0) {
            d dVar = (d) f.d(strI, d.class);
            V0(dVar.data);
            if (MainApplication.f6868r.k().sys.about <= dVar.version) {
                return;
            }
        }
        U0();
    }
}
