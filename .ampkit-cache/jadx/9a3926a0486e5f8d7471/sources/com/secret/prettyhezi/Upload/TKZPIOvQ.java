package com.secret.prettyhezi.Upload;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.HjGjS6Q;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.d0;
import com.secret.prettyhezi.Upload.o;
import com.secret.prettyhezi.Video.DDnZkFhT;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class TKZPIOvQ extends CheckBaseActivity {
    RelativeLayout C;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d0 f7500d;

        a(d0 d0Var) {
            this.f7500d = d0Var;
        }

        @Override // g4.e
        protected void a(View view) {
            d0 d0Var = this.f7500d;
            String[] strArr = d0Var.ps;
            if (strArr == null || strArr.length <= 0) {
                DDnZkFhT.U0(TKZPIOvQ.this, d0Var.f7301me.f7319p, 0, 0L, 0L);
            } else {
                HjGjS6Q.U0(TKZPIOvQ.this, strArr, d0Var.f7301me.f7319p);
            }
        }
    }

    @Override // com.secret.prettyhezi.Upload.CheckBaseActivity
    protected void W0() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.C = relativeLayout;
        this.f7418v.addView(relativeLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.Upload.CheckBaseActivity
    protected void b1(String str) {
        o oVar = (o) com.secret.prettyhezi.f.d(str, o.class);
        if (oVar.code != 200) {
            t.d(this, oVar.err);
            return;
        }
        o.a aVar = oVar.data;
        d0 d0Var = aVar.data;
        e1(d0Var.id, aVar.label, aVar.content, d0Var.na, d0Var.mt);
        f1(d0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d A[PHI: r1
      0x001d: PHI (r1v1 int) = (r1v0 int), (r1v12 int) binds: [B:3:0x0016, B:6:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f1(d0 d0Var) {
        int i6 = o().x;
        int iZ0 = Z0();
        com.secret.prettyhezi.Server.l lVar = d0Var.co;
        int i7 = lVar.f7320w;
        int i8 = lVar.f7318h;
        int i9 = (i7 * iZ0) / i8;
        int i10 = (i8 * i6) / i7;
        if (i10 > iZ0) {
            i6 = i9;
        } else {
            iZ0 = i10;
            if (i9 <= i6) {
            }
        }
        this.C.setLayoutParams(new LinearLayout.LayoutParams(i6, iZ0));
        this.C.addView(new com.secret.prettyhezi.controls.r(this, d0Var.co.f7319p), new RelativeLayout.LayoutParams(i6, iZ0));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundColor(Color.parseColor("#33000000"));
        linearLayout.setPadding(g4.h.r(2.0f), 0, g4.h.r(2.0f), 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(18.0f));
        layoutParams.addRule(11, -1);
        this.C.addView(linearLayout, layoutParams);
        linearLayout.addView(new z(this, R.drawable.ic_duration), new LinearLayout.LayoutParams(g4.h.r(18.0f), g4.h.r(18.0f)));
        linearLayout.addView(g4.d.b(this, 12.0f, -1, g4.h.I(d0Var.dur)), new LinearLayout.LayoutParams(-2, -2));
        z zVar = new z(this, R.drawable.play_normal);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams2.addRule(13, -1);
        this.C.addView(zVar, layoutParams2);
        this.C.setOnClickListener(new a(d0Var));
    }

    @Override // com.secret.prettyhezi.Upload.CheckBaseActivity, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
