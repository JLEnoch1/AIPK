package com.secret.prettyhezi.User;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.p;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.controls.v;
import com.secret.prettyhezi.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class DkxXZP extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7668r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f7669s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7670t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private v f7671u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f7672v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f7673w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    e0 f7674x = new d();

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            DkxXZP.this.V0();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            DkxXZP dkxXZP = DkxXZP.this;
            dkxXZP.U0(dkxXZP.f7670t);
        }
    }

    class c extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7677b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Yclh4J3zF yclh4J3zF, String str) {
            super(yclh4J3zF);
            this.f7677b = str;
        }

        @Override // com.secret.prettyhezi.t.g, com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            super.a(iOException);
            DkxXZP.this.l0();
        }

        @Override // com.secret.prettyhezi.t.g, com.secret.prettyhezi.j.e
        public void b(int i6) {
            super.b(i6);
            DkxXZP.this.l0();
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code != 200) {
                f(pVar.err);
                return;
            }
            MainApplication.f6868r.A(pVar.data);
            DkxXZP dkxXZP = DkxXZP.this;
            dkxXZP.I(dkxXZP.t0(R.string.SaveSuccessfully));
            g4.f.a().l(g4.f.a().f(), this.f7677b, pVar.data.token);
            DkxXZP.this.f7673w.setVisibility(0);
        }
    }

    class d extends e0 {
        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            DkxXZP.this.f7672v.setEnabled(!DkxXZP.this.f7671u.f8594b.getText().toString().trim().isEmpty());
        }
    }

    void U0(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        k(bitmapCreateBitmap);
    }

    void V0() {
        String strTrim = this.f7671u.f8594b.getText().toString().trim();
        J0();
        com.secret.prettyhezi.Server.v.r(strTrim, new c(this, strTrim));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7668r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        this.f7669s = N(this.f7668r, t0(R.string.ChangePassword));
        LinearLayout linearLayoutE = e(this.f7668r);
        this.f7670t = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        v vVar = new v(this, 0);
        this.f7671u = vVar;
        vVar.f8594b.setHint(t0(R.string.NewPassword));
        this.f7671u.setMaxLength(32);
        this.f7671u.f8594b.addTextChangedListener(this.f7674x);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
        layoutParams.topMargin = g4.h.r(20.0f);
        this.f7670t.addView(this.f7671u, layoutParams);
        TextView textViewV = V(this.f7670t, t0(R.string.Save), 30, 0);
        this.f7672v = textViewV;
        textViewV.setEnabled(false);
        this.f7672v.setOnClickListener(new a());
        TextView textViewV2 = V(this.f7670t, t0(R.string.CaptureScreenAndSave), g4.h.r(10.0f), 0);
        this.f7673w = textViewV2;
        textViewV2.setOnClickListener(new b());
        this.f7673w.setVisibility(8);
        this.f7671u.setHidden(false);
    }
}
