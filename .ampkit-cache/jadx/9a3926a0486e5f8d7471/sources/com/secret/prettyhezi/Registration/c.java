package com.secret.prettyhezi.Registration;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c extends u {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static String f7204q = "copiedCodes";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static ArrayList f7205r = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    b f7206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f7207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f7208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f7209p;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7210d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f7210d = yclh4J3zF;
        }

        @Override // g4.e
        public void a(View view) {
            Yclh4J3zF.g(c.this.f7206m.code);
            this.f7210d.I("已复制注册码到剪贴板");
            c.this.f7209p.setEnabled(false);
            c.this.f7209p.setText("已复制");
            c cVar = c.this;
            cVar.p(cVar.f7206m.code);
        }
    }

    static {
        String strG = g4.c.g(g4.h.j().getFilesDir().getAbsolutePath() + File.separator + f7204q);
        if (strG.isEmpty()) {
            return;
        }
        for (String str : (String[]) com.secret.prettyhezi.f.b(strG, String[].class)) {
            f7205r.add(str);
        }
    }

    public c(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setBackground(g4.h.f(-1, Color.parseColor("#f0f0f0")));
        setOrientation(0);
        setGravity(16);
        setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewA = g4.d.a(yclh4J3zF, 16.0f, -16777216);
        this.f7207n = textViewA;
        linearLayout.addView(textViewA, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewA2 = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        this.f7208o = textViewA2;
        textViewA2.setSingleLine(false);
        linearLayout.addView(this.f7208o, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC = g4.d.c(yclh4J3zF, 14, -1, "复制", 17);
        this.f7209p = textViewC;
        textViewC.setOnClickListener(new a(yclh4J3zF));
        this.f7209p.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(36.0f));
        layoutParams.leftMargin = g4.h.r(12.0f);
        addView(this.f7209p, layoutParams);
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        TextView textView;
        String str;
        b bVar = (b) nVar;
        this.f7206m = bVar;
        this.f7207n.setText(bVar.code);
        String str2 = "创建：" + g4.h.y(this.f7206m.created_at);
        b bVar2 = this.f7206m;
        if (bVar2.status) {
            if (f7205r.indexOf(bVar2.code) >= 0) {
                this.f7209p.setEnabled(false);
                textView = this.f7209p;
                str = "已复制";
            } else {
                this.f7209p.setEnabled(true);
                textView = this.f7209p;
                str = "复制";
            }
            textView.setText(str);
        } else {
            this.f7209p.setEnabled(false);
            this.f7209p.setText("已使用");
            str2 = str2 + "\n使用：" + g4.h.y(this.f7206m.updated_at);
        }
        this.f7208o.setText(str2);
    }

    void p(String str) {
        String str2 = g4.h.j().getFilesDir().getAbsolutePath() + File.separator + f7204q;
        f7205r.add(0, str);
        if (f7205r.size() > 60) {
            f7205r.remove(60);
        }
        String[] strArr = new String[f7205r.size()];
        f7205r.toArray(strArr);
        g4.c.k(str2, com.secret.prettyhezi.f.e(strArr));
    }
}
