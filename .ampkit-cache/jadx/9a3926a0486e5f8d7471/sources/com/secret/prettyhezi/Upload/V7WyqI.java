package com.secret.prettyhezi.Upload;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.EkHbSOqG;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.t;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class V7WyqI extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f7502r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f7503s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f7504t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f7505u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f7506v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    EditText f7507w;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            Class clsA1 = EkHbSOqG.a1(V7WyqI.this.f7502r);
            V7WyqI v7WyqI = V7WyqI.this;
            v7WyqI.P0(clsA1, v7WyqI.f7503s, v7WyqI.f7502r);
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                double d6 = MainApplication.f6868r.r().integral.all;
                V7WyqI v7WyqI = V7WyqI.this;
                if (d6 < 100.0d) {
                    v7WyqI.E("积分不够", null, true);
                } else {
                    v7WyqI.U0();
                }
            }
        }

        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            if (V7WyqI.this.f7507w.getText().toString().trim().length() < 5) {
                V7WyqI.this.z("申诉理由必须大于5个字");
            } else {
                V7WyqI v7WyqI = V7WyqI.this;
                v7WyqI.D("申诉将会扣除100积分作为保证金，若申诉不通过，不会返还保证金", new String[]{v7WyqI.t0(R.string.cancel), "申诉"}, new a(), true);
            }
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            V7WyqI.this.finish();
        }
    }

    class d implements t.f {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MainApplication.f6868r.r().integral.all -= 100.0d;
                MainApplication.f6868r.x();
                ZIgnJ.N.f8280r.j();
                V7WyqI.this.finish();
            }
        }

        d() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            V7WyqI.this.f7505u.postDelayed(new a(), 500L);
        }
    }

    static class e implements Serializable {
        String content;
        long id;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f7514t;

        public e(long j6, int i6, String str) {
            this.id = j6;
            this.f7514t = i6;
            this.content = str;
        }
    }

    public static void T0(Yclh4J3zF yclh4J3zF, String str, int i6, long j6) {
        Intent intent = new Intent();
        intent.setClass(yclh4J3zF, V7WyqI.class);
        Bundle bundle = new Bundle();
        bundle.putString("extra", str);
        bundle.putLong("id", j6);
        bundle.putInt("type", i6);
        intent.putExtras(bundle);
        yclh4J3zF.startActivity(intent);
    }

    void U0() {
        com.secret.prettyhezi.j.r(v.f7323a + "report/appeal/json", new e(this.f7503s, this.f7502r, this.f7507w.getText().toString().trim()), true, new t.e(this, new d()));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7504t = extras.getString("extra");
            this.f7502r = extras.getInt("type");
            this.f7503s = extras.getLong("id");
        }
        LinearLayout linearLayoutD0 = D0();
        this.f7505u = linearLayoutD0;
        N(linearLayoutD0, "申诉");
        LinearLayout linearLayoutE = e(this.f7505u);
        this.f7506v = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        if (this.f7504t.isEmpty()) {
            str = "你上传的内容被用户举报";
        } else {
            TextView textViewB = g4.d.b(this, 14.0f, -65536, this.f7504t);
            textViewB.setPadding(0, g4.h.r(6.0f), 0, g4.h.r(20.0f));
            this.f7506v.addView(textViewB, new LinearLayout.LayoutParams(-1, -2));
            str = "你上传的内容被用户举报有如上问题";
        }
        this.f7506v.addView(g4.d.c(this, 16, -16777216, str + "，且系统判断属实。如对系统审核有异议，请即刻向系统申诉，申诉需要扣除100积分，如申诉成功，系统返还申诉积分并返还由于被审核违规而扣除的积分。", 3), new LinearLayout.LayoutParams(-2, -2));
        EditText editText = new EditText(this);
        this.f7507w = editText;
        editText.setTextSize(14.0f);
        this.f7507w.setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        this.f7507w.setGravity(51);
        this.f7507w.setTextColor(-16777216);
        this.f7507w.setHintTextColor(Color.parseColor("#666666"));
        this.f7507w.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        this.f7507w.setHint("请填写申诉理由");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(120.0f));
        layoutParams.topMargin = g4.h.r(10.0f);
        this.f7506v.addView(this.f7507w, layoutParams);
        TextView textViewV = V(this.f7506v, "查看内容详情", 40, 40);
        textViewV.setBackground(g4.h.d(Yclh4J3zF.g0(Color.parseColor("#000000"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#333333"), 2.5f)));
        textViewV.setOnClickListener(new a());
        V(this.f7506v, "申诉", 40, 40).setOnClickListener(new b());
        V(this.f7506v, t0(R.string.cancel), 20, 40).setOnClickListener(new c());
    }
}
