package com.secret.prettyhezi.Upload;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class g extends HorizontalScrollView {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static int f7584l = g4.h.r(50.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l[][] f7585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f7586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f7587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f7588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Yclh4J3zF f7589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LinearLayout f7590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f7591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f7592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f7593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f7594k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.c();
        }
    }

    class b extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7596b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f7596b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            m mVar = (m) com.secret.prettyhezi.f.d(str, m.class);
            if (mVar.code != 200) {
                f(mVar.err);
                return;
            }
            g gVar = g.this;
            l[][] lVarArr = gVar.f7585b;
            int i6 = this.f7596b;
            lVarArr[i6] = mVar.data.items;
            if (i6 == gVar.f7591h) {
                gVar.e();
            }
        }
    }

    class c extends LinearLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f7598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f7599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f7600d;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g f7602d;

            a(g gVar) {
                this.f7602d = gVar;
            }

            @Override // g4.e
            public void a(View view) {
                if (c.this.isSelected()) {
                    return;
                }
                c cVar = c.this;
                g gVar = g.this;
                gVar.f7588e = cVar.f7600d;
                gVar.f7587d.setSelected(false);
                c.this.setSelected(true);
                c cVar2 = c.this;
                g gVar2 = g.this;
                gVar2.f7587d = cVar2;
                gVar2.f7586c.b(cVar2.f7600d);
            }
        }

        public c(Context context, long j6, String str, int i6) {
            super(context);
            this.f7600d = j6;
            setOrientation(1);
            setGravity(17);
            setBackground(g4.h.i(0, -256, -256));
            TextView textViewC = g4.d.c(context, str.length() > 5 ? 12 : str.length() > 4 ? 13 : 14, -16777216, str, 17);
            this.f7598b = textViewC;
            textViewC.setSingleLine(true);
            this.f7599c = g4.d.c(context, 12, Color.parseColor("#333333"), HttpUrl.FRAGMENT_ENCODE_SET + i6, 1);
            addView(this.f7598b, new LinearLayout.LayoutParams(-2, g4.h.r(18.0f)));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = g4.h.r(1.0f);
            addView(this.f7599c, layoutParams);
            this.f7598b.setTextColor(g4.h.p(-16777216, -65536, -65536));
            this.f7599c.setTextColor(g4.h.p(Color.parseColor("#333333"), -65536, -65536));
            setSelected(this.f7600d == g.this.f7588e);
            if (this.f7600d == g.this.f7588e) {
                g.this.f7587d = this;
            }
            setOnClickListener(new a(g.this));
        }
    }

    public interface d {
        void a(int i6, int i7);

        void b(long j6);
    }

    public g(Yclh4J3zF yclh4J3zF, d dVar) {
        super(yclh4J3zF);
        this.f7587d = null;
        this.f7591h = 0;
        this.f7593j = 0;
        this.f7594k = 0;
        this.f7585b = new l[8][];
        this.f7586c = dVar;
        this.f7589f = yclh4J3zF;
        setHorizontalScrollBarEnabled(false);
        setBackgroundColor(Color.parseColor("#f0e0e000"));
        LinearLayout linearLayout = new LinearLayout(this.f7589f);
        this.f7590g = linearLayout;
        linearLayout.setOrientation(0);
        this.f7590g.setPadding(0, 0, f7584l, 0);
        addView(this.f7590g, new FrameLayout.LayoutParams(-2, -1));
    }

    public void a(int i6, boolean z5, long j6) {
        this.f7592i = z5;
        if (this.f7591h != i6) {
            this.f7591h = i6;
            this.f7588e = j6;
            b(i6);
            e();
            return;
        }
        if (j6 != this.f7588e) {
            c cVar = this.f7587d;
            int i7 = 0;
            if (cVar != null) {
                cVar.setSelected(false);
            }
            while (true) {
                if (i7 >= this.f7590g.getChildCount()) {
                    break;
                }
                c cVar2 = (c) this.f7590g.getChildAt(i7);
                if (cVar2.f7600d == j6) {
                    cVar2.setSelected(true);
                    this.f7587d = cVar2;
                    break;
                }
                i7++;
            }
            c();
        }
        this.f7588e = j6;
        d();
    }

    void b(int i6) {
        com.secret.prettyhezi.j.o(v.f7323a + com.secret.prettyhezi.g.b(i6) + "/node/json", true, new b(this.f7589f, i6));
    }

    void c() {
        int iMax;
        if (this.f7587d == null || getVisibility() != 0) {
            return;
        }
        int right = this.f7587d.getRight();
        int left = this.f7587d.getLeft();
        int scrollX = getScrollX();
        int width = getWidth() - f7584l;
        if (left < scrollX) {
            iMax = Math.max(0, left - this.f7587d.getWidth());
        } else if (right <= scrollX + width) {
            return;
        } else {
            iMax = right - width;
        }
        scrollTo(iMax, 0);
    }

    void d() {
        if (this.f7590g.getChildCount() == 0) {
            return;
        }
        l[] lVarArr = this.f7585b[this.f7591h];
        int i6 = 0;
        TextView textView = ((c) this.f7590g.getChildAt(0)).f7599c;
        StringBuilder sb = new StringBuilder();
        sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
        sb.append(this.f7592i ? this.f7593j : this.f7594k);
        textView.setText(sb.toString());
        while (i6 < lVarArr.length) {
            int i7 = this.f7592i ? lVarArr[i6].total_hot : lVarArr[i6].total_normal;
            i6++;
            ((c) this.f7590g.getChildAt(i6)).f7599c.setText(HttpUrl.FRAGMENT_ENCODE_SET + i7);
        }
    }

    void e() {
        this.f7590g.removeAllViews();
        this.f7587d = null;
        l[] lVarArr = this.f7585b[this.f7591h];
        if (lVarArr == null) {
            return;
        }
        boolean z5 = false;
        int length = 3;
        for (l lVar : lVarArr) {
            if (lVar.name.length() > length) {
                length = lVar.name.length();
            }
            if (lVar.id == this.f7588e) {
                z5 = true;
            }
        }
        if (!z5) {
            this.f7588e = -1L;
        }
        int iR = g4.h.r(length > 3 ? 72.0f : 54.0f);
        int length2 = (this.f7589f.o().x - f7584l) / (lVarArr.length + 1);
        if (length2 > iR) {
            iR = length2;
        }
        this.f7593j = 0;
        this.f7594k = 0;
        for (int i6 = 0; i6 < lVarArr.length; i6++) {
            int i7 = this.f7593j;
            l lVar2 = lVarArr[i6];
            int i8 = lVar2.total_hot;
            this.f7593j = i7 + i8;
            int i9 = this.f7594k;
            int i10 = lVar2.total_normal;
            this.f7594k = i9 + i10;
            int i11 = this.f7592i ? i8 : i10;
            Yclh4J3zF yclh4J3zF = this.f7589f;
            l lVar3 = lVarArr[i6];
            this.f7590g.addView(new c(yclh4J3zF, lVar3.id, lVar3.name, i11), new LinearLayout.LayoutParams(iR, -1));
        }
        this.f7586c.a(this.f7594k, this.f7593j);
        this.f7590g.addView(new c(this.f7589f, -1L, "全部", this.f7592i ? this.f7593j : this.f7594k), 0, new LinearLayout.LayoutParams(iR, -1));
        postDelayed(new a(), 200L);
    }
}
