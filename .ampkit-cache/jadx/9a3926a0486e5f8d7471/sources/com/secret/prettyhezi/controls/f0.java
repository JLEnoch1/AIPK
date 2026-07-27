package com.secret.prettyhezi.controls;

import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class f0 extends TextView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Yclh4J3zF f8444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.secret.prettyhezi.e f8445d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f0.this.getParent() == null || f0.this.f8444c.isFinishing() || f0.this.f8444c.isDestroyed()) {
                return;
            }
            f0 f0Var = f0.this;
            int i6 = f0Var.f8443b;
            if (i6 > 0) {
                f0Var.f8443b = i6 - 1;
            }
            f0Var.b();
            f0 f0Var2 = f0.this;
            if (f0Var2.f8443b > 0) {
                f0Var2.a();
                return;
            }
            com.secret.prettyhezi.e eVar = f0Var2.f8445d;
            if (eVar != null) {
                eVar.a(0);
            }
        }
    }

    public f0(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        this.f8445d = null;
        this.f8444c = yclh4J3zF;
        this.f8443b = i6 < 0 ? 0 : i6;
        setTextSize(18.0f);
        setTextColor(-1);
        setGravity(17);
        setTypeface(null, 1);
        setBackground(g4.h.c(-16777216, 5.0f, -65536, 1.0f));
        b();
        a();
    }

    void a() {
        postDelayed(new a(), 1000L);
    }

    void b() {
        int i6 = this.f8443b;
        setText(String.format("%02d:%02d", Integer.valueOf(i6 / 60), Integer.valueOf(i6 % 60)));
    }
}
