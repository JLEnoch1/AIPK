package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.User.Ticket.O3FiaPAJ;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.share.Fr0m1CD;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class O0icrqwX extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6954r;

    class a extends com.secret.prettyhezi.Server.n {
        public String content;
        boolean expanded = false;
        public String name;

        a() {
        }
    }

    public class b extends com.secret.prettyhezi.Server.w {
        public a data;

        public class a implements Serializable {
            public a[] items;
            public int pages;
            public int total;

            public a() {
            }
        }

        public b() {
        }
    }

    class c extends com.secret.prettyhezi.View.u {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        a f6955m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        TextView f6956n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        WebView f6957o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        z f6958p;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ O0icrqwX f6960d;

            a(O0icrqwX o0icrqwX) {
                this.f6960d = o0icrqwX;
            }

            @Override // g4.e
            public void a(View view) {
                c cVar = c.this;
                if (cVar.f6955m.expanded) {
                    cVar.p();
                } else {
                    cVar.q();
                }
                c.this.f6955m.expanded = !r2.expanded;
            }
        }

        class b extends WebViewClient {
            b() {
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                O0icrqwX o0icrqwX;
                Class cls;
                if (!str.startsWith("app://")) {
                    T02FXV.T0(c.this.getContext(), "详情", str);
                    return true;
                }
                if (str.equals("app://mycards")) {
                    if (MainApplication.f6868r.r() != null) {
                        o0icrqwX = O0icrqwX.this;
                        cls = O3FiaPAJ.class;
                        o0icrqwX.N0(cls);
                        return true;
                    }
                    O0icrqwX.this.N0(CfTs9fWO.class);
                    return true;
                }
                if (str.equals("app://share")) {
                    if (MainApplication.f6868r.r() != null) {
                        o0icrqwX = O0icrqwX.this;
                        cls = Fr0m1CD.class;
                        o0icrqwX.N0(cls);
                        return true;
                    }
                    O0icrqwX.this.N0(CfTs9fWO.class);
                    return true;
                }
                if (!str.equals("app://rrvideo_status2") && !str.equals("app://rrvideo_status3")) {
                    str.equals("app://upuser");
                    return true;
                }
                str.equals("app://rrvideo_status3");
                Yclh4J3zF yclh4J3zFY0 = O0icrqwX.this.y0();
                if (!(yclh4J3zFY0 instanceof ZIgnJ)) {
                    return true;
                }
                O0icrqwX.this.finish();
                ((ZIgnJ) yclh4J3zFY0).k1(5, -1);
                return true;
            }
        }

        public c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF, 0);
            setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), 6);
            LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            this.f6956n = g4.d.c(yclh4J3zF, 18, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 16);
            this.f6958p = new z(yclh4J3zF, R.drawable.ic_dropdown);
            linearLayout.addView(this.f6956n, new LinearLayout.LayoutParams(0, -2, 1.0f));
            this.f6956n.setPadding(g4.h.r(0.0f), g4.h.r(6.0f), 0, g4.h.r(6.0f));
            linearLayout.addView(this.f6958p, new LinearLayout.LayoutParams(g4.h.r(20.0f), g4.h.r(20.0f)));
            linearLayout.setOnClickListener(new a(O0icrqwX.this));
        }

        @Override // com.secret.prettyhezi.View.u
        public void a(com.secret.prettyhezi.Server.n nVar) {
            a aVar = (a) nVar;
            this.f6955m = aVar;
            this.f6956n.setText(aVar.name);
            if (this.f6955m.expanded) {
                q();
            } else {
                p();
            }
        }

        void p() {
            WebView webView = this.f6957o;
            if (webView != null) {
                removeView(webView);
                this.f6957o = null;
                this.f6958p.setRotation(0.0f);
            }
        }

        void q() {
            if (this.f6957o == null) {
                WebView webView = new WebView(O0icrqwX.this);
                this.f6957o = webView;
                webView.setBackgroundColor(Color.parseColor("#f0f0f0"));
                this.f6957o.setWebViewClient(new b());
                this.f6957o.setVerticalScrollBarEnabled(false);
                this.f6957o.loadData(this.f6955m.content, "text/html; charset=UTF-8", null);
                addView(this.f6957o, new LinearLayout.LayoutParams(-1, -2));
                this.f6958p.setRotation(180.0f);
            }
        }
    }

    class d extends com.secret.prettyhezi.controls.PullToRefresh.h {

        class a extends t.g {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f6963b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Yclh4J3zF yclh4J3zF, int i6) {
                super(yclh4J3zF);
                this.f6963b = i6;
            }

            @Override // com.secret.prettyhezi.t.g
            public void f(String str) {
                super.f(str);
                d.this.X();
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                b bVar = (b) f.d(str, b.class);
                if (bVar.code != 200) {
                    f(bVar.err);
                    return;
                }
                d dVar = d.this;
                b.a aVar = bVar.data;
                dVar.h0(aVar.items, aVar.pages > this.f6963b);
            }
        }

        public d() {
            super(O0icrqwX.this);
            this.f8383y.setDividerHeight(g4.h.r(0.5f));
            this.f8383y.setBackgroundColor(-1);
            W();
            V("暂无数据");
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.h
        public void b0(int i6) {
            j.q(com.secret.prettyhezi.Server.v.f7324b + "fq?page=" + i6, null, 4, new a(O0icrqwX.this, i6));
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.h
        public boolean d0() {
            return true;
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.h
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public c Y(View view, a aVar) {
            c cVar;
            if (view == null || !(view instanceof c)) {
                O0icrqwX o0icrqwX = O0icrqwX.this;
                cVar = o0icrqwX.new c(o0icrqwX);
            } else {
                cVar = (c) view;
            }
            cVar.b(aVar);
            return cVar;
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6954r = linearLayoutC0;
        N(linearLayoutC0, t0(R.string.FAQ));
        this.f6954r.addView(new d(), new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }
}
