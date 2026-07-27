package com.secret.prettyhezi.Device;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.User.DGrteWQ;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class Q8ZRX extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6204s;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0 f6205d;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Device.Q8ZRX$a$a, reason: collision with other inner class name */
        class C0070a implements t.f {

            /* JADX INFO: renamed from: com.secret.prettyhezi.Device.Q8ZRX$a$a$a, reason: collision with other inner class name */
            class C0071a extends Yclh4J3zF.s {
                C0071a() {
                }

                @Override // com.secret.prettyhezi.Yclh4J3zF.s
                public void b() {
                    a.this.f6205d.fp = new a0.d();
                    a.this.f6205d.fp.created_at = (System.currentTimeMillis() / 1000) + 259200;
                    a.this.f6205d.fp.verify = false;
                    MainApplication.f6868r.x();
                    Q8ZRX.this.finish();
                    ZIgnJ.N.f8280r.e();
                }
            }

            C0070a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                Q8ZRX.this.E("挂失成功，3日后可以重置支付密码", new C0071a(), false);
            }
        }

        a(a0 a0Var) {
            this.f6205d = a0Var;
        }

        @Override // g4.e
        protected void a(View view) {
            Q8ZRX.this.J0();
            j.o(v.f7323a + "user/forget/payment/add/json", true, new t.e(Q8ZRX.this, new C0070a()));
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            Q8ZRX.this.finish();
            Q8ZRX.this.N0(BrmpD.class);
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0 f6210d;

        class a implements t.f {

            /* JADX INFO: renamed from: com.secret.prettyhezi.Device.Q8ZRX$c$a$a, reason: collision with other inner class name */
            class C0072a extends Yclh4J3zF.s {
                C0072a() {
                }

                @Override // com.secret.prettyhezi.Yclh4J3zF.s
                public void b() {
                    c.this.f6210d.fp = null;
                    MainApplication.f6868r.x();
                    Q8ZRX.this.finish();
                    ZIgnJ.N.f8280r.e();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                Q8ZRX.this.E("取消成功", new C0072a(), false);
            }
        }

        c(a0 a0Var) {
            this.f6210d = a0Var;
        }

        @Override // g4.e
        protected void a(View view) {
            Q8ZRX.this.J0();
            j.o(v.f7323a + "user/forget/payment/del/json", true, new t.e(Q8ZRX.this, new a()));
        }
    }

    class d extends Yclh4J3zF.s {
        d() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            Q8ZRX.this.finish();
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        protected void a(View view) {
            Q8ZRX.this.finish();
            Q8ZRX.this.N0(CLMOi1Z.class);
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setGravity(5);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, h.r(30.0f));
        layoutParams.topMargin = h.r(30.0f);
        this.f6204s.addView(linearLayout, layoutParams);
        TextView textViewC = g4.d.c(this, 16, -16776961, "找不到已绑定的设备？", 17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams2.rightMargin = h.r(40.0f);
        linearLayout.addView(textViewC, layoutParams2);
        textViewC.setOnClickListener(new e());
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f6203r = linearLayoutD0;
        N(linearLayoutD0, "挂失支付密码");
        LinearLayout linearLayoutE = e(this.f6203r);
        this.f6204s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f6204s.setPadding(h.r(12.0f), h.r(20.0f), h.r(12.0f), h.r(20.0f));
        this.f6204s.addView(g4.d.c(this, 14, -16777216, "忘记支付密码只能在已绑定设备上挂失，三日后可在已绑定设备上重置。", 17), new LinearLayout.LayoutParams(-1, h.r(80.0f)));
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR.HasForgetExchangePassword()) {
            if (a0VarR.IsTimeToResetExchangePassword()) {
                V(this.f6204s, "重置支付密码", 20, 40).setOnClickListener(new b());
            } else {
                Date date = new Date(a0VarR.fp.created_at * 1000);
                TextView textViewC = g4.d.c(this, 16, -65536, String.format("%d年%02d月%02d日%02d时%02d分", Integer.valueOf(date.getYear() + 1900), Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes())) + "之后可以重置支付密码，若你已经记得支付密码或者不需要重置，可以点击取消挂失支付密码", 17);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = h.r(20.0f);
                this.f6204s.addView(textViewC, layoutParams);
            }
            V(this.f6204s, "取消挂失支付密码", 20, 40).setOnClickListener(new c(a0VarR));
        } else {
            V(this.f6204s, "挂失支付密码", 20, 40).setOnClickListener(new a(a0VarR));
            if ((y0() instanceof DGrteWQ) && a0VarR.bindstatus == 2) {
                T0();
            }
        }
        if (a0VarR.bindstatus == 1) {
            C("你未曾绑定设备，无法找回支付密码", new d(), false);
        }
    }
}
