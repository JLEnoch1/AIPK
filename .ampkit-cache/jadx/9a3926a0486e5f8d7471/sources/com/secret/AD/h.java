package com.secret.AD;

import android.graphics.Color;
import android.graphics.Point;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.OuiCrGxF;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Yclh4J3zF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class h extends com.secret.AD.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static boolean f6045i = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f6046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f6047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Runnable f6048h;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            h hVar = h.this;
            hVar.f6047g = 0;
            hVar.h();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f();
        }
    }

    public h(Yclh4J3zF yclh4J3zF, Runnable runnable) {
        super(yclh4J3zF);
        this.f6047g = 6;
        f6045i = true;
        this.f6048h = runnable;
        ArrayList arrayListA = c.a(1);
        if (arrayListA.size() == 0) {
            setVisibility(8);
            return;
        }
        int iD = g4.f.a().d("splashADIndex", 0);
        c((g.a) arrayListA.get(iD % arrayListA.size()));
        int i6 = iD + 1;
        g4.f.a().o("splashADIndex", i6 < arrayListA.size() * 10 ? i6 : 0);
        TextView textViewC = g4.d.c(yclh4J3zF, 14, -1, "5 跳过", 17);
        this.f6046f = textViewC;
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#3f000000"), 20.0f), g4.h.b(Color.parseColor("#6f000000"), 20.0f)));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(40.0f));
        layoutParams.topMargin = g4.h.r(20.0f);
        layoutParams.rightMargin = g4.h.r(20.0f);
        layoutParams.addRule(11, -1);
        addView(this.f6046f, layoutParams);
        f();
        this.f6046f.setOnClickListener(new a());
    }

    public static boolean i() {
        return (f6045i || g4.f.a().f().isEmpty()) ? false : true;
    }

    @Override // com.secret.AD.a
    public RelativeLayout.LayoutParams a() {
        Point pointO = this.f6020b.o();
        return new RelativeLayout.LayoutParams(pointO.x, pointO.y);
    }

    public void f() {
        if (!((OuiCrGxF) this.f6020b).f6966r) {
            this.f6047g--;
        }
        int i6 = this.f6047g;
        if (i6 <= 0) {
            if (i6 == 0) {
                h();
                return;
            }
            return;
        }
        this.f6046f.setVisibility(i6 >= 4 ? 8 : 0);
        this.f6046f.setText(this.f6047g + " 跳过");
        postDelayed(new b(), 1000L);
    }

    public boolean g() {
        return this.f6021c == null || this.f6047g <= 0;
    }

    void h() {
        this.f6048h.run();
    }
}
