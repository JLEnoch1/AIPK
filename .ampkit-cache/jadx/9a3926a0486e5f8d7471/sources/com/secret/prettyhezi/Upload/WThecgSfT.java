package com.secret.prettyhezi.Upload;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.s;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.T02FXV;
import com.secret.prettyhezi.Upload.q;
import com.secret.prettyhezi.View.n;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class WThecgSfT extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7515r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7516s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int[] f7517t = {5, 2, 1, 6, 7, 3};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int[] f7518u = {R.string.LongVideos, R.string.ShortVideos, R.string.Images, R.string.Gallerys, R.string.Audios, R.string.Novels};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    h f7519v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7520w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    s f7521x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f7522y = 0;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            WThecgSfT.T0(WThecgSfT.this);
        }
    }

    class b implements n.b {
        b() {
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void a(int i6) {
            WThecgSfT wThecgSfT = WThecgSfT.this;
            h hVar = wThecgSfT.f7519v;
            if (hVar != null) {
                wThecgSfT.f7515r.removeView(hVar);
            }
            WThecgSfT wThecgSfT2 = WThecgSfT.this;
            WThecgSfT wThecgSfT3 = WThecgSfT.this;
            wThecgSfT2.f7519v = wThecgSfT3.new h(wThecgSfT3.f7517t[i6]);
            WThecgSfT wThecgSfT4 = WThecgSfT.this;
            wThecgSfT4.f7515r.addView(wThecgSfT4.f7519v, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void b(int i6) {
            h hVar = WThecgSfT.this.f7519v;
            if (hVar != null) {
                hVar.scrollTo(0, 0);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = new Intent("android.intent.action.PICK", WThecgSfT.this.f7522y == 7 ? MediaStore.Audio.Media.EXTERNAL_CONTENT_URI : MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
                if (WThecgSfT.this.f7522y == 2) {
                    intent.setType("video/*");
                }
                WThecgSfT.this.startActivityForResult(intent, 100);
            } catch (Exception unused) {
                WThecgSfT.this.z("系统错误，请换个手机试试或者反馈给管理员");
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WThecgSfT.this.Y0();
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        public void a(View view) {
            WThecgSfT wThecgSfT = WThecgSfT.this;
            wThecgSfT.f7522y = 2;
            wThecgSfT.W0();
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        public void a(View view) {
            WThecgSfT wThecgSfT = WThecgSfT.this;
            wThecgSfT.f7522y = 7;
            wThecgSfT.W0();
        }
    }

    class g extends Yclh4J3zF.s {
        g() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            double d6 = MainApplication.f6868r.r().integral.all;
            if (d6 >= 300.0d) {
                WThecgSfT.this.V0();
                return;
            }
            WThecgSfT.this.G("你的积分为" + g4.h.F(d6) + "，小于300积分，暂时不能上传", null, WThecgSfT.this.t0(R.string.IKnow), null, true);
        }
    }

    class h extends com.secret.prettyhezi.controls.PullToRefresh.h {
        int E;

        class a extends t.g {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f7530b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Yclh4J3zF yclh4J3zF, int i6) {
                super(yclh4J3zF);
                this.f7530b = i6;
            }

            @Override // com.secret.prettyhezi.t.g
            public void f(String str) {
                super.f(str);
                h.this.X();
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                q qVar = (q) com.secret.prettyhezi.f.d(str, q.class);
                if (qVar.code != 200) {
                    f(qVar.err);
                    return;
                }
                for (p pVar : qVar.data.items) {
                    pVar.f7620t = h.this.E;
                }
                h hVar = h.this;
                q.a aVar = qVar.data;
                hVar.h0(aVar.items, aVar.pages > this.f7530b);
            }
        }

        public h(int i6) {
            super(WThecgSfT.this);
            this.E = i6;
            this.f8383y.setDividerHeight(g4.h.r(0.5f));
            this.f8383y.setBackgroundColor(-1);
            V("暂无数据");
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.h
        public void b0(int i6) {
            com.secret.prettyhezi.j.o(v.f7323a + (com.secret.prettyhezi.g.b(this.E) + "/my/json?page=") + i6, true, new a(WThecgSfT.this, i6));
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.h
        public boolean d0() {
            return true;
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.h
        public boolean e0() {
            return false;
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.h
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public com.secret.prettyhezi.Upload.h Y(View view, p pVar) {
            com.secret.prettyhezi.Upload.h hVar = (view == null || !(view instanceof com.secret.prettyhezi.Upload.h)) ? new com.secret.prettyhezi.Upload.h(WThecgSfT.this) : (com.secret.prettyhezi.Upload.h) view;
            hVar.b(pVar);
            return hVar;
        }
    }

    public static void T0(Yclh4J3zF yclh4J3zF) {
        T02FXV.T0(yclh4J3zF, "上传说明", MainApplication.f6868r.p(17) + "help.html");
    }

    void U0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7516s = linearLayout;
        linearLayout.setBackgroundColor(Color.rgb(255, 255, 160));
        this.f7516s.setGravity(1);
        this.f7515r.addView(this.f7516s, new LinearLayout.LayoutParams(-1, -2));
    }

    void V0() {
        if (r.b() == null) {
            r.t();
        }
        s(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, new c());
    }

    void W0() {
        String str;
        String str2;
        s.a aVarGetItem = com.secret.prettyhezi.Server.s.GetItem(1L);
        if (aVarGetItem != null) {
            String str3 = aVarGetItem.name;
            str2 = aVarGetItem.content;
            str = str3;
        } else {
            str = "上传须知";
            str2 = str;
        }
        x xVarH = H(str, str2, "好的", new g(), true, 3);
        xVarH.b();
        xVarH.f8604f.setGravity(3);
    }

    void X0() {
        this.f7516s.removeAllViews();
        if (r.d()) {
            this.f7521x = new s(this);
            Y0();
            this.f7516s.addView(this.f7521x, new LinearLayout.LayoutParams(-1, -2));
            return;
        }
        this.f7521x = null;
        TextView textViewC = g4.d.c(this, 16, -16777216, "上传视频", 17);
        textViewC.setOnClickListener(new e());
        textViewC.setBackground(g4.h.d(g4.h.c(-1, 5.0f, -16776961, 1.0f), g4.h.c(-7829368, 5.0f, -16776961, 1.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(40.0f));
        int iR = g4.h.r(12.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        this.f7516s.addView(textViewC, layoutParams);
        TextView textViewC2 = g4.d.c(this, 16, -16777216, "上传语音", 17);
        textViewC2.setOnClickListener(new f());
        textViewC2.setBackground(g4.h.d(g4.h.c(-1, 5.0f, -16776961, 1.0f), g4.h.c(-7829368, 5.0f, -16776961, 1.0f)));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(40.0f));
        int iR2 = g4.h.r(12.0f);
        layoutParams2.bottomMargin = iR2;
        layoutParams2.topMargin = iR2;
        layoutParams2.leftMargin = g4.h.r(30.0f);
        this.f7516s.addView(textViewC2, layoutParams2);
    }

    void Y0() {
        if (this.f7521x == null || g4.h.j() != this) {
            return;
        }
        if (!r.d()) {
            X0();
        } else {
            this.f7521x.a();
            this.f7516s.postDelayed(new d(), 1000L);
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        if (i6 != 100) {
            super.onActivityResult(i6, i7, intent);
            return;
        }
        if (i7 == -1) {
            Uri data = intent.getData();
            String path = data.getPath();
            if (path == null || path.isEmpty() || !g4.c.e(path)) {
                Cursor cursorQuery = null;
                try {
                    try {
                        String[] strArr = {"_data"};
                        cursorQuery = getContentResolver().query(data, strArr, null, null, null);
                        cursorQuery.moveToFirst();
                        path = cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0]));
                        if (path == null || path.isEmpty() || !g4.c.e(path)) {
                            path = g4.g.b(this, data);
                        }
                    } catch (Exception unused) {
                        z("加载失败，请换个手机试试或者换个文件试试");
                        if (cursorQuery != null) {
                        }
                        if (path != null) {
                        }
                        z("加载失败，请换个手机试试或者换个文件试试");
                        return;
                    }
                    cursorQuery.close();
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (path != null || path.isEmpty() || !g4.c.e(path)) {
                z("加载失败，请换个手机试试或者换个文件试试");
                return;
            }
            Intent intent2 = new Intent(this, (Class<?>) FewY8G.class);
            Bundle bundle = new Bundle();
            bundle.putInt("type", this.f7522y);
            bundle.putString("path", path);
            intent2.putExtras(bundle);
            startActivity(intent2);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f7515r = linearLayoutC0;
        O(linearLayoutC0, t0(R.string.my_uploads), "上传说明", new a());
        U0();
        com.secret.prettyhezi.View.n nVar = new com.secret.prettyhezi.View.n(this, this.f7518u, new b());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(42.0f));
        layoutParams.topMargin = g4.h.r(1.0f);
        this.f7515r.addView(nVar, layoutParams);
        nVar.setCurrentTab(0);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        X0();
        if (this.f7520w) {
            h hVar = this.f7519v;
            if (hVar != null) {
                hVar.p(true, 0L);
            }
            this.f7520w = false;
        }
    }
}
