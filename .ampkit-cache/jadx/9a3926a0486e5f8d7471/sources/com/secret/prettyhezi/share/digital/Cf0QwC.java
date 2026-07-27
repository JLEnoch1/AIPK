package com.secret.prettyhezi.share.digital;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Registration.k;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.y;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class Cf0QwC extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9048r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9049s;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            Cf0QwC.this.N0(JDBFXN.class);
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital.Cf0QwC$b$a$a, reason: collision with other inner class name */
            class C0139a extends t.g {
                C0139a(Yclh4J3zF yclh4J3zF) {
                    super(yclh4J3zF);
                }

                @Override // com.secret.prettyhezi.t.g
                public void g(String str) {
                    y yVar = (y) f.d(str, y.class);
                    if (yVar.code != 200) {
                        f(yVar.err);
                    } else {
                        if (!yVar.data) {
                            Cf0QwC.this.z("开通失败，请咨询管理员");
                            return;
                        }
                        MainApplication.f6868r.x();
                        Cf0QwC.this.finish();
                        Cf0QwC.this.N0(ChpV0sOD.class);
                    }
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                Cf0QwC.this.J0();
                j.r(v.f7323a + "tron/json", new k("a"), true, new C0139a(Cf0QwC.this));
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            Cf0QwC.this.C("已准备好使用USDT与积分互换？", new a(), true);
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            Cf0QwC.this.finish();
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f9048r = linearLayoutD0;
        O(linearLayoutD0, "USDT说明", "兑换说明", new a());
        LinearLayout linearLayoutE = e(this.f9048r);
        this.f9049s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f9049s.setPadding(h.r(12.0f), h.r(20.0f), h.r(12.0f), h.r(20.0f));
        this.f9049s.addView(g4.d.b(this, 16.0f, -65536, "系统升级，兑换积分需使用USDT(TRC20-USDT)，请重新阅读兑换说明，考虑是否使用USDT兑换积分"), new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC = g4.d.c(this, 16, -1, "确认使用USDT兑换", 17);
        textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(200.0f), h.r(38.0f));
        layoutParams.topMargin = h.r(26.0f);
        layoutParams.bottomMargin = h.r(12.0f);
        this.f9049s.addView(textViewC, layoutParams);
        textViewC.setOnClickListener(new b());
        TextView textViewC2 = g4.d.c(this, 16, -1, "暂不使用USDT", 17);
        textViewC2.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(200.0f), h.r(38.0f));
        layoutParams2.topMargin = h.r(26.0f);
        layoutParams2.bottomMargin = h.r(12.0f);
        this.f9049s.addView(textViewC2, layoutParams2);
        textViewC2.setOnClickListener(new c());
    }
}
