package com.secret.prettyhezi.Game.Number;

import android.view.View;
import android.widget.LinearLayout;
import com.secret.prettyhezi.controls.t;

/* JADX INFO: loaded from: classes.dex */
public class a extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.secret.prettyhezi.controls.c f6386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    t f6387c;

    /* JADX INFO: renamed from: com.secret.prettyhezi.Game.Number.a$a, reason: collision with other inner class name */
    class C0079a implements com.secret.prettyhezi.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.e f6388a;

        C0079a(com.secret.prettyhezi.e eVar) {
            this.f6388a = eVar;
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            a.this.f6386b.setEnabled(i6 > 1);
            a.this.f6386b.setVisibility(i6 <= 1 ? 4 : 0);
            this.f6388a.a(i6);
        }
    }

    public a(GFccD2FL gFccD2FL, com.secret.prettyhezi.e eVar) {
        super(gFccD2FL);
        setPadding(g4.h.r(1.0f), 0, g4.h.r(8.0f), 0);
        setOrientation(0);
        setGravity(16);
        com.secret.prettyhezi.controls.c cVar = new com.secret.prettyhezi.controls.c(gFccD2FL, "中奖即停");
        this.f6386b = cVar;
        cVar.setSelected(false);
        this.f6386b.setVisibility(4);
        addView(this.f6386b, new LinearLayout.LayoutParams(0, -2, 1.0f));
        View viewC = g4.d.c(gFccD2FL, 12, -65536, String.format("(限追%d期)", Integer.valueOf(gFccD2FL.M.buy_num)), 16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.rightMargin = g4.h.r(4.0f);
        addView(viewC, layoutParams);
        float f6 = 14;
        addView(g4.d.b(gFccD2FL, f6, -16777216, "追"), new LinearLayout.LayoutParams(-2, -2));
        this.f6387c = new t(gFccD2FL, gFccD2FL.M.buy_num);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, g4.h.r(30.0f));
        int iR = g4.h.r(2.0f);
        layoutParams2.rightMargin = iR;
        layoutParams2.leftMargin = iR;
        addView(this.f6387c, layoutParams2);
        this.f6387c.b(new C0079a(eVar));
        addView(g4.d.b(gFccD2FL, f6, -16777216, "期"), new LinearLayout.LayoutParams(-2, -2));
    }

    public int a() {
        return this.f6387c.a();
    }

    public boolean b() {
        return this.f6386b.isSelected();
    }

    public void c(int i6) {
        this.f6387c.c(i6);
    }
}
