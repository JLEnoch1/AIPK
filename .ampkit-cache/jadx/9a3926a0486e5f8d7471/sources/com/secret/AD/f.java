package com.secret.AD;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Game.QYcbE;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class f extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f6039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f6040c;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6041d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f6041d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f6041d.N0(QYcbE.class);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.this.f6039b.isDestroyed() || f.this.f6039b.isFinishing()) {
                return;
            }
            if (f.this.f6039b == g4.h.j() && f.this.getVisibility() == 0) {
                f.this.a();
            }
            f.this.b();
        }
    }

    public f(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f6039b = yclh4J3zF;
        TextView textViewC = g4.d.c(yclh4J3zF, 18, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f6040c = textViewC;
        textViewC.setBackgroundColor(Color.parseColor("#ff0000"));
        this.f6040c.setPadding(g4.h.r(20.0f), 0, g4.h.r(20.0f), 0);
        addView(this.f6040c, new RelativeLayout.LayoutParams(-1, -1));
        setOnClickListener(new a(yclh4J3zF));
        a();
        b();
    }

    void a() {
        com.secret.prettyhezi.Game.e eVarB = com.secret.prettyhezi.Game.c.b();
        if (eVarB == null) {
            return;
        }
        this.f6040c.setText("恭喜 " + eVarB.nickname + "\n" + eVarB.bonus);
        this.f6039b.f(this.f6040c, 1.3f);
    }

    void b() {
        postDelayed(new b(), 3000L);
    }
}
