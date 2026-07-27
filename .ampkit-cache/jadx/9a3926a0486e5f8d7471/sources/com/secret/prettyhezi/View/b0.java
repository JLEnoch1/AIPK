package com.secret.prettyhezi.View;

import android.view.View;
import android.widget.LinearLayout;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends LinearLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[] f7974j = {2, 3, 100};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String[] f7975k = {"普通区", "精华区", "已解锁"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String[] f7976l = {"最新", "解锁量", "解锁率"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String[] f7977m = {"最新", "解锁量", "收藏量"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int[] f7978n = {0, 1, 2};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int[] f7979o = {0, 1, 2};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f7980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a0[] f7981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String[] f7982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f7983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f7984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f7985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f7986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    b f7987i;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7988d;

        a(int i6) {
            this.f7988d = i6;
        }

        @Override // g4.e
        public void a(View view) {
            b0.this.c(this.f7988d);
        }
    }

    public interface b {
        void a();

        void b(int i6, int i7);
    }

    public b0(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        this.f7983e = 0;
        this.f7984f = false;
        this.f7985g = 0;
        this.f7986h = 0;
        this.f7980b = yclh4J3zF;
        this.f7982d = i6 == 6 ? f7977m : f7976l;
        setOrientation(0);
        setGravity(1);
        this.f7981c = new a0[f7975k.length];
        boolean z5 = yclh4J3zF.o().x > g4.h.r(500.0f);
        int i7 = 0;
        while (true) {
            String[] strArr = f7975k;
            if (i7 >= strArr.length) {
                break;
            }
            this.f7981c[i7] = new a0(yclh4J3zF, strArr[i7]);
            addView(this.f7981c[i7], z5 ? new LinearLayout.LayoutParams(g4.h.r(120.0f), -1) : new LinearLayout.LayoutParams(0, -1, 1.0f));
            this.f7981c[i7].setOnClickListener(new a(i7));
            i7++;
        }
        b();
        int i8 = 0;
        while (true) {
            a0[] a0VarArr = this.f7981c;
            if (i8 >= a0VarArr.length) {
                return;
            }
            a0VarArr[i8].b(i8 == 0);
            i8++;
        }
    }

    public void a(int i6, int i7) {
        this.f7981c[0].c(i6 + HttpUrl.FRAGMENT_ENCODE_SET);
        this.f7981c[1].c(i7 + HttpUrl.FRAGMENT_ENCODE_SET);
    }

    void b() {
        this.f7985g = 0;
        this.f7986h = 0;
        this.f7981c[0].e(this.f7982d[f7978n[0]]);
        this.f7981c[1].e(this.f7982d[f7979o[this.f7986h]]);
    }

    void c(int i6) {
        int i7 = this.f7983e;
        if (i7 == i6) {
            if (i7 == 2) {
                this.f7987i.a();
            }
            d();
        } else {
            if (i6 == 2 && MainApplication.f6868r.r() == null) {
                this.f7980b.N0(CfTs9fWO.class);
                return;
            }
            int i8 = 0;
            while (true) {
                a0[] a0VarArr = this.f7981c;
                boolean z5 = true;
                if (i8 >= a0VarArr.length) {
                    break;
                }
                a0 a0Var = a0VarArr[i8];
                if (i6 != i8) {
                    z5 = false;
                }
                a0Var.b(z5);
                i8++;
            }
            b();
            if (i6 == 0) {
                this.f7984f = false;
            } else if (i6 == 1) {
                this.f7984f = true;
            }
            this.f7983e = i6;
        }
        this.f7987i.b(f7974j[this.f7983e], this.f7984f ? f7979o[this.f7986h] : f7978n[this.f7985g]);
    }

    void d() {
        a0 a0Var;
        String str;
        if (this.f7984f) {
            int i6 = this.f7986h + 1;
            this.f7986h = i6;
            int[] iArr = f7979o;
            if (i6 == iArr.length) {
                this.f7986h = 0;
            }
            a0Var = this.f7981c[1];
            str = this.f7982d[iArr[this.f7986h]];
        } else {
            int i7 = this.f7985g + 1;
            this.f7985g = i7;
            int[] iArr2 = f7978n;
            if (i7 == iArr2.length) {
                this.f7985g = 0;
            }
            a0Var = this.f7981c[0];
            str = this.f7982d[iArr2[this.f7985g]];
        }
        a0Var.e(str);
    }

    public void setListener(b bVar) {
        this.f7987i = bVar;
    }
}
