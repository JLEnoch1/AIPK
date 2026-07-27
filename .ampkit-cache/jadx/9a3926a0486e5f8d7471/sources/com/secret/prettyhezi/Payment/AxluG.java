package com.secret.prettyhezi.Payment;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class AxluG extends QxCkV {
    g4.e A = new e();
    View B = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f7012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f7013s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7014t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinearLayout f7015u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Switch f7016v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f7017w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Bitmap f7018x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextView f7019y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    TextView f7020z;

    class a extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f7021a;

        /* JADX INFO: renamed from: com.secret.prettyhezi.Payment.AxluG$a$a, reason: collision with other inner class name */
        class C0091a implements a.g {
            C0091a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                a aVar = a.this;
                AxluG.this.W0(aVar.f7021a);
            }
        }

        a(boolean z5) {
            this.f7021a = z5;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.Device.a.h();
            com.secret.prettyhezi.Device.a.b(AxluG.this, new C0091a());
        }
    }

    class b implements t.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.Payment.b f7024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7025b;

        b(com.secret.prettyhezi.Payment.b bVar, boolean z5) {
            this.f7024a = bVar;
            this.f7025b = z5;
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            this.f7024a.status = this.f7025b ? 1 : 0;
            AxluG.this.c1();
        }
    }

    class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            AxluG.this.Z0(z5);
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            AxluG.this.Y0();
        }
    }

    class e extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                AxluG.this.U0();
            }
        }

        e() {
        }

        @Override // g4.e
        protected void a(View view) {
            AxluG.this.C("请上传" + com.secret.prettyhezi.Payment.d.b(AxluG.this.f7012r) + "的收款码", new a(), true);
        }
    }

    class f implements Yclh4J3zF.r {
        f() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.r
        public void a() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.r
        public void b(Bitmap bitmap) {
            if (bitmap.getWidth() > 1024 || bitmap.getHeight() > 1100) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 2, bitmap.getHeight() / 2, false);
                bitmap.recycle();
                bitmap = bitmapCreateScaledBitmap;
            }
            AxluG.this.K0("正在识别二维码");
            AxluG.this.new o(bitmap).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    class g implements a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7032a;

        g(String str) {
            this.f7032a = str;
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            AxluG.this.X0(this.f7032a);
        }
    }

    class h implements t.f {
        h() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            AxluG.this.finish();
        }
    }

    class i implements t.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.Payment.b f7035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7036b;

        i(com.secret.prettyhezi.Payment.b bVar, String str) {
            this.f7035a = bVar;
            this.f7036b = str;
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            this.f7035a.account = this.f7036b;
            AxluG.this.I("已保存");
            AxluG.this.c1();
        }
    }

    class j extends Yclh4J3zF.s {

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                AxluG.this.V0();
            }
        }

        j() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.Device.a.h();
            com.secret.prettyhezi.Device.a.b(AxluG.this, new a());
        }
    }

    class k implements t.f {
        k() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            AxluG.this.finish();
        }
    }

    static class l extends v.f {
        String account;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f7041t;

        l(int i6, String str) {
            this.f7041t = i6;
            this.account = str;
        }
    }

    static class m extends v.f {
        String account;

        m(String str) {
            this.account = str;
        }
    }

    class n extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f7042a;

        public n(String str) {
            this.f7042a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            AxluG axluG = AxluG.this;
            return com.secret.prettyhezi.share.a.a(this.f7042a, BitmapFactory.decodeResource(axluG.getResources(), axluG.f7012r == 2 ? R.drawable.wx : R.drawable.ali));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            AxluG.this.k0();
            AxluG.this.b1(bitmap);
        }
    }

    class o extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Bitmap f7044a;

        class a implements x.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f7046a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f7047b;

            a(x xVar, String str) {
                this.f7046a = xVar;
                this.f7047b = str;
            }

            @Override // com.secret.prettyhezi.controls.x.c
            public void a(int i6) {
                if (AxluG.this.j(this.f7046a) && i6 == 1) {
                    AxluG.this.a1(this.f7047b);
                }
            }
        }

        public o(Bitmap bitmap) {
            this.f7044a = bitmap;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Void... voidArr) {
            return com.secret.prettyhezi.Payment.a.c(this.f7044a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            AxluG axluG;
            String str2;
            AxluG.this.k0();
            if (str == null || str.length() == 0) {
                axluG = AxluG.this;
                str2 = "识别不到收款码";
            } else if (AxluG.this.f7012r == 2 && !com.secret.prettyhezi.Payment.a.b(str)) {
                axluG = AxluG.this;
                str2 = "请上传微信收款码";
            } else if (AxluG.this.f7012r != 1 || com.secret.prettyhezi.Payment.a.a(str)) {
                AxluG axluG2 = AxluG.this;
                if (axluG2.f7013s == 0 || !com.secret.prettyhezi.Payment.d.a(axluG2.f7012r).account.equals(str)) {
                    AxluG.this.f7018x = this.f7044a;
                    x xVar = new x(AxluG.this);
                    ImageView imageView = new ImageView(AxluG.this);
                    imageView.setImageBitmap(AxluG.this.f7018x);
                    xVar.h("上传此收款码？", imageView, 16);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                    int iR = g4.h.r(200.0f);
                    layoutParams.height = iR;
                    layoutParams.width = iR;
                    imageView.setLayoutParams(layoutParams);
                    xVar.d(new String[]{AxluG.this.t0(R.string.cancel), AxluG.this.t0(R.string.ok)}, new a(xVar, str));
                    AxluG.this.y(xVar, null, false);
                    return;
                }
                axluG = AxluG.this;
                str2 = "请上传不同的收款码";
            } else {
                axluG = AxluG.this;
                str2 = "请上传支付宝收款码";
            }
            axluG.z(str2);
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(-1);
        this.f7015u.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        z zVar = new z(this, com.secret.prettyhezi.Payment.d.c(this.f7012r));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(36.0f), g4.h.r(36.0f));
        layoutParams.leftMargin = g4.h.r(12.0f);
        layoutParams.rightMargin = g4.h.r(8.0f);
        linearLayout.addView(zVar, layoutParams);
        linearLayout.addView(g4.d.b(this, 16.0f, -16777216, com.secret.prettyhezi.Payment.d.b(this.f7012r) + "收款码"), new LinearLayout.LayoutParams(0, -2, 1.0f));
        com.secret.prettyhezi.Payment.b bVarA = com.secret.prettyhezi.Payment.d.a(this.f7012r);
        if (bVarA != null) {
            TextView textViewB = g4.d.b(this, 14.0f, -16777216, bVarA.status == 0 ? "启用" : "已启用");
            this.f7017w = textViewB;
            linearLayout.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
            Switch r6 = new Switch(this);
            this.f7016v = r6;
            r6.setBackgroundColor(-1);
            this.f7016v.setChecked(bVarA.status == 1);
            this.f7016v.setTextSize(16.0f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(50.0f), g4.h.r(24.0f));
            layoutParams2.rightMargin = g4.h.r(12.0f);
            linearLayout.addView(this.f7016v, layoutParams2);
            this.f7016v.setOnCheckedChangeListener(new c());
        }
        W(this.f7015u, Color.parseColor("#cccccc"), 0.5f, 0, 0);
    }

    void U0() {
        w(new f());
    }

    void V0() {
        com.secret.prettyhezi.j.r(v.f7323a + "user/payment/json?ac=del&id=" + com.secret.prettyhezi.Payment.d.a(this.f7012r).id, new v.f(), true, new t.e(this, new k()));
    }

    void W0(boolean z5) {
        com.secret.prettyhezi.Payment.b bVarA = com.secret.prettyhezi.Payment.d.a(this.f7012r);
        StringBuilder sb = new StringBuilder();
        sb.append(v.f7323a);
        sb.append("user/payment/json?ac=status&id=");
        sb.append(bVarA.id);
        sb.append("&t=");
        sb.append(z5 ? "1" : "0");
        com.secret.prettyhezi.j.r(sb.toString(), new v.f(), true, new t.e(this, new b(bVarA, z5)));
    }

    void X0(String str) {
        com.secret.prettyhezi.Payment.b bVarA = com.secret.prettyhezi.Payment.d.a(this.f7012r);
        if (bVarA == null) {
            com.secret.prettyhezi.j.r(v.f7323a + "user/payment/json?ac=new", new l(this.f7012r, str), true, new t.e(this, new h()));
            return;
        }
        com.secret.prettyhezi.j.r(v.f7323a + "user/payment/json?ac=edit&id=" + bVarA.id, new m(str), true, new t.e(this, new i(bVarA, str)));
    }

    void Y0() {
        C("删除当前收款码？", new j(), false);
    }

    void Z0(boolean z5) {
        this.f7016v.setChecked(com.secret.prettyhezi.Payment.d.a(this.f7012r).status == 1);
        StringBuilder sb = new StringBuilder();
        sb.append(z5 ? "启用" : "停用");
        sb.append(com.secret.prettyhezi.Payment.d.b(this.f7012r));
        sb.append("收款?");
        C(sb.toString(), new a(z5), false);
    }

    void a1(String str) {
        com.secret.prettyhezi.Device.a.h();
        com.secret.prettyhezi.Device.a.b(this, new g(str));
    }

    void b1(Bitmap bitmap) {
        if (bitmap == null) {
            View view = this.B;
            if (view != null) {
                this.f7015u.removeView(view);
                this.B = null;
                return;
            }
            return;
        }
        if (this.B == null) {
            this.B = new View(this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(200.0f));
            int iR = g4.h.r(20.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            this.f7015u.addView(this.B, 2, layoutParams);
            this.B.setOnClickListener(this.A);
        }
        this.B.setBackground(new BitmapDrawable(bitmap));
    }

    void c1() {
        this.f7015u.removeAllViews();
        this.B = null;
        T0();
        this.f7013s = com.secret.prettyhezi.Payment.d.d(this.f7012r);
        LinearLayout linearLayout = this.f7015u;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7013s == 0 ? "上传" : "更换");
        sb.append(com.secret.prettyhezi.Payment.d.b(this.f7012r));
        sb.append("收款码");
        TextView textViewV = V(linearLayout, sb.toString(), 30, 40);
        this.f7019y = textViewV;
        textViewV.setOnClickListener(this.A);
        if (this.f7013s != 0) {
            TextView textViewV2 = V(this.f7015u, "删除收款码", 30, 40);
            this.f7020z = textViewV2;
            textViewV2.setBackground(g4.h.e(Yclh4J3zF.g0(Color.parseColor("#888888"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#333333"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#888888"), 2.5f)));
            this.f7020z.setOnClickListener(new d());
            K0("正在加载收款码图片");
            new n(com.secret.prettyhezi.Payment.d.a(this.f7012r).account).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7012r = extras.getInt("type");
        }
        LinearLayout linearLayoutD0 = D0();
        this.f7014t = linearLayoutD0;
        N(linearLayoutD0, "收款方式设置");
        W(this.f7014t, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(this.f7014t);
        this.f7015u = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7015u.setPadding(0, 0, 0, g4.h.r(30.0f));
        this.f7015u.setBackgroundColor(-1);
        c1();
    }
}
