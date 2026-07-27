package com.secret.prettyhezi.Game.Number;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import e4.c;

/* JADX INFO: loaded from: classes.dex */
public class l extends e4.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView[] f6464e;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ GFccD2FL f6466e;

        a(int i6, GFccD2FL gFccD2FL) {
            this.f6465d = i6;
            this.f6466e = gFccD2FL;
        }

        @Override // g4.e
        protected void a(View view) {
            l.this.setCurGameType(this.f6465d);
            this.f6466e.l1(this.f6465d);
        }
    }

    public l(GFccD2FL gFccD2FL) {
        super(gFccD2FL);
        setBackgroundColor(Color.parseColor("#f0f0f0"));
        setPadding(g4.h.r(8.0f), 0, 0, g4.h.r(6.0f));
        int iR = gFccD2FL.o().x - g4.h.r(16.0f);
        int iR2 = g4.h.r(80.0f);
        int iR3 = g4.h.r(4.0f);
        int i6 = iR / (iR2 + iR3);
        if (i6 > 4 && i6 <= 7) {
            i6 = 4;
        }
        int i7 = (iR - ((i6 + 1) * iR3)) / i6;
        this.f6464e = new TextView[8];
        for (int i8 = 0; i8 < 8; i8++) {
            this.f6464e[i8] = g4.d.c(gFccD2FL, 12, -16777216, k.f6458a[i8].f6460b, 17);
            this.f6464e[i8].setBackground(g4.h.h(g4.h.c(-3355444, 5.0f, -7829368, 1.0f), g4.h.c(-1, 5.0f, -65536, 1.0f), g4.h.c(-1, 5.0f, -65536, 1.0f)));
            this.f6464e[i8].setOnClickListener(new a(i8, gFccD2FL));
            c.a aVar = new c.a(i7, g4.h.r(36.0f));
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = g4.h.r(6.0f);
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = iR3;
            addView(this.f6464e[i8], aVar);
        }
    }

    void setCurGameType(int i6) {
        int i7 = 0;
        while (i7 < 8) {
            this.f6464e[i7].setSelected(i7 == i6);
            i7++;
        }
    }
}
