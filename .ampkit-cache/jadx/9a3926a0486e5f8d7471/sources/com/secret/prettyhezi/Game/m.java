package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class m extends com.secret.prettyhezi.View.u {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f6693w = Color.parseColor("#333333");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f6694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    LinearLayout f6695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f6696o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    com.secret.prettyhezi.controls.z f6697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f6698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    TextView f6699r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    View f6700s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    com.secret.prettyhezi.controls.u f6701t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f6702u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String f6703v;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6704d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f6704d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f6704d.O0(Qn2zNO7xW.class, m.this.f6702u);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6706d;

        b(Yclh4J3zF yclh4J3zF) {
            this.f6706d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            String[] strArrSplit = ((l) ((com.secret.prettyhezi.View.u) m.this).f8165i).vote_content.split("\\|");
            if (strArrSplit.length == 4) {
                this.f6706d.F(strArrSplit[0], (("\n下注：" + strArrSplit[1]) + "\n注数：" + strArrSplit[2]) + "      倍数：" + strArrSplit[3], null, true);
            }
        }
    }

    public m(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        this.f8158b = g4.h.r(32.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        setOrientation(0);
        setGravity(16);
        int i6 = f6693w;
        this.f6694m = g4.d.a(yclh4J3zF, 10.0f, i6);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        this.f6695n = linearLayout;
        linearLayout.setGravity(16);
        this.f6695n.setOrientation(0);
        this.f6696o = g4.d.a(yclh4J3zF, 10.0f, i6);
        com.secret.prettyhezi.controls.z zVar = new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.ic_dropdown);
        this.f6697p = zVar;
        zVar.setAlpha(0.8f);
        this.f6698q = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#ffcc33"));
        this.f6699r = g4.d.a(yclh4J3zF, 10.0f, i6);
        View view = new View(yclh4J3zF);
        this.f6700s = view;
        View viewA = com.secret.prettyhezi.controls.u.a(view, 14, 14);
        this.f6695n.addView(this.f6696o, new LinearLayout.LayoutParams(-2, -2));
        this.f6695n.addView(this.f6697p, new LinearLayout.LayoutParams(g4.h.r(16.0f), g4.h.r(16.0f)));
        addView(this.f6694m, new LinearLayout.LayoutParams(0, -2, 4.0f));
        addView(this.f6695n, new LinearLayout.LayoutParams(0, -1, 3.0f));
        addView(this.f6698q, new LinearLayout.LayoutParams(0, -2, 3.0f));
        addView(this.f6699r, new LinearLayout.LayoutParams(0, -2, 3.0f));
        addView(viewA, new LinearLayout.LayoutParams(0, -2, 3.0f));
        this.f6701t = com.secret.prettyhezi.controls.u.a(new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.ic_right_arrow), 7, 13);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.leftMargin = g4.h.r(6.0f);
        addView(this.f6701t, layoutParams);
        setBackground(g4.h.f(-1, Color.parseColor("#f0f0f0")));
        setOnClickListener(new a(yclh4J3zF));
        this.f6695n.setOnClickListener(new b(yclh4J3zF));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003a  */
    @Override // com.secret.prettyhezi.View.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(com.secret.prettyhezi.Server.n nVar) {
        boolean z5;
        l lVar = (l) nVar;
        this.f6702u = lVar.order_id;
        String str = lVar.number_no;
        this.f6703v = str;
        this.f6694m.setText(str);
        if (lVar.vote_content.indexOf(124) > 0) {
            String[] strArrSplit = lVar.vote_content.split("\\|");
            if (strArrSplit.length == 4) {
                this.f6697p.setVisibility(0);
                this.f6695n.setEnabled(true);
                this.f6696o.setText(strArrSplit[0]);
                z5 = false;
            } else {
                z5 = true;
            }
        }
        if (z5) {
            this.f6697p.setVisibility(8);
            this.f6695n.setEnabled(false);
            this.f6696o.setText(lVar.vote_content);
        }
        this.f6698q.setText(lVar.vote_integral + HttpUrl.FRAGMENT_ENCODE_SET);
        this.f6699r.setText(lVar.speed);
        this.f6700s.setBackground(g4.h.b(lVar.is_bonus_stop == 1 ? -16711936 : -7829368, 7.0f));
    }
}
