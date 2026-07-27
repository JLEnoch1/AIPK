package com.secret.prettyhezi.Game.Number;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Game.Number.k;
import com.secret.prettyhezi.Game.ZEVY6ZI;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class f extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GFccD2FL f6422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinearLayout f6423c;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GFccD2FL f6424d;

        a(GFccD2FL gFccD2FL) {
            this.f6424d = gFccD2FL;
        }

        @Override // g4.e
        protected void a(View view) {
            GFccD2FL gFccD2FL = this.f6424d;
            gFccD2FL.O0(ZEVY6ZI.class, gFccD2FL.f6357s ? 1L : 0L);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k.c f6426d;

        b(k.c cVar) {
            this.f6426d = cVar;
        }

        @Override // g4.e
        protected void a(View view) {
            GFccD2FL gFccD2FL = f.this.f6422b;
            if (gFccD2FL.L.open == 1) {
                gFccD2FL.E("没开场，请晚些再来玩", new Yclh4J3zF.s(), true);
                return;
            }
            if (gFccD2FL.f6358t != 1) {
                return;
            }
            k.b bVar = new k.b();
            bVar.CopyFrom(this.f6426d);
            bVar.integralSum = this.f6426d.Value();
            GFccD2FL gFccD2FL2 = f.this.f6422b;
            bVar.id = gFccD2FL2.M.id;
            gFccD2FL2.T0(bVar);
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            k.d dVar = (k.d) com.secret.prettyhezi.f.d(str, k.d.class);
            if (dVar.code != 200) {
                f.this.f6422b.x0(dVar);
                return;
            }
            f.this.f6423c.removeAllViews();
            k.c[] cVarArr = dVar.data;
            if (cVarArr == null || cVarArr.length == 0) {
                f.this.a();
                return;
            }
            int i6 = 0;
            while (true) {
                k.c[] cVarArr2 = dVar.data;
                if (i6 >= cVarArr2.length) {
                    return;
                }
                f.this.b(cVarArr2[i6]);
                i6++;
            }
        }
    }

    public f(GFccD2FL gFccD2FL) {
        super(gFccD2FL);
        this.f6422b = gFccD2FL;
        setOrientation(1);
        setBackground(g4.h.c(Color.parseColor("#dddddd"), 5.0f, -16777216, 2.0f));
        LinearLayout linearLayout = new LinearLayout(gFccD2FL);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(g4.h.r(10.0f), 0, g4.h.r(10.0f), 0);
        linearLayout.addView(g4.d.b(gFccD2FL, 14.0f, -16777216, "上期投注记录:"), new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(50.0f)));
        TextView textViewC = g4.d.c(gFccD2FL, 16, -1, "所有投注记录", 17);
        textViewC.setBackground(g4.h.e(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f)));
        textViewC.setOnClickListener(new a(gFccD2FL));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(140.0f), g4.h.r(38.0f)));
        LinearLayout linearLayout2 = new LinearLayout(gFccD2FL);
        this.f6423c = linearLayout2;
        linearLayout2.setOrientation(1);
        addView(this.f6423c, new LinearLayout.LayoutParams(-1, -2));
    }

    public static LinearLayout c(Context context, k.c cVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(g4.h.r(10.0f), 0, g4.h.r(10.0f), 0);
        linearLayout.addView(g4.d.b(context, 12.0f, -16777216, cVar.Name()), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(g4.d.b(context, 10.0f, Color.parseColor("#333333"), "下注 "));
        linearLayout.addView(g4.d.b(context, 12.0f, Color.parseColor("#ff0000"), cVar.Value() + HttpUrl.FRAGMENT_ENCODE_SET), new LinearLayout.LayoutParams(g4.h.r(60.0f), -2));
        return linearLayout;
    }

    void a() {
        this.f6422b.R(this.f6423c, Color.parseColor("#666666"), 0.5f, 0, 0, 0);
        this.f6423c.addView(g4.d.c(this.f6422b, 16, -16777216, "上期没有下注", 17), new LinearLayout.LayoutParams(-1, g4.h.r(38.0f)));
    }

    void b(k.c cVar) {
        this.f6422b.R(this.f6423c, Color.parseColor("#666666"), 0.5f, 0, 0, 0);
        LinearLayout linearLayoutC = c(this.f6422b, cVar);
        TextView textViewE = com.secret.prettyhezi.Game.Number.c.e(this.f6422b, "追投", linearLayoutC);
        int i6 = this.f6422b.L.open;
        if (i6 == 1 || i6 == 2) {
            textViewE.setEnabled(false);
        }
        textViewE.setOnClickListener(new b(cVar));
        this.f6423c.addView(linearLayoutC, new LinearLayout.LayoutParams(-1, g4.h.r(42.0f)));
    }

    void d() {
        com.secret.prettyhezi.j.q(this.f6422b.k1() + "order/record/up/json", com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new c(this.f6422b));
    }
}
