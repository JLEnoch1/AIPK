package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class UaqlB extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6594s;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            UaqlB.this.N0(XUDZFR.class);
        }
    }

    class b extends t.g {
        b(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            c cVar = (c) com.secret.prettyhezi.f.d(str, c.class);
            if (cVar.code == 200) {
                UaqlB.this.T0(cVar.data);
            } else {
                UaqlB.this.x0(cVar);
            }
        }
    }

    static class c extends com.secret.prettyhezi.Server.w {
        public c0[] data;

        c() {
        }
    }

    void T0(c0[] c0VarArr) {
        this.f6594s.removeAllViews();
        if (c0VarArr == null || c0VarArr.length == 0) {
            this.f6594s.addView(g4.d.c(this, 16, -16777216, "暂无夺宝，敬请期待", 17), new LinearLayout.LayoutParams(-1, g4.h.r(200.0f)));
            return;
        }
        for (c0 c0Var : c0VarArr) {
            this.f6594s.addView(new e0(this, c0Var), new LinearLayout.LayoutParams(-1, -2));
            R(this.f6594s, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
        }
    }

    void U0() {
        J0();
        com.secret.prettyhezi.j.q(j.a() + "loot/index/json", j.f6687a.token.token, 3, new b(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f6593r = linearLayoutD0;
        O(linearLayoutD0, "夺宝游戏", "我的夺宝", new a());
        this.f6593r.setBackgroundColor(-1);
        W(this.f6593r, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(this.f6593r);
        this.f6594s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f6594s.setPadding(0, 0, 0, g4.h.r(40.0f));
        this.f6594s.setBackgroundColor(-1);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        U0();
    }
}
