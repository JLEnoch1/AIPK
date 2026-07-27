package com.secret.prettyhezi.message;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class f extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Yclh4J3zF f8749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RelativeLayout f8750n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f8751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f8752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f8753q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public e f8754r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8755s;

    public f(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        this.f8749m = yclh4J3zF;
        setBackground(null);
        setPadding(g4.h.r(12.0f), g4.h.r(2.0f), g4.h.r(12.0f), g4.h.r(2.0f));
        RelativeLayout relativeLayout = new RelativeLayout(yclh4J3zF);
        this.f8750n = relativeLayout;
        relativeLayout.setPadding(g4.h.r(8.0f), g4.h.r(6.0f), g4.h.r(8.0f), g4.h.r(6.0f));
        addView(this.f8750n, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewA = g4.d.a(yclh4J3zF, 12.0f, -16777216);
        this.f8752p = textViewA;
        textViewA.setGravity(16);
        this.f8752p.setSingleLine();
        this.f8750n.addView(this.f8752p, new RelativeLayout.LayoutParams(-2, g4.h.r(24.0f)));
        TextView textViewA2 = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#888888"));
        this.f8753q = textViewA2;
        textViewA2.setGravity(16);
        this.f8753q.setSingleLine();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(24.0f));
        layoutParams.addRule(11, -1);
        this.f8750n.addView(this.f8753q, layoutParams);
        this.f8751o = g4.d.a(yclh4J3zF, 18.0f, -16777216);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = g4.h.r(28.0f);
        this.f8750n.addView(this.f8751o, layoutParams2);
        this.f8750n.setBackground(g4.h.d(g4.h.b(-1, u.f8157l), g4.h.b(Color.parseColor("#cccccc"), u.f8157l)));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        String str;
        e eVar = (e) nVar;
        this.f8754r = eVar;
        this.f8751o.setText(eVar.GetText());
        TextView textView = this.f8752p;
        String str2 = this.f8754r.sender_share;
        if (str2 == null || str2.length() <= 0) {
            str = HttpUrl.FRAGMENT_ENCODE_SET + this.f8754r.sender;
        } else {
            str = this.f8754r.sender_share;
        }
        textView.setText(str);
        TextView textView2 = this.f8753q;
        e eVar2 = this.f8754r;
        long j6 = eVar2.updated_at;
        if (j6 <= 0) {
            j6 = eVar2.created_at;
        }
        textView2.setText(g4.h.v(j6));
        measure(View.MeasureSpec.makeMeasureSpec(this.f8749m.o().x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f8755s = getMeasuredHeight();
    }

    @Override // com.secret.prettyhezi.View.u
    public int getItemHeight() {
        return this.f8755s;
    }

    @Override // com.secret.prettyhezi.View.u
    public RelativeLayout getTopRelativeLayout() {
        return this.f8750n;
    }
}
