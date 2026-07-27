package com.secret.prettyhezi.Game.Number;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import e4.c;
import java.util.ArrayList;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class e extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f6416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f6417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView[] f6418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    e4.c f6419e;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.e f6420b;

        a(com.secret.prettyhezi.e eVar) {
            this.f6420b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            view.setSelected(!view.isSelected());
            this.f6420b.a(0);
        }
    }

    public e(GFccD2FL gFccD2FL, String str, int i6, com.secret.prettyhezi.e eVar) {
        super(gFccD2FL);
        int i7 = 0;
        setOrientation(0);
        int i8 = -1;
        setBackgroundColor(-1);
        setPadding(g4.h.r(12.0f), 0, 0, g4.h.r(12.0f));
        LinearLayout linearLayout = new LinearLayout(gFccD2FL);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(72.0f), -1);
        addView(linearLayout, layoutParams);
        TextView textViewC = g4.d.c(gFccD2FL, 12, -16777216, str, 17);
        this.f6416b = textViewC;
        textViewC.setBackground(g4.h.b(Color.parseColor("#dddddd"), 5.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g4.h.r(26.0f));
        layoutParams2.topMargin = g4.h.r(13.0f);
        linearLayout.addView(this.f6416b, layoutParams2);
        TextView textViewC2 = g4.d.c(gFccD2FL, 18, -65536, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f6417c = textViewC2;
        textViewC2.setBackground(g4.h.c(-1, 5.0f, -65536, 1.0f));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, g4.h.r(26.0f));
        layoutParams3.topMargin = g4.h.r(18.0f);
        linearLayout.addView(this.f6417c, layoutParams3);
        this.f6417c.setVisibility(8);
        e4.c cVar = new e4.c(gFccD2FL);
        this.f6419e = cVar;
        addView(cVar, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.f6418d = new TextView[i6];
        int iR = g4.h.r(36.0f);
        int iR2 = (gFccD2FL.o().x - g4.h.r(24.0f)) - layoutParams.width;
        int iR3 = iR2 / (g4.h.r(6.0f) + iR);
        int i9 = ((i6 + iR3) - 1) / iR3;
        int i10 = ((i6 + i9) - 1) / i9;
        int i11 = (iR2 - (i10 * iR)) / (i10 + 1);
        while (i7 < i6) {
            this.f6418d[i7] = g4.d.c(gFccD2FL, 16, -16777216, HttpUrl.FRAGMENT_ENCODE_SET + i7, 17);
            this.f6418d[i7].setTextColor(g4.h.p(-16777216, i8, i8));
            this.f6418d[i7].setBackground(g4.h.h(g4.h.c(Color.parseColor("#cccccc"), 18.0f, Color.parseColor("#aaaaaa"), 1.0f), g4.h.b(-65536, 18.0f), g4.h.b(-65536, 18.0f)));
            this.f6418d[i7].setOnClickListener(new a(eVar));
            c.a aVar = new c.a(iR, iR);
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = i11;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = g4.h.r(8.0f);
            this.f6419e.addView(this.f6418d[i7], aVar);
            i7++;
            i8 = -1;
        }
    }

    public void a() {
        int i6 = 0;
        while (true) {
            TextView[] textViewArr = this.f6418d;
            if (i6 >= textViewArr.length) {
                return;
            }
            textViewArr[i6].setSelected(false);
            i6++;
        }
    }

    public ArrayList b() {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (true) {
            TextView[] textViewArr = this.f6418d;
            if (i6 >= textViewArr.length) {
                return arrayList;
            }
            if (textViewArr[i6].isSelected()) {
                arrayList.add(Integer.valueOf(i6));
            }
            i6++;
        }
    }

    void c(int i6) {
        this.f6418d[i6].setSelected(true);
        g4.h.j().f(this.f6418d[i6], 0.8f);
    }

    void d(String str) {
        this.f6417c.setText(str);
        this.f6417c.setVisibility(0);
        g4.h.j().f(this.f6417c, 0.8f);
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        int i6 = 0;
        while (true) {
            TextView[] textViewArr = this.f6418d;
            if (i6 >= textViewArr.length) {
                return;
            }
            textViewArr[i6].setEnabled(z5);
            i6++;
        }
    }
}
