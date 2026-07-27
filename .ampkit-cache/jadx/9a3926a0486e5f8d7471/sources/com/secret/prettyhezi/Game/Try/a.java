package com.secret.prettyhezi.Game.Try;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Game.j;
import com.secret.prettyhezi.Game.m0;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.e;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import g4.h;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f6589a;

    /* JADX INFO: renamed from: com.secret.prettyhezi.Game.Try.a$a, reason: collision with other inner class name */
    class C0081a extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f6591b;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Game.Try.a$a$a, reason: collision with other inner class name */
        class RunnableC0082a implements Runnable {
            RunnableC0082a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0081a.this.f6591b.a(200);
            }
        }

        C0081a(Yclh4J3zF yclh4J3zF, e eVar) {
            this.f6590a = yclh4J3zF;
            this.f6591b = eVar;
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            b bVar = (b) f.d(str, b.class);
            if (bVar.code == 200) {
                m0 m0Var = com.secret.prettyhezi.Game.j.f6687a;
                b.C0083a c0083a = bVar.data;
                m0Var.integral = c0083a.integral;
                d dVar = a.f6589a;
                dVar.integral = c0083a.integral_demo;
                dVar.get_num = c0083a.get_num;
                dVar.spend = c0083a.spend;
                if (this.f6590a.isFinishing() || this.f6590a.isDestroyed()) {
                    return;
                }
                this.f6590a.runOnUiThread(new RunnableC0082a());
            }
        }
    }

    public static class b extends w {
        public C0083a data;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Game.Try.a$b$a, reason: collision with other inner class name */
        public static class C0083a implements Serializable {
            public int get_num;
            public int integral;
            public int integral_demo;
            public int spend;
        }
    }

    public static class c extends w {
        public d data;
    }

    public static class d implements Serializable {
        public int get_num;
        public int integral;
        public int spend;
        public int status;
        public int uid;
        public String username;
    }

    public static void a(Yclh4J3zF yclh4J3zF, e eVar) {
        j.t(com.secret.prettyhezi.Game.j.a() + "demo/auth/integral/json", f.e(new j.b()), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new C0081a(yclh4J3zF, eVar));
    }

    public static TextView b(Yclh4J3zF yclh4J3zF, LinearLayout linearLayout) {
        TextView textViewC = g4.d.c(yclh4J3zF, 16, -1, "数字游戏有奖试玩", 17);
        textViewC.setBackground(h.d(h.b(-16777216, 10.0f), h.b(Color.parseColor("#88000000"), 10.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(200.0f), h.r(50.0f));
        layoutParams.topMargin = h.r(20.0f);
        layoutParams.bottomMargin = h.r(10.0f);
        linearLayout.addView(textViewC, layoutParams);
        return textViewC;
    }
}
