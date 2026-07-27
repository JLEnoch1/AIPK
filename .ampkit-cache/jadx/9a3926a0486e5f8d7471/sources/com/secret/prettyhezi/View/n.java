package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class n extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView[] f8082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f8084d;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8085d;

        a(int i6) {
            this.f8085d = i6;
        }

        @Override // g4.e
        public void a(View view) {
            n.this.setCurrentTab(this.f8085d);
        }
    }

    public interface b {
        void a(int i6);

        void b(int i6);
    }

    public n(Yclh4J3zF yclh4J3zF, b bVar) {
        super(yclh4J3zF);
        this.f8084d = bVar;
        this.f8083c = -1;
        setOrientation(0);
        setBackgroundColor(Color.parseColor("#f0f0f0"));
        setPadding(0, 0, 0, 0);
    }

    void a(Yclh4J3zF yclh4J3zF, String[] strArr, int i6) {
        this.f8082b = new TextView[strArr.length];
        for (int i7 = 0; i7 < strArr.length; i7++) {
            this.f8082b[i7] = g4.d.c(yclh4J3zF, i6, -16777216, strArr[i7], 17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
            int iR = g4.h.r(1.0f);
            layoutParams.rightMargin = iR;
            layoutParams.leftMargin = iR;
            addView(this.f8082b[i7], layoutParams);
            int color = Color.parseColor("#c0c0c0");
            this.f8082b[i7].setBackground(g4.h.i(Color.parseColor("#e0e0e0"), color, color));
            this.f8082b[i7].setOnClickListener(new a(i7));
        }
    }

    public void setCurrentTab(int i6) {
        if (this.f8083c == i6) {
            this.f8084d.b(i6);
            return;
        }
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.f8082b;
            if (i7 >= textViewArr.length) {
                this.f8083c = i6;
                this.f8084d.a(i6);
                return;
            } else {
                textViewArr[i7].setSelected(i7 == i6);
                i7++;
            }
        }
    }

    public n(Yclh4J3zF yclh4J3zF, int[] iArr, b bVar) {
        this(yclh4J3zF, bVar);
        String[] strArr = new String[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            strArr[i6] = yclh4J3zF.t0(iArr[i6]);
        }
        a(yclh4J3zF, strArr, 16);
    }

    public n(Yclh4J3zF yclh4J3zF, String[] strArr, int i6, b bVar) {
        this(yclh4J3zF, bVar);
        a(yclh4J3zF, strArr, i6);
    }

    public n(Yclh4J3zF yclh4J3zF, String[] strArr, b bVar) {
        this(yclh4J3zF, bVar);
        a(yclh4J3zF, strArr, 16);
    }
}
