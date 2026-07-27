package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.secret.AD.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f6644f;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6645d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f6645d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f6645d.N0(QYcbE.class);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.secret.AD.a) d.this).f6020b.isDestroyed() || ((com.secret.AD.a) d.this).f6020b.isFinishing()) {
                return;
            }
            if (((com.secret.AD.a) d.this).f6020b == g4.h.j() && d.this.getVisibility() == 0) {
                d.this.k();
            }
            if (((com.secret.AD.a) d.this).f6023e) {
                return;
            }
            d.this.l();
        }
    }

    public d(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        TextView textViewC = g4.d.c(yclh4J3zF, 18, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f6644f = textViewC;
        textViewC.setBackgroundColor(Color.parseColor("#ff0000"));
        addView(this.f6644f, new RelativeLayout.LayoutParams(-1, -1));
        setOnClickListener(new a(yclh4J3zF));
        k();
        l();
    }

    @Override // com.secret.AD.a
    public RelativeLayout.LayoutParams a() {
        return new RelativeLayout.LayoutParams(-1, f());
    }

    public int f() {
        return g4.h.r(60.0f);
    }

    void k() {
        e eVarB = c.b();
        this.f6644f.setText("恭喜 " + eVarB.nickname + "\n" + eVarB.bonus);
        this.f6020b.f(this.f6644f, 1.3f);
    }

    void l() {
        postDelayed(new b(), 3000L);
    }
}
