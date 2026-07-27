package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.umeng.analytics.pro.cj;
import defpackage.h60;
import defpackage.p54;
import defpackage.wu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class l extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.ui.a f10118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f10119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<h60> f10120c;
    private wu d;
    private float e;
    private int f;
    private float g;

    class a extends WebView {
        a(l lVar, Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10121a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f10121a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10121a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10121a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(Context context) {
        this(context, null);
    }

    private static int a(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String b(@Nullable Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = b.f10121a[alignment.ordinal()];
        return i != 1 ? i != 2 ? "center" : cj.s : cj.r;
    }

    private static String c(wu wuVar) {
        int i = wuVar.d;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unset" : p54.C("-0.05em -0.05em 0.15em %s", c.b(wuVar.e)) : p54.C("0.06em 0.08em 0.15em %s", c.b(wuVar.e)) : p54.C("0.1em 0.12em 0.15em %s", c.b(wuVar.e)) : p54.C("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", c.b(wuVar.e));
    }

    private String d(int i, float f) {
        float fH = j.h(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fH == -3.4028235E38f ? "unset" : p54.C("%.2fpx", Float.valueOf(fH / getContext().getResources().getDisplayMetrics().density));
    }

    private static String e(int i) {
        return i != 1 ? i != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    private static String g(h60 h60Var) {
        float f = h60Var.q;
        if (f == 0.0f) {
            return "";
        }
        int i = h60Var.p;
        return p54.C("%s(%.2fdeg)", (i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void h() {
        /*
            Method dump skipped, instruction units count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.l.h():void");
    }

    public void f() {
        this.f10119b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.f10120c.isEmpty()) {
            return;
        }
        h();
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void update(List<h60> list, wu wuVar, float f, int i, float f2) {
        this.d = wuVar;
        this.e = f;
        this.f = i;
        this.g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            h60 h60Var = list.get(i2);
            if (h60Var.d != null) {
                arrayList.add(h60Var);
            } else {
                arrayList2.add(h60Var);
            }
        }
        if (!this.f10120c.isEmpty() || !arrayList2.isEmpty()) {
            this.f10120c = arrayList2;
            h();
        }
        this.f10118a.update(arrayList, wuVar, f, i, f2);
        invalidate();
    }

    public l(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10120c = Collections.emptyList();
        this.d = wu.g;
        this.e = 0.0533f;
        this.f = 0;
        this.g = 0.08f;
        com.google.android.exoplayer2.ui.a aVar = new com.google.android.exoplayer2.ui.a(context, attributeSet);
        this.f10118a = aVar;
        a aVar2 = new a(this, context, attributeSet);
        this.f10119b = aVar2;
        aVar2.setBackgroundColor(0);
        addView(aVar);
        addView(aVar2);
    }
}
