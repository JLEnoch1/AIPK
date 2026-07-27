package com.secret.prettyhezi.Game;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class p extends com.secret.prettyhezi.View.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f6711m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f6712n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    View[] f6713o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    long f6714p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    String f6715q;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6716d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f6716d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            Intent intent = new Intent(this.f6716d, (Class<?>) StIlU2J.class);
            Bundle bundle = new Bundle();
            bundle.putLong("id", p.this.f6714p);
            bundle.putString("extra", p.this.f6715q);
            intent.putExtras(bundle);
            this.f6716d.startActivity(intent);
        }
    }

    public p(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        this.f8158b = g4.h.r(40.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        setOrientation(0);
        setGravity(16);
        this.f6711m = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        this.f6712n = g4.d.c(yclh4J3zF, 12, Color.parseColor("#000000"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        addView(this.f6711m, new LinearLayout.LayoutParams(0, -2, 3.0f));
        addView(this.f6712n, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.f6713o = new View[6];
        int i6 = 0;
        while (true) {
            View[] viewArr = this.f6713o;
            if (i6 >= viewArr.length) {
                View viewA = com.secret.prettyhezi.controls.u.a(new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.ic_right_arrow), 7, 13);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                layoutParams.leftMargin = g4.h.r(6.0f);
                addView(viewA, layoutParams);
                setBackground(g4.h.f(-1, Color.parseColor("#f0f0f0")));
                setOnClickListener(new a(yclh4J3zF));
                return;
            }
            viewArr[i6] = new View(yclh4J3zF);
            addView(com.secret.prettyhezi.controls.u.a(this.f6713o[i6], 14, 14), new LinearLayout.LayoutParams(0, -1, 1.0f));
            i6++;
        }
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        o oVar = (o) nVar;
        this.f6714p = oVar.id;
        String str = oVar.number_no;
        this.f6715q = str;
        this.f6711m.setText(str);
        this.f6712n.setText(oVar.award_result);
        int i6 = Integer.parseInt(oVar.award_result);
        int i7 = i6 / 100;
        int i8 = (i6 % 100) / 10;
        int i9 = i6 % 10;
        int i10 = i7 + i8 + i9;
        boolean z5 = i10 >= 14;
        boolean z6 = i10 % 2 == 1;
        boolean[] zArr = {z5, !z5, z6, !z6, !(i7 == i8 && i7 == i9) && (i7 == i8 || i7 == i9 || i8 == i9), (i7 == i8 || i7 == i9 || i8 == i9) ? false : true};
        for (int i11 = 0; i11 < 6; i11++) {
            this.f6713o[i11].setBackground(g4.h.b(zArr[i11] ? -16711936 : -7829368, 7.0f));
        }
    }
}
