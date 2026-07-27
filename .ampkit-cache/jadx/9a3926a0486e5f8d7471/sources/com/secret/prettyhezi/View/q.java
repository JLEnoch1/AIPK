package com.secret.prettyhezi.View;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class q extends LinearLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int[] f8097m = {-300, -100, -30, -10, 0, 10, 30, 100, 300};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int[] f8098n = {-50, -20, -10, -5, 0, 5, 10, 20, 50};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int[] f8099o = {-20, -10, -5, -3, 0, 3, 5, 10, 20};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f8100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    t f8101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f8103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f8104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView[] f8105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f8106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    com.secret.prettyhezi.controls.u f8107i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    View f8108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.secret.prettyhezi.controls.u f8109k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    LinearLayout f8110l;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8111d;

        a(int i6) {
            this.f8111d = i6;
        }

        @Override // g4.e
        public void a(View view) {
            q qVar = q.this;
            t tVar = qVar.f8101c;
            if (tVar != null) {
                tVar.o(qVar.f8103e + this.f8111d);
            }
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            t tVar = q.this.f8101c;
            if (tVar != null) {
                tVar.o(1);
            }
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            q qVar = q.this;
            t tVar = qVar.f8101c;
            if (tVar != null) {
                tVar.o(qVar.f8102d);
            }
        }
    }

    public q(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8101c = null;
        this.f8102d = 0;
        this.f8103e = 1;
        this.f8104f = null;
        this.f8105g = new TextView[9];
        this.f8100b = yclh4J3zF;
        setBackgroundColor(Color.parseColor("#99ffffff"));
        setOrientation(1);
        setOnClickListener(new b());
        this.f8104f = f8097m;
        this.f8106h = new View(yclh4J3zF);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(yclh4J3zF.getResources(), R.drawable.ic_bottom);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapDecodeResource);
        x.b.o(bitmapDrawable, g4.h.q(-16777216, -16777216, -16777216, -7829368));
        this.f8106h.setBackground(bitmapDrawable);
        this.f8106h.setRotation(180.0f);
        com.secret.prettyhezi.controls.u uVarA = com.secret.prettyhezi.controls.u.a(this.f8106h, 32, 32);
        this.f8107i = uVarA;
        uVarA.setBackground(g4.h.f(0, Color.parseColor("#ccffffff")));
        this.f8108j = new View(yclh4J3zF);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(bitmapDecodeResource);
        x.b.o(bitmapDrawable2, g4.h.q(-16777216, -16777216, -16777216, -7829368));
        this.f8108j.setBackground(bitmapDrawable2);
        com.secret.prettyhezi.controls.u uVarA2 = com.secret.prettyhezi.controls.u.a(this.f8108j, 32, 32);
        this.f8109k = uVarA2;
        uVarA2.setBackground(g4.h.f(0, Color.parseColor("#ccffffff")));
        addView(this.f8107i, new LinearLayout.LayoutParams(-1, g4.h.r(46.0f)));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        this.f8110l = linearLayout;
        linearLayout.setOrientation(1);
        this.f8110l.setGravity(17);
        int i6 = 0;
        while (true) {
            int[] iArr = this.f8104f;
            if (i6 >= iArr.length) {
                addView(this.f8110l, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                addView(this.f8109k, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
                this.f8107i.setOnClickListener(new c());
                this.f8109k.setOnClickListener(new d());
                return;
            }
            this.f8105g[i6] = d(iArr[i6]);
            i6++;
        }
    }

    public static TextView e(Yclh4J3zF yclh4J3zF) {
        TextView textViewB = g4.d.b(yclh4J3zF, 18.0f, Color.parseColor("#cc000000"), yclh4J3zF.t0(R.string.Random));
        textViewB.getPaint().setFakeBoldText(true);
        textViewB.setBackground(g4.h.f(Color.parseColor("#99ffffff"), Color.parseColor("#ccffffff")));
        textViewB.setGravity(17);
        return textViewB;
    }

    public void a(int i6) {
        this.f8103e = i6;
        this.f8105g[4].setText(this.f8100b.t0(R.string.IndexP) + this.f8103e);
        boolean z5 = i6 > 1;
        this.f8106h.setEnabled(z5);
        this.f8107i.setEnabled(z5);
        boolean z6 = i6 < this.f8102d;
        this.f8108j.setEnabled(z6);
        this.f8109k.setEnabled(z6);
        int i7 = 0;
        while (true) {
            int[] iArr = this.f8104f;
            if (i7 >= iArr.length) {
                return;
            }
            int i8 = iArr[i7] + i6;
            this.f8105g[i7].setEnabled(i8 >= 1 && i8 <= this.f8102d);
            i7++;
        }
    }

    public void b(t tVar) {
        this.f8101c = tVar;
    }

    public void c(int i6) {
        if (i6 < 5) {
            setVisibility(8);
        }
        this.f8102d = i6;
        int[] iArr = i6 > 200 ? f8097m : i6 > 50 ? f8098n : f8099o;
        if (iArr == this.f8104f) {
            return;
        }
        this.f8110l.removeAllViews();
        this.f8104f = iArr;
        int i7 = 0;
        while (true) {
            int[] iArr2 = this.f8104f;
            if (i7 >= iArr2.length) {
                return;
            }
            this.f8105g[i7] = d(iArr2[i7]);
            i7++;
        }
    }

    TextView d(int i6) {
        Context context = getContext();
        StringBuilder sb = new StringBuilder();
        sb.append(i6 > 0 ? k5.d.ANY_NON_NULL_MARKER : HttpUrl.FRAGMENT_ENCODE_SET);
        sb.append(i6);
        TextView textViewC = g4.d.c(context, 16, -16777216, sb.toString(), 17);
        textViewC.setTextColor(g4.h.q(-16777216, -16777216, -16777216, -7829368));
        this.f8110l.addView(textViewC, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        if (i6 != 0) {
            textViewC.setBackground(g4.h.g(0, Color.parseColor("#ccffffff"), 0));
            textViewC.setOnClickListener(new a(i6));
        } else {
            textViewC.setBackgroundColor(Color.parseColor("#33ffff00"));
        }
        return textViewC;
    }
}
