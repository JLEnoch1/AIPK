package com.secret.prettyhezi.Device;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Registration.k;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.y;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class CLMOi1Z extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6184r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6185s;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0 f6186d;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Device.CLMOi1Z$a$a, reason: collision with other inner class name */
        class C0066a implements t.f {

            /* JADX INFO: renamed from: com.secret.prettyhezi.Device.CLMOi1Z$a$a$a, reason: collision with other inner class name */
            class C0067a extends Yclh4J3zF.s {
                C0067a() {
                }

                @Override // com.secret.prettyhezi.Yclh4J3zF.s
                public void b() {
                    a.this.f6186d.fc = new a0.c();
                    a.this.f6186d.fc.created_at = System.currentTimeMillis() / 1000;
                    MainApplication.f6868r.x();
                    CLMOi1Z.this.finish();
                    ZIgnJ.N.f8280r.d();
                }
            }

            C0066a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                CLMOi1Z.this.E("挂失成功，请每日留意系统消息", new C0067a(), false);
            }
        }

        a(a0 a0Var) {
            this.f6186d = a0Var;
        }

        @Override // g4.e
        protected void a(View view) {
            CLMOi1Z.this.J0();
            j.o(v.f7323a + "user/forget/cert/add/json", true, new t.e(CLMOi1Z.this, new C0066a()));
        }
    }

    class b extends g4.e {

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                CLMOi1Z.this.U0(1);
            }
        }

        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            if (MainApplication.f6868r.r().bindstatus == 0) {
                CLMOi1Z.this.U0(0);
            } else {
                com.secret.prettyhezi.Device.a.d(CLMOi1Z.this, new a());
            }
        }
    }

    class c implements t.f {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                MainApplication.f6868r.r().fc = null;
                MainApplication.f6868r.x();
                CLMOi1Z.this.finish();
                ZIgnJ.N.f8280r.d();
            }
        }

        c() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            CLMOi1Z.this.E("取消成功", new a(), false);
        }
    }

    class d extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6194b;

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                CLMOi1Z.this.finish();
                d.this.f6194b.N0(M1wBQT.class);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Yclh4J3zF yclh4J3zF, Yclh4J3zF yclh4J3zF2) {
            super(yclh4J3zF);
            this.f6194b = yclh4J3zF2;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            y yVar = (y) f.d(str, y.class);
            if (yVar.code == 200 && yVar.data) {
                this.f6194b.E("本设备已经绑定其他账号", new a(), false);
            }
        }
    }

    static class e extends v.f {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f6197t;

        public e(int i6) {
            this.f6197t = i6;
        }
    }

    void T0() {
        j.r(v.f7323a + "cert/json", new k("a"), true, new d(this, this));
    }

    void U0(int i6) {
        J0();
        j.r(v.f7323a + "user/forget/cert/del/json", new e(i6), true, new t.e(this, new c()));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f6184r = linearLayoutD0;
        N(linearLayoutD0, "挂失已绑定设备");
        LinearLayout linearLayoutE = e(this.f6184r);
        this.f6185s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f6185s.setPadding(h.r(12.0f), h.r(20.0f), h.r(12.0f), h.r(20.0f));
        this.f6185s.addView(g4.d.c(this, 14, -16777216, "如果你已绑定的设备丢失并且已经忘记支付密码，可以尝试挂失绑定设备取消本账号跟丢失设备的绑定关系，系统经过一段时间分析，如果认为已绑定设备确实已丢失，会解除绑定关系，你就可以重新设置支付密码", 3), new LinearLayout.LayoutParams(-1, h.r(80.0f)));
        a0 a0VarR = MainApplication.f6868r.r();
        if (!a0VarR.HasForgetBindDevice()) {
            T0();
            V(this.f6185s, "挂失已绑定设备", 20, 40).setOnClickListener(new a(a0VarR));
            return;
        }
        TextView textViewC = g4.d.c(this, 12, -65536, "你已挂失绑定设备\n若非本人操作，请在绑定设备取消或者输入支付密码取消\n\n*如果你的账号被未知设备挂失，请及时修改登录密码*", 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = h.r(20.0f);
        this.f6185s.addView(textViewC, layoutParams);
        V(this.f6185s, "取消挂失已绑定设备", 20, 40).setOnClickListener(new b());
    }
}
