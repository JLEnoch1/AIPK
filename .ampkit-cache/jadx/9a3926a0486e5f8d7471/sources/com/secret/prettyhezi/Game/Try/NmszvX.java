package com.secret.prettyhezi.Game.Try;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.e;
import g4.h;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class NmszvX extends QxCkV {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int[] f6578w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int[] f6579x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6580r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f6581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ScrollView f6582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f6583u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f6584v;

    class a extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f6585d;

        a(long j6) {
            this.f6585d = j6;
        }

        @Override // g4.e
        protected void a(View view) {
            NmszvX.this.O0(HO1dL.class, this.f6585d);
        }
    }

    class b extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f6587b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Yclh4J3zF yclh4J3zF, long j6) {
            super(yclh4J3zF);
            this.f6587b = j6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            d dVar = (d) f.d(str, d.class);
            if (dVar.code == 200) {
                NmszvX.this.W0(dVar.data, this.f6587b);
            } else {
                f(dVar.err);
            }
        }
    }

    public static class c implements Serializable {
        public long bonus;
        public long integral;
        public String nickname;
        public long uid;
    }

    static class d extends w {
        public c[] data;

        d() {
        }
    }

    public static LinearLayout U0(Yclh4J3zF yclh4J3zF, c cVar, int i6) {
        String string;
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setPadding(h.r(12.0f), 0, h.r(6.0f), 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor(cVar.bonus > 0 ? "#f00000" : "#f0f0f0"));
        TextView textViewB = g4.d.b(yclh4J3zF, 14.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET + (i6 + 1));
        TextView textViewB2 = g4.d.b(yclh4J3zF, 13.0f, -16777216, cVar.nickname);
        TextView textViewB3 = g4.d.b(yclh4J3zF, 13.0f, -16777216, cVar.integral + HttpUrl.FRAGMENT_ENCODE_SET);
        if (cVar.bonus == 0) {
            string = "-";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(cVar.bonus);
            sb.append(cVar.bonus < 100 ? "天VIP" : "金币");
            string = sb.toString();
        }
        TextView textViewB4 = g4.d.b(yclh4J3zF, 13.0f, -16777216, string);
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 2.0f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 4.0f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 4.0f));
        linearLayout.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 4.0f));
        return linearLayout;
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(h.r(12.0f), 0, h.r(6.0f), 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f6580r.addView(linearLayout, new LinearLayout.LayoutParams(-1, h.r(40.0f)));
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, "名次");
        TextView textViewB2 = g4.d.b(this, 14.0f, -16777216, "昵称");
        TextView textViewB3 = g4.d.b(this, 14.0f, -16777216, "玩币");
        TextView textViewB4 = g4.d.b(this, 12.0f, -16777216, "预期奖励");
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 2.0f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 4.0f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 4.0f));
        linearLayout.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 4.0f));
    }

    void V0(long j6) {
        String str;
        int[] iArr;
        int[] iArr2;
        int i6 = 0;
        if (j6 == 0 && (iArr2 = f6578w) != null && iArr2.length > 0) {
            str = "日榜前" + f6578w.length + "名分别奖励VIP天数：";
            while (i6 < f6578w.length) {
                if (i6 != 0) {
                    str = str + ", ";
                }
                str = str + f6578w[i6];
                i6++;
            }
        } else if (j6 != 1 || (iArr = f6579x) == null || iArr.length <= 0) {
            str = HttpUrl.FRAGMENT_ENCODE_SET;
        } else {
            str = "周榜前" + f6579x.length + "名分别奖励VIP天数：";
            while (i6 < f6579x.length) {
                if (i6 != 0) {
                    str = str + ", ";
                }
                str = str + f6579x[i6];
                i6++;
            }
        }
        this.f6584v.setText(str);
        this.f6583u.removeAllViews();
        H0();
        j.q(com.secret.prettyhezi.Game.j.a() + (j6 == 0 ? "demo/day/integral/json" : "demo/week/integral/json"), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new b(this, j6));
    }

    void W0(c[] cVarArr, long j6) {
        for (int i6 = 0; i6 < cVarArr.length; i6++) {
            this.f6583u.addView(U0(this, cVarArr[i6], i6), new LinearLayout.LayoutParams(-1, h.r(32.0f)));
            W(this.f6583u, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        long j6 = extras != null ? extras.getLong("id") : 0L;
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6580r = linearLayoutC0;
        this.f6581s = O(linearLayoutC0, j6 == 0 ? "试玩日榜" : "试玩周榜", "历史榜单", new a(j6));
        W(this.f6580r, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        TextView textViewA = g4.d.a(this, 12.0f, -65536);
        this.f6584v = textViewA;
        textViewA.setBackgroundColor(-1);
        this.f6584v.setPadding(h.r(10.0f), h.r(6.0f), h.r(4.0f), h.r(6.0f));
        this.f6580r.addView(this.f6584v, new LinearLayout.LayoutParams(-1, -2));
        T0();
        ScrollView scrollView = new ScrollView(this);
        this.f6582t = scrollView;
        scrollView.setScrollBarSize(0);
        this.f6582t.setVerticalScrollBarEnabled(false);
        this.f6580r.addView(this.f6582t, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6583u = linearLayout;
        linearLayout.setOrientation(1);
        this.f6582t.addView(this.f6583u, new LinearLayout.LayoutParams(-1, -2));
        V0(j6);
    }
}
