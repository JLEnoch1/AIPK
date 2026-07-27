package com.secret.prettyhezi;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Upload.YWZxnhU;

/* JADX INFO: loaded from: classes.dex */
public class s extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ZIgnJ f8919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C0226r f8920c;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Class f8922e;

        a(int i6, Class cls) {
            this.f8921d = i6;
            this.f8922e = cls;
        }

        @Override // g4.e
        protected void a(View view) {
            s.this.f8920c.a();
            int i6 = this.f8921d;
            if (i6 == -1) {
                s.this.f8919b.N0(this.f8922e);
            } else {
                s.this.f8919b.O0(this.f8922e, i6);
            }
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8924d;

        b(int i6) {
            this.f8924d = i6;
        }

        @Override // g4.e
        protected void a(View view) {
            s.this.f8920c.a();
            int i6 = this.f8924d;
            if (i6 == 101) {
                s.this.f8919b.h1();
            } else if (i6 == 103 || i6 == 104) {
                s.this.f8919b.e1(i6);
            } else {
                s.this.f8919b.g1(i6, 0, false);
            }
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f8927e;

        c(int i6, int i7) {
            this.f8926d = i6;
            this.f8927e = i7;
        }

        @Override // g4.e
        protected void a(View view) {
            s.this.f8920c.a();
            s.this.f8919b.k1(this.f8926d, this.f8927e);
        }
    }

    public s(ZIgnJ zIgnJ, C0226r c0226r) {
        super(zIgnJ);
        setOrientation(1);
        setBackgroundColor(Color.parseColor("#efefef"));
        this.f8919b = zIgnJ;
        this.f8920c = c0226r;
        setPadding(g4.h.r(2.0f), g4.h.r(6.0f), 0, g4.h.r(6.0f));
        f();
        g();
        h();
        i();
        j();
        k();
        l();
    }

    TextView a(LinearLayout linearLayout, String str, int i6) {
        TextView textViewC = g4.d.c(this.f8919b, i6, -16777216, str, 17);
        textViewC.setBackground(g4.h.f(0, Color.parseColor("#c0c0c0")));
        textViewC.setPadding(g4.h.r(5.0f), 0, g4.h.r(5.0f), 0);
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(-2, -1));
        return textViewC;
    }

    TextView b(LinearLayout linearLayout, String str, int i6, Class cls) {
        return c(linearLayout, str, i6, cls, -1);
    }

    TextView c(LinearLayout linearLayout, String str, int i6, Class cls, int i7) {
        TextView textViewA = a(linearLayout, str, i6);
        textViewA.setOnClickListener(new a(i7, cls));
        return textViewA;
    }

    LinearLayout d() {
        LinearLayout linearLayout = new LinearLayout(this.f8919b);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(32.0f)));
        return linearLayout;
    }

    TextView e(LinearLayout linearLayout, String str, int i6, int i7) {
        TextView textViewA = a(linearLayout, str, i6);
        textViewA.setOnClickListener(new b(i7));
        return textViewA;
    }

    void f() {
        LinearLayout linearLayoutD = d();
        e(linearLayoutD, "关 注", 20, 104);
        e(linearLayoutD, "盒 子", 20, 100);
        e(linearLayoutD, "我的盒子", 14, 101);
        b(linearLayoutD, "浏览记录", 14, NT2hO.class);
    }

    void g() {
        LinearLayout linearLayoutD = d();
        e(linearLayoutD, "短视频", 18, 2);
        e(linearLayoutD, "影视", 18, 4);
        m(linearLayoutD, "长视频", 18, 5, -1);
        m(linearLayoutD, "自拍", 14, 5, 7);
    }

    void h() {
        LinearLayout linearLayoutD = d();
        m(linearLayoutD, "动漫", 14, 5, 4);
        m(linearLayoutD, "直播", 14, 5, 1);
        m(linearLayoutD, "偷拍", 14, 5, 6);
        m(linearLayoutD, "无码", 14, 5, 2);
        m(linearLayoutD, "有码", 14, 5, 3);
        m(linearLayoutD, "欧美", 14, 5, 5);
    }

    void i() {
        LinearLayout linearLayoutD = d();
        m(linearLayoutD, "三级", 14, 5, 9);
        m(linearLayoutD, "asmr", 14, 5, 12);
        m(linearLayoutD, "电影", 14, 5, 10);
        m(linearLayoutD, "电视剧", 14, 5, 11);
        m(linearLayoutD, "其他", 14, 5, 8);
        b(linearLayoutD, "已解锁", 18, YWZxnhU.class);
    }

    void j() {
        LinearLayout linearLayoutD = d();
        e(linearLayoutD, "散图", 18, 1);
        m(linearLayoutD, "套图", 18, 6, -1);
        m(linearLayoutD, "网红/福利姬", 14, 6, 1);
        m(linearLayoutD, "国模/私拍", 14, 6, 2);
    }

    void k() {
        LinearLayout linearLayoutD = d();
        m(linearLayoutD, "日韩套图", 14, 6, 3);
        m(linearLayoutD, "欧美套图", 14, 6, 4);
        m(linearLayoutD, "漫画", 14, 6, 6);
        m(linearLayoutD, "其他", 14, 6, 5);
    }

    void l() {
        LinearLayout linearLayoutD = d();
        e(linearLayoutD, "小说", 18, 3);
        m(linearLayoutD, "语音", 18, 7, -1);
        m(linearLayoutD, "有声小说", 14, 7, 1);
        m(linearLayoutD, "性爱录音", 14, 7, 2);
    }

    TextView m(LinearLayout linearLayout, String str, int i6, int i7, int i8) {
        TextView textViewA = a(linearLayout, str, i6);
        textViewA.setOnClickListener(new c(i7, i8));
        return textViewA;
    }
}
