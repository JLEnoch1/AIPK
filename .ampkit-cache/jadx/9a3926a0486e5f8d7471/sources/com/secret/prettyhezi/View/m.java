package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.graphics.Point;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class m extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f8078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f8079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Yclh4J3zF f8080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f8081g;

    public m(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        this.f8079e = g4.h.r(8.0f);
        this.f8080f = yclh4J3zF;
        this.f8081g = i6;
        setBackgroundColor(Color.parseColor("#f0f0f0"));
        setPadding(0, 0, 0, this.f8079e);
        Point pointO = yclh4J3zF.o();
        float f6 = yclh4J3zF.getResources().getDisplayMetrics().density;
        int i7 = pointO.x;
        float f7 = i7 / f6;
        this.f8077c = 2;
        if (f7 > 600.0f) {
            this.f8077c = 3;
        }
        int i8 = this.f8077c;
        this.f8076b = (i7 - ((i8 + 1) * this.f8079e)) / i8;
        this.f8078d = new int[i8];
    }

    public void a(Object obj) {
        u uVarB = b(this.f8080f, obj, this.f8076b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f8076b, uVarB.getItemHeight());
        int i6 = 0;
        for (int i7 = 1; i7 < this.f8077c; i7++) {
            int[] iArr = this.f8078d;
            if (iArr[i7] < iArr[i6]) {
                i6 = i7;
            }
        }
        int i8 = this.f8079e;
        layoutParams.leftMargin = ((i6 + 1) * i8) + (this.f8076b * i6);
        int[] iArr2 = this.f8078d;
        int i9 = iArr2[i6] + i8;
        layoutParams.topMargin = i9;
        iArr2[i6] = i9 + uVarB.f8158b;
        addView(uVarB, layoutParams);
    }

    protected u b(Yclh4J3zF yclh4J3zF, Object obj, int i6) {
        if (this.f8081g != 100) {
            return null;
        }
        e eVar = new e(yclh4J3zF, i6);
        eVar.b((com.secret.prettyhezi.Server.d) obj);
        eVar.s();
        return eVar;
    }

    public void c() {
        int i6 = 0;
        for (int i7 = 1; i7 < this.f8077c; i7++) {
            int[] iArr = this.f8078d;
            if (iArr[i7] > iArr[i6]) {
                i6 = i7;
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f8078d[i6] + this.f8079e;
        setLayoutParams(layoutParams);
    }
}
