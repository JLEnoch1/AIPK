package com.secret.prettyhezi.Game.Try;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.Game.Try.NmszvX;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.u;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.e;
import g4.h;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class HO1dL extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6568r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f6569s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ScrollView f6570t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f6571u;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            d dVar = (d) f.d(str, d.class);
            if (dVar.code != 200) {
                f(dVar.err);
                return;
            }
            for (int i6 = 0; i6 < dVar.data.length; i6++) {
                HO1dL hO1dL = HO1dL.this;
                b bVar = hO1dL.new b(hO1dL, dVar.data[i6]);
                if (i6 > 0) {
                    bVar.a(true);
                }
                HO1dL.this.f6571u.addView(bVar, new LinearLayout.LayoutParams(-1, -2));
            }
        }
    }

    class b extends LinearLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LinearLayout f6573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        u f6574c;

        class a extends e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ HO1dL f6576d;

            a(HO1dL hO1dL) {
                this.f6576d = hO1dL;
            }

            @Override // g4.e
            protected void a(View view) {
                b bVar = b.this;
                bVar.a(bVar.f6573b.getVisibility() == 0);
            }
        }

        public b(Yclh4J3zF yclh4J3zF, c cVar) {
            super(yclh4J3zF);
            setOrientation(1);
            LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
            int i6 = 0;
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setBackgroundColor(Color.parseColor("#555555"));
            linearLayout.setPadding(h.r(8.0f), 0, h.r(12.0f), 0);
            linearLayout.addView(g4.d.c(yclh4J3zF, 14, -1, cVar.trade_date, 16), new LinearLayout.LayoutParams(0, -2, 1.0f));
            this.f6574c = u.a(new z(yclh4J3zF, R.drawable.ic_right_arrow), 7, 13);
            linearLayout.addView(this.f6574c, new LinearLayout.LayoutParams(h.r(20.0f), h.r(20.0f)));
            this.f6574c.setRotation(270.0f);
            linearLayout.setOnClickListener(new a(HO1dL.this));
            addView(linearLayout, new LinearLayout.LayoutParams(-1, h.r(40.0f)));
            HO1dL.this.W(this, Color.parseColor("#cccccc"), 1.0f, 0, 0);
            LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
            this.f6573b = linearLayout2;
            linearLayout2.setOrientation(1);
            addView(this.f6573b, new LinearLayout.LayoutParams(-1, -2));
            while (true) {
                NmszvX.c[] cVarArr = cVar.item;
                if (i6 >= cVarArr.length) {
                    return;
                }
                this.f6573b.addView(NmszvX.U0(yclh4J3zF, cVarArr[i6], i6), new LinearLayout.LayoutParams(-1, h.r(32.0f)));
                HO1dL.this.W(this.f6573b, Color.parseColor("#cccccc"), 0.5f, 0, 0);
                i6++;
            }
        }

        void a(boolean z5) {
            this.f6573b.setVisibility(z5 ? 8 : 0);
            this.f6574c.setRotation(z5 ? 90.0f : 270.0f);
        }
    }

    static class c implements Serializable {
        public NmszvX.c[] item;
        public String trade_date;

        c() {
        }
    }

    static class d extends w {
        public c[] data;

        d() {
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(h.r(12.0f), 0, h.r(6.0f), 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f6568r.addView(linearLayout, new LinearLayout.LayoutParams(-1, h.r(40.0f)));
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, "名次");
        TextView textViewB2 = g4.d.b(this, 14.0f, -16777216, "昵称");
        TextView textViewB3 = g4.d.b(this, 14.0f, -16777216, "玩币");
        TextView textViewB4 = g4.d.b(this, 14.0f, -16777216, "奖励");
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 2.0f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 4.0f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 4.0f));
        linearLayout.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 4.0f));
    }

    void U0(long j6) {
        this.f6571u.removeAllViews();
        H0();
        j.q(com.secret.prettyhezi.Game.j.a() + (j6 == 0 ? "demo/day/integral/history/json" : "demo/week/integral/history/json"), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new a(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        long j6 = extras != null ? extras.getLong("id") : 0L;
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6568r = linearLayoutC0;
        this.f6569s = N(linearLayoutC0, j6 == 0 ? "日榜历史记录" : "周榜历史记录");
        T0();
        ScrollView scrollView = new ScrollView(this);
        this.f6570t = scrollView;
        scrollView.setScrollBarSize(0);
        this.f6570t.setVerticalScrollBarEnabled(false);
        this.f6568r.addView(this.f6570t, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6571u = linearLayout;
        linearLayout.setOrientation(1);
        this.f6570t.addView(this.f6571u, new LinearLayout.LayoutParams(-1, -2));
        U0(j6);
    }
}
