package com.secret.prettyhezi.share;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.Server.o;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class FDl9tX extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f8929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f8930s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f8931t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f8932u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f8933v = 0;

    class a extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8934b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f8934b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            o oVarC = com.secret.prettyhezi.f.c(str, k.class);
            if (oVarC.code != 200) {
                f(oVarC.err);
                return;
            }
            n[] nVarArr = oVarC.data.items;
            if (nVarArr != null && nVarArr.length > 0) {
                for (n nVar : nVarArr) {
                    k kVar = (k) nVar;
                    kVar.type = this.f8934b;
                    kVar.value = Math.abs(kVar.value);
                    kVar.contribution = Math.abs(kVar.contribution);
                }
            }
            FDl9tX fDl9tX = FDl9tX.this;
            int i6 = this.f8934b;
            fDl9tX.U0(i6, i6 == 1 ? fDl9tX.f8931t : fDl9tX.f8932u, oVarC.data.items);
        }
    }

    void T0(int i6) {
        com.secret.prettyhezi.j.o(v.f7323a + "user/order/json?id=" + i6, true, new a(this, i6));
    }

    void U0(int i6, LinearLayout linearLayout, n[] nVarArr) {
        linearLayout.removeAllViews();
        linearLayout.setVisibility(0);
        if (this.f8933v == 0) {
            TextView textViewC = g4.d.c(this, 16, -16777216, i6 == 1 ? "热门内容权限兑换" : "精华上传内容权限兑换", 17);
            textViewC.setPadding(0, g4.h.r(5.0f), 0, g4.h.r(5.0f));
            linearLayout.addView(textViewC, new LinearLayout.LayoutParams(-1, -2));
        }
        TextView textViewC2 = g4.d.c(this, 16, -16777216, i6 == 1 ? "查看采集量达到999的图片+短视频+影视+小说" : "免解锁观看解锁量达到999的上传内容", 17);
        textViewC2.setPadding(0, g4.h.r(5.0f), 0, g4.h.r(10.0f));
        linearLayout.addView(textViewC2, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC3 = g4.d.c(this, 16, -65536, i6 == 1 ? "注：此权限不包含上传区内容" : "注：此权限不包含采集量达到999的图片，短视频，影视，小说等非上传区内容。", 17);
        textViewC3.setPadding(0, g4.h.r(5.0f), 0, g4.h.r(10.0f));
        linearLayout.addView(textViewC3, new LinearLayout.LayoutParams(-1, -2));
        if (nVarArr == null || nVarArr.length <= 0) {
            return;
        }
        for (n nVar : nVarArr) {
            l lVar = new l(this);
            lVar.b(nVar);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = g4.h.r(6.0f);
            linearLayout.addView(lVar, layoutParams);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f8933v = extras.getLong("id");
        }
        long j6 = this.f8933v;
        if (j6 == 1) {
            T0(1);
            str = "热门内容权限兑换";
        } else if (j6 == 2) {
            T0(2);
            str = "精华上传内容权限兑换";
        } else {
            this.f8933v = 0L;
            T0(1);
            T0(2);
            str = "权限兑换";
        }
        LinearLayout linearLayoutD0 = D0();
        this.f8929r = linearLayoutD0;
        linearLayoutD0.setGravity(1);
        N(this.f8929r, str);
        LinearLayout linearLayoutE = e(this.f8929r);
        this.f8930s = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(6.0f), g4.h.r(10.0f), g4.h.r(6.0f), g4.h.r(10.0f));
        this.f8930s.setGravity(1);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f8931t = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = g4.h.r(10.0f);
        this.f8930s.addView(this.f8931t, layoutParams);
        this.f8931t.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.f8932u = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f8930s.addView(this.f8932u, new LinearLayout.LayoutParams(-1, -2));
        this.f8932u.setVisibility(8);
    }
}
