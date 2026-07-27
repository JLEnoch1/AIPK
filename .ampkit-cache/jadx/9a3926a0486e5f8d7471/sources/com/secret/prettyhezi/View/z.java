package com.secret.prettyhezi.View;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class z extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f8195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String[] f8197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f8198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b[] f8199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    a f8200g;

    public interface a {
        void a();

        void b(int i6, boolean z5);
    }

    class b extends a0 {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f8201k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f8202l;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z f8204d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f8205e;

            a(z zVar, int i6) {
                this.f8204d = zVar;
                this.f8205e = i6;
            }

            @Override // g4.e
            public void a(View view) {
                b bVar;
                a aVar;
                int i6;
                b bVar2 = b.this;
                if (!bVar2.f7969f) {
                    int i7 = this.f8205e;
                    if (i7 > 0) {
                        z zVar = z.this;
                        bVar2.g(zVar.c(zVar.f8198e[i7]));
                    }
                    z.this.e(this.f8205e);
                    bVar = b.this;
                    z zVar2 = z.this;
                    aVar = zVar2.f8200g;
                    i6 = zVar2.f8198e[this.f8205e];
                } else {
                    if (this.f8205e <= 0) {
                        z.this.f8200g.a();
                        return;
                    }
                    bVar2.g(!bVar2.f8202l);
                    bVar = b.this;
                    z zVar3 = z.this;
                    aVar = zVar3.f8200g;
                    i6 = zVar3.f8198e[this.f8205e];
                }
                aVar.b(i6, bVar.f8202l);
            }
        }

        public b(int i6) {
            super(z.this.f8195b, z.this.f8197d[i6]);
            this.f8202l = false;
            this.f8201k = i6;
            setOnClickListener(new a(z.this, i6));
        }

        @Override // com.secret.prettyhezi.View.a0
        public void b(boolean z5) {
            super.b(z5);
            if (z5) {
                return;
            }
            e(HttpUrl.FRAGMENT_ENCODE_SET);
            this.f7965b.setText(z.this.f8197d[this.f8201k]);
        }

        public void g(boolean z5) {
            this.f8202l = z5;
            TextView textView = this.f7965b;
            StringBuilder sb = new StringBuilder();
            sb.append(z.this.f8197d[this.f8201k]);
            sb.append(z5 ? "↓" : "↑");
            textView.setText(sb.toString());
        }
    }

    public z(ZIgnJ zIgnJ, int i6) {
        super(zIgnJ);
        this.f8195b = zIgnJ;
        this.f8196c = i6;
        this.f8198e = new int[]{0, 1, 7, 30, 100};
        this.f8197d = new String[]{zIgnJ.t0(R.string.Newest), zIgnJ.t0(R.string.TodayHottest), zIgnJ.t0(R.string.WeekHottest), zIgnJ.t0(R.string.MonthHottest), zIgnJ.t0(R.string.Hottest)};
        setOrientation(0);
        setGravity(1);
        this.f8199f = new b[this.f8198e.length];
        boolean z5 = zIgnJ.o().x > g4.h.r(500.0f);
        for (int i7 = 0; i7 < this.f8198e.length; i7++) {
            this.f8199f[i7] = new b(i7);
            addView(this.f8199f[i7], z5 ? new LinearLayout.LayoutParams(g4.h.r(80.0f), -1) : new LinearLayout.LayoutParams(0, -1, 1.0f));
        }
    }

    public void a(String str) {
        int i6 = 0;
        while (true) {
            b[] bVarArr = this.f8199f;
            if (i6 >= bVarArr.length) {
                return;
            }
            b bVar = bVarArr[i6];
            if (bVar.f7969f) {
                bVar.e(str);
            }
            i6++;
        }
    }

    public void b(int i6, boolean z5) {
        e(i6);
        if (i6 > 0) {
            this.f8199f[i6].g(z5);
        }
    }

    boolean c(int i6) {
        return true;
    }

    public int d(int i6) {
        return this.f8198e[i6];
    }

    void e(int i6) {
        int i7 = 0;
        while (true) {
            b[] bVarArr = this.f8199f;
            if (i7 >= bVarArr.length) {
                return;
            }
            bVarArr[i7].b(i7 == i6);
            i7++;
        }
    }

    public void setListener(a aVar) {
        this.f8200g = aVar;
    }
}
