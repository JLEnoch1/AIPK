package com.secret.prettyhezi.Registration.Digital;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;
import g4.e;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class MADeAYL extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7080r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7082t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f7083u = 0;

    class a extends e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            MADeAYL.this.N0(Yx66Z.class);
        }
    }

    class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.Registration.Digital.c f7085d;

        b(com.secret.prettyhezi.Registration.Digital.c cVar) {
            this.f7085d = cVar;
        }

        @Override // g4.e
        public void a(View view) {
            MADeAYL.this.O0(Mh056S.class, this.f7085d.id);
        }
    }

    class c implements com.secret.prettyhezi.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                MADeAYL mADeAYL = MADeAYL.this;
                long j6 = com.secret.prettyhezi.Registration.Digital.b.f7114a;
                mADeAYL.f7083u = j6;
                mADeAYL.O0(Mh056S.class, j6);
            }
        }

        c() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            if (i6 == 200) {
                long j6 = com.secret.prettyhezi.Registration.Digital.b.f7114a;
                if (j6 >= 0) {
                    MADeAYL mADeAYL = MADeAYL.this;
                    if (j6 != mADeAYL.f7083u) {
                        mADeAYL.E("你有未支付的注册码订单，请尽快支付", new a(), false);
                    }
                }
                MADeAYL.this.U0();
            }
        }
    }

    void T0() {
        com.secret.prettyhezi.Registration.Digital.b.b(this, new c());
    }

    void U0() {
        this.f7082t.removeAllViews();
        for (com.secret.prettyhezi.Registration.Digital.c cVar : com.secret.prettyhezi.Registration.Digital.b.f7115b) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            int iR = h.r(4.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            d dVar = new d(this, cVar);
            this.f7082t.addView(dVar, layoutParams);
            int i6 = cVar.status;
            if (i6 != 3 && i6 != 2) {
                dVar.setOnClickListener(new b(cVar));
            }
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7080r = linearLayoutD0;
        O(linearLayoutD0, "TRC20-USDT购买注册码", "说明", new a());
        LinearLayout linearLayoutE = e(this.f7080r);
        this.f7081s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7081s.setPadding(h.r(12.0f), h.r(10.0f), h.r(12.0f), h.r(20.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7082t = linearLayout;
        linearLayout.setOrientation(1);
        this.f7081s.addView(this.f7082t, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        J0();
        T0();
    }
}
