package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
class e0 extends LinearLayout {

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c0 f6660e;

        a(Yclh4J3zF yclh4J3zF, c0 c0Var) {
            this.f6659d = yclh4J3zF;
            this.f6660e = c0Var;
        }

        @Override // g4.e
        protected void a(View view) {
            Yclh4J3zF yclh4J3zF = this.f6659d;
            c0 c0Var = this.f6660e;
            yclh4J3zF.P0(Pg9LpZuWU.class, c0Var.id, c0Var.ltyid);
        }
    }

    public e0(Yclh4J3zF yclh4J3zF, c0 c0Var) {
        super(yclh4J3zF);
        setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        setOrientation(1);
        setBackgroundColor(-1);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(30.0f)));
        linearLayout.addView(g4.d.b(yclh4J3zF, 18.0f, -16777216, c0Var.title), new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.c(yclh4J3zF, 14, -65536, c0Var.Price() + "金币/注", 5), new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        addView(linearLayout2, new LinearLayout.LayoutParams(-1, g4.h.r(46.0f)));
        linearLayout2.addView(g4.d.b(yclh4J3zF, 14.0f, Color.parseColor("#888888"), String.format("当期编号:%s\n夺宝进度:%d/%d", c0Var.order_no, Integer.valueOf(c0Var.share - c0Var.sy_share), Integer.valueOf(c0Var.share))), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC = g4.d.c(yclh4J3zF, 16, -1, "立即夺宝", 17);
        linearLayout2.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(38.0f)));
        textViewC.setBackground(g4.h.d(g4.h.b(-65536, 6.0f), g4.h.b(Color.parseColor("#bb0000"), 6.0f)));
        setBackground(g4.h.d(g4.h.b(-1, 0.0f), g4.h.b(Color.parseColor("#dddddd"), 0.0f)));
        setOnClickListener(new a(yclh4J3zF, c0Var));
    }
}
