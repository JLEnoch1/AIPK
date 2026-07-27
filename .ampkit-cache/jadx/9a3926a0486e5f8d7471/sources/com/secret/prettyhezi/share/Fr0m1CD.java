package com.secret.prettyhezi.share;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.AmpQEoT;
import com.secret.prettyhezi.Registration.B8mgA;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.s;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.g;
import com.secret.prettyhezi.t;
import java.io.File;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class Fr0m1CD extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f8936r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    String f8937s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f8938t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    ScrollView f8939u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f8940v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f8941w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    LinearLayout f8942x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    LinearLayout f8943y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    q f8944z = null;
    boolean A = true;
    com.secret.prettyhezi.controls.g B = null;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            Fr0m1CD fr0m1CD = Fr0m1CD.this;
            fr0m1CD.A = true;
            fr0m1CD.h1(2);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            Fr0m1CD fr0m1CD = Fr0m1CD.this;
            fr0m1CD.A = false;
            fr0m1CD.h1(1);
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            Fr0m1CD fr0m1CD = Fr0m1CD.this;
            fr0m1CD.A = false;
            fr0m1CD.h1(2);
        }
    }

    class d implements g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f8949b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f8950c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8951d;

        d(String str, String str2, String str3, int i6) {
            this.f8948a = str;
            this.f8949b = str2;
            this.f8950c = str3;
            this.f8951d = i6;
        }

        @Override // com.secret.prettyhezi.controls.g.c
        public void a() {
            Fr0m1CD.this.z("下载失败，请稍后重试");
        }

        @Override // com.secret.prettyhezi.controls.g.c
        public void b() {
            if (!Fr0m1CD.m1(this.f8948a, this.f8949b, "123456")) {
                Fr0m1CD.this.q("压缩失败，请告知管理员");
                return;
            }
            g4.f.a().q("savedApkVersion", this.f8950c);
            Fr0m1CD fr0m1CD = Fr0m1CD.this;
            fr0m1CD.c1(this.f8951d, fr0m1CD.A ? this.f8949b : this.f8948a);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8953a;

        e(String str) {
            this.f8953a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "BeautyBox_" + g4.a.c() + ".apk";
            if (Fr0m1CD.this.A) {
                str = str + ".zip";
            }
            g4.c.c(str);
            if (!g4.c.b(this.f8953a, str)) {
                Fr0m1CD.this.q("保存失败");
                return;
            }
            Fr0m1CD.this.I("成功保存到" + str);
        }
    }

    class f implements g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f8955a;

        f(g.c cVar) {
            this.f8955a = cVar;
        }

        @Override // com.secret.prettyhezi.controls.g.c
        public void a() {
            Fr0m1CD fr0m1CD = Fr0m1CD.this;
            fr0m1CD.j(fr0m1CD.B);
            this.f8955a.a();
            Fr0m1CD.this.B = null;
        }

        @Override // com.secret.prettyhezi.controls.g.c
        public void b() {
            Fr0m1CD fr0m1CD = Fr0m1CD.this;
            fr0m1CD.j(fr0m1CD.B);
            this.f8955a.b();
            Fr0m1CD.this.B = null;
        }
    }

    class g extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Class f8957d;

        g(Class cls) {
            this.f8957d = cls;
        }

        @Override // g4.e
        public void a(View view) {
            if (this.f8957d == LtslwoLiN.class || !Fr0m1CD.this.Y()) {
                Fr0m1CD.this.N0(this.f8957d);
            }
        }
    }

    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        protected void a(View view) {
            Yclh4J3zF.g(Fr0m1CD.this.f8937s);
            Fr0m1CD.this.I("已复制到剪贴板");
        }
    }

    class i extends Yclh4J3zF.s {
        i() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
        }
    }

    class j extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.Fr0m1CD$j$a$a, reason: collision with other inner class name */
            class C0136a implements a.g {
                C0136a() {
                }

                @Override // com.secret.prettyhezi.Device.a.g
                public void a(String str) {
                    Fr0m1CD.this.Z0(true);
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                com.secret.prettyhezi.Device.a.b(Fr0m1CD.this, new C0136a());
            }
        }

        j() {
        }

        @Override // g4.e
        protected void a(View view) {
            if (Fr0m1CD.this.Y()) {
                return;
            }
            Fr0m1CD.this.C("确定花费1000积分申请专属安装包?", new a(), true);
        }
    }

    class k extends g4.e {
        k() {
        }

        @Override // g4.e
        protected void a(View view) {
            Fr0m1CD.this.l1();
        }
    }

    class l extends g4.e {

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                Fr0m1CD.this.Z0(false);
            }
        }

        l() {
        }

        @Override // g4.e
        protected void a(View view) {
            com.secret.prettyhezi.Device.a.b(Fr0m1CD.this, new a());
        }
    }

    class m extends t.g {
        m(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            Fr0m1CD.this.f8943y.removeAllViews();
            r rVar = (r) com.secret.prettyhezi.f.d(str, r.class);
            if (rVar.code != 200) {
                f(rVar.err);
                return;
            }
            Fr0m1CD fr0m1CD = Fr0m1CD.this;
            fr0m1CD.f8944z = rVar.data;
            fr0m1CD.g1();
        }
    }

    class n extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8968b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(Yclh4J3zF yclh4J3zF, boolean z5) {
            super(yclh4J3zF);
            this.f8968b = z5;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
            if (zVar.code != 200) {
                f(zVar.err);
                return;
            }
            if (this.f8968b) {
                MainApplication.f6868r.r().integral.all -= 1000.0d;
                MainApplication.f6868r.x();
                ZIgnJ.N.f8280r.j();
            }
            Fr0m1CD.this.i1();
        }
    }

    class o extends g4.e {
        o() {
        }

        @Override // g4.e
        public void a(View view) {
            Fr0m1CD fr0m1CD = Fr0m1CD.this;
            fr0m1CD.A = true;
            fr0m1CD.h1(1);
        }
    }

    static class p implements Serializable {
        public long created_at;
        public int status;
        public long updated_at;
        public String urlpath;
        public String version;

        p() {
        }
    }

    static class q implements Serializable {
        public p info;
        public boolean ishas;

        q() {
        }
    }

    static class r extends w {
        public q data;

        r() {
        }
    }

    static class s extends v.f {
        public String version = g4.a.c();
    }

    class t extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f8971a;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Bitmap f8973d;

            a(Bitmap bitmap) {
                this.f8973d = bitmap;
            }

            @Override // g4.e
            protected void a(View view) {
                Fr0m1CD.this.k(this.f8973d);
            }
        }

        public t(String str) {
            this.f8971a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            return com.secret.prettyhezi.share.a.a(this.f8971a, BitmapFactory.decodeResource(Fr0m1CD.this.getResources(), R.drawable.ic_launcher));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            Fr0m1CD.this.f8938t.removeAllViews();
            if (bitmap == null) {
                return;
            }
            View view = new View(Fr0m1CD.this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(200.0f));
            int iR = g4.h.r(16.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            Fr0m1CD.this.f8938t.addView(view, layoutParams);
            view.setBackground(new BitmapDrawable(bitmap));
            TextView textViewC = g4.d.c(Fr0m1CD.this, 12, -1, "保存二维码图片", 17);
            textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#111111"), 5.0f)));
            Fr0m1CD.this.f8938t.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(40.0f)));
            textViewC.setOnClickListener(new a(bitmap));
        }
    }

    static {
        File file = new File(g4.h.j().getFilesDir().getAbsolutePath() + File.separator + "share");
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    static String e1() {
        StringBuilder sb = new StringBuilder();
        sb.append(g4.h.j().getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("share");
        sb.append(str);
        sb.append("BeautyBox.apk");
        return sb.toString();
    }

    static String f1() {
        StringBuilder sb = new StringBuilder();
        sb.append(g4.h.j().getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("share");
        sb.append(str);
        sb.append("BeautyBox.zip");
        return sb.toString();
    }

    static boolean m1(String str, String str2, String str3) {
        g4.c.c(str2);
        e5.q qVar = new e5.q();
        qVar.w(f5.d.STORE);
        qVar.v(f5.c.FASTEST);
        qVar.x(true);
        qVar.y(f5.e.ZIP_STANDARD);
        try {
            new w4.a(str2, str3.toCharArray()).a(str, qVar);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void T0(String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/octet-stream");
        g4.c.m(str);
        intent.putExtra("android.intent.extra.STREAM", FileProvider.e(this, getPackageName() + ".fileprovider", new File(str)));
        try {
            startActivity(Intent.createChooser(intent, "Please choose the provider to share"));
        } catch (Exception unused) {
            q("分享失败");
        }
    }

    LinearLayout U0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        int iR = g4.h.r(80.0f);
        int iR2 = ((o().x - (iR * 4)) - g4.h.r(24.0f)) / 8;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iR, g4.h.r(40.0f));
        layoutParams.rightMargin = iR2;
        layoutParams.leftMargin = iR2;
        linearLayout.addView(b1(t0(R.string.InviteRecord), LtslwoLiN.class), layoutParams);
        linearLayout.addView(b1("注册码", B8mgA.class), layoutParams);
        linearLayout.addView(b1("出售注册码", AmpQEoT.class), layoutParams);
        return linearLayout;
    }

    LinearLayout V0(LinearLayout linearLayout, int i6) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        View view = new View(this);
        view.setBackground(g4.h.b(-16777216, 3.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(6.0f), g4.h.r(6.0f));
        layoutParams.rightMargin = g4.h.r(4.0f);
        layoutParams.topMargin = g4.h.r(5.0f);
        linearLayout2.addView(view, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(i6);
        linearLayout.addView(linearLayout2, layoutParams2);
        return linearLayout2;
    }

    void W0() {
        LinearLayout.LayoutParams layoutParams;
        TextView textViewA;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(g4.h.c(-1, 5.0f, Color.parseColor("#888888"), 1.0f));
        linearLayout.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        this.f8941w.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        s.a aVarGetItem = com.secret.prettyhezi.Server.s.GetItem(7L);
        if (aVarGetItem != null) {
            textViewA = g4.d.a(this, 12.0f, -16777216);
            textViewA.setText(Html.fromHtml(aVarGetItem.content));
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        } else {
            LinearLayout linearLayoutV0 = V0(linearLayout, 0);
            com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f(this);
            fVar.a("通过你的邀请码注册的用户，当该用户使用了注册码成为了正式会员时，系统将会赠送你", -16777216, 12.0f);
            fVar.a("1000积分", -65536, 12.0f);
            fVar.a(" + ", -16777216, 12.0f);
            fVar.a("一张权限卡", -65536, 12.0f);
            fVar.a("。", -16777216, 12.0f);
            fVar.b();
            fVar.f8440b.setLineSpacing(g4.h.r(2.0f), 1.0f);
            linearLayoutV0.addView(fVar.f8440b, new LinearLayout.LayoutParams(0, -2, 1.0f));
            LinearLayout linearLayoutV02 = V0(linearLayout, 6);
            com.secret.prettyhezi.controls.f fVar2 = new com.secret.prettyhezi.controls.f(this);
            fVar2.a("购买并使用了你的注册码的新用户，积分奖励分以下2种情况：\n", -16777216, 12.0f);
            fVar2.a("1) 新用户未填写邀请人，系统赠送你", -16777216, 12.0f);
            fVar2.a("1000积分", -65536, 12.0f);
            fVar2.a(" + ", -16777216, 12.0f);
            fVar2.a("一张权限卡", -65536, 12.0f);
            fVar2.a("。\n", -16777216, 12.0f);
            fVar2.a("2) 新用户填写的是别人的邀请码，你没有任何奖励。", Color.parseColor("#0036ff"), 12.0f);
            fVar2.a("\nPS：权限卡是24小时全站无限浏览卡", -16777216, 12.0f);
            fVar2.b();
            fVar2.f8440b.setLineSpacing(g4.h.r(2.0f), 1.0f);
            linearLayoutV02.addView(fVar2.f8440b, new LinearLayout.LayoutParams(0, -2, 1.0f));
            com.secret.prettyhezi.controls.f fVar3 = new com.secret.prettyhezi.controls.f(this);
            fVar3.a("另外，被邀请人消费的每一个积分，您将获得35%的积分提成和35%的推广贡献值，", -16777216, 12.0f);
            fVar3.a("例如：如果您邀请的用户开通了永久热门权限+永久精华权限，您将获得(26666+66666) *0.35 = 32666.2积分和32666.2的推广贡献值。", -16777216, 12.0f);
            fVar3.a("如果您邀请的用户解锁了一个内容花费", -16777216, 12.0f);
            fVar3.a("1积分", -65536, 12.0f);
            fVar3.a("，您将获得", -16777216, 12.0f);
            fVar3.a("0.35积分", -65536, 12.0f);
            fVar3.a("和", -16777216, 12.0f);
            fVar3.a("0.35的推广贡献值", -65536, 12.0f);
            fVar3.a("。所获得的积分，您可以自己用来兑换权限，也可以在积分交易市场转给需要的人。", -16777216, 12.0f);
            fVar3.b();
            fVar3.f8440b.setLineSpacing(g4.h.r(2.0f), 1.0f);
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = g4.h.r(6.0f);
            textViewA = fVar3.f8440b;
        }
        linearLayout.addView(textViewA, layoutParams);
    }

    void X0() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(14.0f);
        this.f8941w.addView(g4.d.b(this, 14.0f, -16777216, "我的专属安装包:"), layoutParams);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f8942x = linearLayout;
        linearLayout.setOrientation(1);
        this.f8942x.setGravity(1);
        this.f8942x.setPadding(g4.h.r(6.0f), g4.h.r(10.0f), g4.h.r(6.0f), g4.h.r(16.0f));
        this.f8942x.setBackground(g4.h.c(-1, 5.0f, Color.parseColor("#888888"), 1.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(6.0f);
        this.f8941w.addView(this.f8942x, layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.f8943y = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f8943y.setGravity(1);
        this.f8942x.addView(this.f8943y, new LinearLayout.LayoutParams(-1, -2));
        if (MainApplication.f6868r.r().grade > 0) {
            i1();
        } else {
            g1();
        }
        TextView textViewB = g4.d.b(this, 14.0f, -65536, "加密压缩包解压密码为: 123456");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = g4.h.r(20.0f);
        layoutParams3.bottomMargin = g4.h.r(10.0f);
        this.f8942x.addView(textViewB, layoutParams3);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(17);
        this.f8942x.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(38.0f));
        layoutParams4.rightMargin = g4.h.r(20.0f);
        TextView textViewA1 = a1("分享加密安装包给朋友");
        linearLayout3.addView(textViewA1, layoutParams4);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(38.0f));
        TextView textViewA12 = a1("保存加密安装包到手机");
        linearLayout3.addView(textViewA12, layoutParams5);
        textViewA1.setOnClickListener(new o());
        textViewA12.setOnClickListener(new a());
        TextView textViewB2 = g4.d.b(this, 14.0f, -65536, "为了安全起见，大家尽量使用上面导出的加密安装包，如果不会用或者其他问题，才尝试使用下面按钮导出的未加密码的apk安装包");
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = g4.h.r(40.0f);
        layoutParams6.bottomMargin = g4.h.r(10.0f);
        this.f8942x.addView(textViewB2, layoutParams6);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(17);
        this.f8942x.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(38.0f));
        layoutParams7.rightMargin = g4.h.r(20.0f);
        TextView textViewA13 = a1("分享apk安装包给朋友");
        linearLayout4.addView(textViewA13, layoutParams7);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(38.0f));
        TextView textViewA14 = a1("保存apk安装包到手机");
        linearLayout4.addView(textViewA14, layoutParams8);
        textViewA13.setOnClickListener(new b());
        textViewA14.setOnClickListener(new c());
    }

    void Y0() {
        String str;
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR == null || (str = a0VarR.sharehash) == null || a0VarR.shareurl == null || str.isEmpty() || a0VarR.shareurl.isEmpty()) {
            return;
        }
        this.f8937s = MainApplication.f6868r.r().shareurl + "/?t=" + MainApplication.f6868r.r().sharehash;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackground(g4.h.c(-1, 5.0f, Color.parseColor("#888888"), 1.0f));
        linearLayout.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        this.f8941w.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB = g4.d.b(this, 12.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET);
        textViewB.setText("我的邀请链接：" + this.f8937s);
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC = g4.d.c(this, 12, -1, "复制链接", 17);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#111111"), 5.0f)));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(66.0f), g4.h.r(40.0f)));
        textViewC.setOnClickListener(new h());
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.f8938t = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f8938t.setGravity(1);
        this.f8941w.addView(this.f8938t, new LinearLayout.LayoutParams(-1, -2));
        new t(this.f8937s).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    void Z0(boolean z5) {
        if (z5 && MainApplication.f6868r.r().integral.all < 1000.0d) {
            q("积分不够");
            return;
        }
        com.secret.prettyhezi.j.r(v.f7323a + "user/apk/new/json", new s(), true, new n(this, z5));
    }

    TextView a1(String str) {
        TextView textViewC = g4.d.c(this, 11, -1, str, 17);
        new LinearLayout.LayoutParams(g4.h.r(140.0f), g4.h.r(38.0f));
        textViewC.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        return textViewC;
    }

    TextView b1(String str, Class cls) {
        TextView textViewC = g4.d.c(this, str.length() <= 4 ? 12 : 11, -1, str, 17);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#111111"), 5.0f)));
        if (cls != null) {
            textViewC.setOnClickListener(new g(cls));
        }
        return textViewC;
    }

    void c1(int i6, String str) {
        if (i6 == 1) {
            k1(str);
        } else {
            j1(str);
        }
    }

    void d1(String str, g.c cVar) {
        g4.c.c(str);
        q qVar = this.f8944z;
        if (qVar != null && qVar.ishas) {
            p pVar = qVar.info;
            if (pVar.status == 1) {
                com.secret.prettyhezi.controls.g gVar = new com.secret.prettyhezi.controls.g(this, MainApplication.f6868r.s(pVar.urlpath), str, new f(cVar));
                this.B = gVar;
                y(gVar, null, false);
                return;
            }
        }
        g4.a.a(this, str, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void g1() {
        TextView textViewC;
        View.OnClickListener jVar;
        q qVar;
        q qVar2 = this.f8944z;
        if (qVar2 == null || !qVar2.ishas) {
            textViewC = g4.d.c(this, 12, -1, "申请我的专属安装包", 17);
            textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#111111"), 5.0f)));
            this.f8943y.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(140.0f), g4.h.r(40.0f)));
            jVar = new j();
        } else if (qVar2.info.status == 0) {
            textViewC = g4.d.c(this, 12, -1, "专属安装包正在等待生成", 17);
            textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#888888"), 5.0f), g4.h.b(Color.parseColor("#888888"), 5.0f)));
            this.f8943y.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(140.0f), g4.h.r(40.0f)));
            jVar = new k();
        } else {
            if (this.f8944z.info.version.equals(g4.a.c())) {
                this.f8943y.addView(g4.d.c(this, 14, -16777216, "你的最新专属安装包已生成", 17), new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
                qVar = this.f8944z;
                if (qVar != null || !qVar.ishas) {
                    LinearLayout linearLayoutV0 = V0(this.f8943y, 12);
                    com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f(this);
                    fVar.a("开通专属安装包需要花费", -16777216, 12.0f);
                    fVar.a("1000积分", -65536, 12.0f);
                    fVar.a("，申请后请等待系统打包完成", -16777216, 12.0f);
                    fVar.b();
                    fVar.f8440b.setLineSpacing(g4.h.r(2.0f), 1.0f);
                    linearLayoutV0.addView(fVar.f8440b, new LinearLayout.LayoutParams(0, -2, 1.0f));
                }
                LinearLayout linearLayoutV02 = V0(this.f8943y, 6);
                com.secret.prettyhezi.controls.f fVar2 = new com.secret.prettyhezi.controls.f(this);
                fVar2.a("使用专属安装包安装的新用户，自动填写您的邀请码。", -65536, 12.0f);
                fVar2.b();
                fVar2.f8440b.setLineSpacing(g4.h.r(2.0f), 1.0f);
                linearLayoutV02.addView(fVar2.f8440b, new LinearLayout.LayoutParams(0, -2, 1.0f));
                V0(this.f8943y, 6).addView(g4.d.b(this, 12.0f, -16777216, "版本更新后请更新您的专属包"), new LinearLayout.LayoutParams(-1, -2));
                V0(this.f8943y, 6).addView(g4.d.b(this, 12.0f, -16777216, "推荐使用以下方式下载分享安装包(申请专属安装包后，以下下载自动替换为专属安装包下载)"), new LinearLayout.LayoutParams(-1, -2));
            }
            textViewC = g4.d.c(this, 12, -1, "免费升级专属安装包", 17);
            textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#111111"), 5.0f)));
            this.f8943y.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(140.0f), g4.h.r(40.0f)));
            jVar = new l();
        }
        textViewC.setOnClickListener(jVar);
        qVar = this.f8944z;
        if (qVar != null) {
            LinearLayout linearLayoutV03 = V0(this.f8943y, 12);
            com.secret.prettyhezi.controls.f fVar3 = new com.secret.prettyhezi.controls.f(this);
            fVar3.a("开通专属安装包需要花费", -16777216, 12.0f);
            fVar3.a("1000积分", -65536, 12.0f);
            fVar3.a("，申请后请等待系统打包完成", -16777216, 12.0f);
            fVar3.b();
            fVar3.f8440b.setLineSpacing(g4.h.r(2.0f), 1.0f);
            linearLayoutV03.addView(fVar3.f8440b, new LinearLayout.LayoutParams(0, -2, 1.0f));
        }
        LinearLayout linearLayoutV022 = V0(this.f8943y, 6);
        com.secret.prettyhezi.controls.f fVar22 = new com.secret.prettyhezi.controls.f(this);
        fVar22.a("使用专属安装包安装的新用户，自动填写您的邀请码。", -65536, 12.0f);
        fVar22.b();
        fVar22.f8440b.setLineSpacing(g4.h.r(2.0f), 1.0f);
        linearLayoutV022.addView(fVar22.f8440b, new LinearLayout.LayoutParams(0, -2, 1.0f));
        V0(this.f8943y, 6).addView(g4.d.b(this, 12.0f, -16777216, "版本更新后请更新您的专属包"), new LinearLayout.LayoutParams(-1, -2));
        V0(this.f8943y, 6).addView(g4.d.b(this, 12.0f, -16777216, "推荐使用以下方式下载分享安装包(申请专属安装包后，以下下载自动替换为专属安装包下载)"), new LinearLayout.LayoutParams(-1, -2));
    }

    void h1(int i6) {
        String strC = g4.a.c();
        String strI = g4.f.a().i("savedApkVersion", HttpUrl.FRAGMENT_ENCODE_SET);
        String strE1 = e1();
        String strF1 = f1();
        q qVar = this.f8944z;
        if (qVar != null && qVar.ishas) {
            p pVar = qVar.info;
            if (pVar.status == 0) {
                l1();
                return;
            }
            if (!strC.equals(pVar.version)) {
                A("请先升级专属安装包");
                return;
            }
            strC = strC + "_" + MainApplication.f6868r.r().sharehash;
        }
        String str = strC;
        if (!strI.isEmpty() && !str.equals(strI)) {
            g4.c.c(strE1);
            g4.c.c(strF1);
            g4.f.a().k("savedApkVersion");
        }
        if (!strI.equals(str) || !g4.c.e(strF1) || !g4.c.e(strE1)) {
            d1(strE1, new d(strE1, strF1, str, i6));
            return;
        }
        if (this.A) {
            strE1 = strF1;
        }
        c1(i6, strE1);
    }

    void i1() {
        J0();
        com.secret.prettyhezi.j.o(v.f7323a + "user/apk/status/json", true, new m(this));
    }

    void j1(String str) {
        s(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, new e(str));
    }

    void k1(String str) {
        T0(str);
    }

    void l1() {
        G("专属安装包正在打包, 请等待打包完成", null, t0(R.string.IKnow), new i(), false);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (MainApplication.f6868r.r() == null) {
            N0(CfTs9fWO.class);
            finish();
            return;
        }
        LinearLayout linearLayoutD0 = D0();
        this.f8936r = linearLayoutD0;
        linearLayoutD0.setGravity(1);
        N(this.f8936r, t0(R.string.Share));
        LinearLayout linearLayoutE = e(this.f8936r);
        this.f8941w = linearLayoutE;
        this.f8939u = (ScrollView) linearLayoutE.getParent();
        this.f8941w.setGravity(1);
        this.f8941w.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(20.0f));
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, "亲爱的 " + MainApplication.f6868r.r().nickname + ":\n\t\t\t\t首先感谢您对BeautyBox的认可。\n\t\t\t\t将BeautyBox分享给更多的人，意味着更多的资源被发掘出来，更多的盒子被创建，以及更多的关注以鼓励那些创建盒子的人们。");
        textViewB.setBackground(g4.h.c(-1, 5.0f, Color.parseColor("#888888"), 1.0f));
        textViewB.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        textViewB.setLineSpacing((float) g4.h.r(4.0f), 1.0f);
        this.f8941w.addView(textViewB, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayoutU0 = U0();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(16.0f);
        layoutParams.topMargin = iR;
        layoutParams.bottomMargin = iR;
        this.f8941w.addView(linearLayoutU0, layoutParams);
        Y0();
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(14.0f);
        layoutParams2.bottomMargin = g4.h.r(6.0f);
        TextView textViewB2 = g4.d.b(this, 14.0f, -16777216, "赚取积分规则:");
        this.f8940v = textViewB2;
        this.f8941w.addView(textViewB2, layoutParams2);
        W0();
        X0();
    }
}
