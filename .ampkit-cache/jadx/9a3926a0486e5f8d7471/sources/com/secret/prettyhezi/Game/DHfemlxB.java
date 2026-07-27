package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.util.Date;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class DHfemlxB extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f6311r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f6312s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LinearLayout f6313t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinearLayout f6314u;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            u[] uVarArr;
            k kVar = (k) com.secret.prettyhezi.f.d(str, k.class);
            if (kVar.code != 200) {
                DHfemlxB.this.x0(kVar);
                return;
            }
            u[] uVarArr2 = kVar.data;
            if (uVarArr2 == null || uVarArr2.length <= 0) {
                DHfemlxB.this.I("无人下注，采用游戏截止时间");
                return;
            }
            long seconds = 0;
            int i6 = 0;
            while (true) {
                uVarArr = kVar.data;
                if (i6 >= uVarArr.length) {
                    break;
                }
                DHfemlxB.this.U0(uVarArr[i6]);
                seconds += ((long) (new Date(kVar.data[i6].order_time).getSeconds() * 1000)) + (kVar.data[i6].order_time % 1000);
                i6++;
            }
            DHfemlxB dHfemlxB = DHfemlxB.this;
            if (uVarArr.length < 4) {
                long j6 = dHfemlxB.f6312s - seconds;
                LinearLayout linearLayout = new LinearLayout(dHfemlxB);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                DHfemlxB.this.f6314u.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
                TextView textViewC = g4.d.c(dHfemlxB, 12, Color.parseColor("#333333"), "订单数少于4，添加系统随机数:", 5);
                textViewC.setPadding(0, 0, g4.h.r(4.0f), 0);
                linearLayout.addView(textViewC, new LinearLayout.LayoutParams(0, -2, 3.8f));
                linearLayout.addView(g4.d.b(dHfemlxB, 12.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET + j6), new LinearLayout.LayoutParams(0, -2, 1.0f));
                DHfemlxB dHfemlxB2 = DHfemlxB.this;
                dHfemlxB2.R(dHfemlxB2.f6314u, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
            } else {
                long j7 = dHfemlxB.f6312s;
            }
            LinearLayout linearLayout2 = new LinearLayout(dHfemlxB);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            DHfemlxB.this.f6314u.addView(linearLayout2, new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
            TextView textViewC2 = g4.d.c(dHfemlxB, 12, Color.parseColor("#333333"), "总和:", 5);
            textViewC2.setPadding(0, 0, g4.h.r(4.0f), 0);
            linearLayout2.addView(textViewC2, new LinearLayout.LayoutParams(0, -2, 3.8f));
            linearLayout2.addView(g4.d.b(dHfemlxB, 12.0f, -65536, HttpUrl.FRAGMENT_ENCODE_SET + DHfemlxB.this.f6312s), new LinearLayout.LayoutParams(0, -2, 1.0f));
            DHfemlxB dHfemlxB3 = DHfemlxB.this;
            dHfemlxB3.R(dHfemlxB3.f6314u, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#cccccc"));
        linearLayout.setPadding(g4.h.r(10.0f), 0, g4.h.r(10.0f), g4.h.r(0.0f));
        this.f6313t.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(36.0f)));
        TextView textViewB = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "昵称");
        TextView textViewB2 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "游戏类型");
        TextView textViewB3 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "下注时间");
        TextView textViewB4 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "时间值");
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 1.7f));
        linearLayout.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 0.8f));
    }

    void U0(u uVar) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f6314u.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(36.0f)));
        TextView textViewB = g4.d.b(this, 10.0f, Color.parseColor("#333333"), uVar.nickname);
        TextView textViewB2 = g4.d.b(this, 10.0f, Color.parseColor("#333333"), com.secret.prettyhezi.Game.Number.k.a(uVar.vote_type));
        long j6 = uVar.order_time;
        long j7 = j6 / 1000;
        long j8 = j6 % 1000;
        TextView textViewB3 = g4.d.b(this, 10.0f, Color.parseColor("#333333"), g4.h.w(j7) + "." + String.format("%03d", Long.valueOf(j8)));
        long seconds = ((long) (new Date(uVar.order_time).getSeconds() * 1000)) + j8;
        TextView textViewB4 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), seconds + HttpUrl.FRAGMENT_ENCODE_SET);
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 1.7f));
        linearLayout.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 0.8f));
        R(this.f6314u, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
    }

    void V0() {
        J0();
        com.secret.prettyhezi.j.q(j.a() + "number/awards/view/limit/json?id=" + this.f6311r, j.f6687a.token.token, 3, new a(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6311r = extras.getLong("id");
            this.f6312s = extras.getLong("extra");
        }
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6313t = linearLayoutC0;
        N(linearLayoutC0, "下注详情");
        T0();
        LinearLayout linearLayoutE = e(this.f6313t);
        this.f6314u = linearLayoutE;
        linearLayoutE.setBackgroundColor(-1);
        this.f6314u.setPadding(g4.h.r(10.0f), 0, g4.h.r(10.0f), g4.h.r(20.0f));
        V0();
    }
}
