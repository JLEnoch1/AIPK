package com.secret.prettyhezi.User.Ticket;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.share.Fr0m1CD;
import g4.h;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class O3FiaPAJ extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7794r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f7795s;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            O3FiaPAJ.this.N0(Fr0m1CD.class);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f7794r = linearLayoutC0;
        N(linearLayoutC0, t0(R.string.MyTickets));
        TextView textViewC = g4.d.c(this, 16, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f7795s = textViewC;
        textViewC.setText(Html.fromHtml("<u><font color=\"#000000\"><font color=\"#ff0000\"><b>邀请他人</b></font>使用BeautyBox可获得更多超级权限卡</font></u>"));
        this.f7794r.addView(this.f7795s, new LinearLayout.LayoutParams(-1, h.r(32.0f)));
        this.f7795s.setOnClickListener(new a());
        this.f7794r.addView(new e(this), new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }
}
