package com.secret.prettyhezi.share.digital;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.l;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.f;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class JcdqTJ3uX extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9078r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9079s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f9080t;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            JcdqTJ3uX.this.T0();
        }
    }

    class b implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f9082a;

        class a implements a.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital.JcdqTJ3uX$b$a$a, reason: collision with other inner class name */
            class C0140a implements t.f {

                /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital.JcdqTJ3uX$b$a$a$a, reason: collision with other inner class name */
                class C0141a extends Yclh4J3zF.s {
                    C0141a() {
                    }

                    @Override // com.secret.prettyhezi.Yclh4J3zF.s
                    public void b() {
                        JcdqTJ3uX.this.finish();
                    }
                }

                C0140a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    a0 a0VarR = MainApplication.f6868r.r();
                    a0VarR.digital = true;
                    a0VarR.is_digital = false;
                    MainApplication.f6868r.A(a0VarR);
                    JcdqTJ3uX.this.E("申请已提交，请留意系统消息查询审核结果", new C0141a(), false);
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                j.r(v.f7323a + "tron/json", new l("a"), true, new t.e(JcdqTJ3uX.this, new C0140a()));
            }
        }

        b(x xVar) {
            this.f9082a = xVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            JcdqTJ3uX.this.j(this.f9082a);
            if (i6 == 1) {
                com.secret.prettyhezi.Device.a.h();
                com.secret.prettyhezi.Device.a.b(JcdqTJ3uX.this, new a());
            }
        }
    }

    void T0() {
        x xVar = new x(this);
        f fVar = new f(this);
        float f6 = 14;
        fVar.a("开通TRC20-USDT与积分互换权限需要", -16777216, f6);
        fVar.a("500积分", -65536, f6);
        fVar.a("，不管是否参与交易都不退还", -16777216, f6);
        fVar.b();
        xVar.h("确认开通TRC20-USDT与积分互换权限", fVar.f8440b, 6);
        xVar.d(new String[]{t0(R.string.cancel), "500积分开通"}, new b(xVar));
        y(xVar, null, true);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f9078r = linearLayoutD0;
        N(linearLayoutD0, "开通TRC20-USDT与积分互换");
        LinearLayout linearLayoutE = e(this.f9078r);
        this.f9079s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f9079s.setPadding(h.r(12.0f), h.r(10.0f), h.r(12.0f), h.r(20.0f));
        this.f9079s.addView(JDBFXN.T0(this), new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC = g4.d.c(this, 16, -1, "立即申请", 17);
        this.f9080t = textViewC;
        textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(200.0f), h.r(38.0f));
        layoutParams.topMargin = h.r(30.0f);
        this.f9079s.addView(this.f9080t, layoutParams);
        this.f9080t.setOnClickListener(new a());
    }
}
