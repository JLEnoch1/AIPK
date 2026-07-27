package com.secret.prettyhezi.User;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class DGrteWQ extends QxCkV {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static com.secret.prettyhezi.User.b f7658v;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7659r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e f7660s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7661t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f7662u;

    class a extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f7663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7664b;

        a(String[] strArr, boolean z5) {
            this.f7663a = strArr;
            this.f7664b = z5;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            if (this.f7664b) {
                DGrteWQ.this.finish();
            }
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            DGrteWQ.this.requestPermissions(this.f7663a, 1);
        }
    }

    class b implements com.secret.prettyhezi.e {
        b() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            DGrteWQ.this.k0();
            DGrteWQ.this.V0();
            DGrteWQ.this.E("存储权限获取成功，现在可以管理设备绑定了", null, false);
        }
    }

    class c implements com.secret.prettyhezi.e {
        c() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            if (MainApplication.f6868r.r().bindstatus == 2) {
                DGrteWQ.this.finish();
            }
        }
    }

    public LinearLayout T0(LinearLayout linearLayout, String str) {
        W(linearLayout, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setBackgroundColor(Color.parseColor("#dddddd"));
        TextView textViewB = g4.d.b(this, 14.0f, Color.parseColor("#666666"), str);
        textViewB.setPadding(g4.h.r(12.0f), 0, 0, 0);
        textViewB.setGravity(16);
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(-2, g4.h.r(40.0f)));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        W(linearLayout, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        return linearLayout2;
    }

    boolean U0(boolean z5) {
        String[] strArrP = com.secret.prettyhezi.Device.a.p();
        if (q0(strArrP)) {
            return true;
        }
        C(z5 ? "你曾经绑定过设备，需要存储权限确认当前设备是否是绑定设备" : "管理设备绑定需要存储权限", new a(strArrP, z5), false);
        return false;
    }

    public void V0() {
        this.f7660s.p(true, 0L);
    }

    void W0() {
        this.f7661t.removeAllViews();
        LinearLayout linearLayout = this.f7662u;
        if (linearLayout != null && linearLayout.getChildCount() > 1) {
            this.f7662u.removeViewAt(1);
        }
        TextView textViewB = g4.d.b(this, 14.0f, -65536, "绑定设备后，支付密码只能在绑定设备使用，忘记登陆密码也可以通过已绑定设备找回，增强您的账号安全！\n\n为防止有人盗绑设备，新绑定设备24小时后才能使用支付密码!");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = g4.h.r(12.0f);
        int iR = g4.h.r(12.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        this.f7661t.addView(textViewB, layoutParams);
        if (f7658v == null) {
            TextView textViewB2 = g4.d.b(this, 14.0f, -65536, "(暂未绑定设备，请尽快绑定!)");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.leftMargin = g4.h.r(12.0f);
            this.f7662u.addView(textViewB2, layoutParams2);
            return;
        }
        com.secret.prettyhezi.User.c cVar = new com.secret.prettyhezi.User.c(this);
        cVar.b(f7658v);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int iR2 = g4.h.r(10.0f);
        layoutParams3.bottomMargin = iR2;
        layoutParams3.topMargin = iR2;
        this.f7661t.addView(cVar, 0, layoutParams3);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7659r = linearLayoutD0;
        N(linearLayoutD0, "设备管理");
        this.f7660s = null;
        this.f7662u = T0(this.f7659r, "已绑定设备");
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7661t = linearLayout;
        linearLayout.setOrientation(1);
        this.f7661t.setBackgroundColor(-1);
        this.f7659r.addView(this.f7661t, new LinearLayout.LayoutParams(-1, -2));
        T(this.f7659r, "登录设备");
        e eVar = new e(this);
        this.f7660s = eVar;
        this.f7659r.addView(eVar, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        if (MainApplication.f6868r.r().bindstatus == 2) {
            U0(true);
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (i6 != 1) {
            return;
        }
        if (!q0(com.secret.prettyhezi.Device.a.p())) {
            f.k(this, new c());
        } else {
            J0();
            com.secret.prettyhezi.Device.a.f(new b());
        }
    }
}
