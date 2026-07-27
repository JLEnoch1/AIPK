package com.secret.prettyhezi.View;

import android.app.AlertDialog;
import android.graphics.Color;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.NT2hO;
import com.secret.prettyhezi.NoVpG;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.UeNRoK;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class e extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.secret.prettyhezi.Server.d f8020m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Yclh4J3zF f8021n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout f8022o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.secret.prettyhezi.controls.r f8023p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f8024q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f8025r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RelativeLayout f8026s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private g f8027t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p f8028u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LinearLayout f8029v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    View.OnClickListener f8030w;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            e.this.t();
        }
    }

    class b extends g4.e {

        class a implements t.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f8033a;

            a(View view) {
                this.f8033a = view;
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                this.f8033a.setVisibility(8);
                MainApplication.f6868r.r().integral.all -= (double) MainApplication.f6868r.j();
                MainApplication.f6868r.x();
                ZIgnJ.N.f8280r.j();
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            com.secret.prettyhezi.t.b(e.this.f8020m.id, e.this.f8021n, new a(view));
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            e.this.f8021n.P0(UeNRoK.class, e.this.f8020m.id, 1);
        }
    }

    class d implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f8036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f8037b;

        class a implements t.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f8039a;

            a(String str) {
                this.f8039a = str;
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                e.this.f8020m.na = this.f8039a;
                e.this.f8025r.setText(this.f8039a);
            }
        }

        d(com.secret.prettyhezi.controls.x xVar, EditText editText) {
            this.f8036a = xVar;
            this.f8037b = editText;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            Object tag = this.f8036a.getTag();
            if (tag == null) {
                return;
            }
            this.f8036a.setTag(null);
            ((AlertDialog) tag).dismiss();
            if (i6 == 1) {
                String strTrim = this.f8037b.getText().toString().trim();
                if (strTrim.length() <= 0 || strTrim.equals(e.this.f8020m.na)) {
                    return;
                }
                e.this.f8021n.J0();
                com.secret.prettyhezi.Server.v.t(e.this.f8020m.id, strTrim, new t.e(e.this.f8021n, new a(strTrim)));
            }
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.View.e$e, reason: collision with other inner class name */
    class C0123e extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: com.secret.prettyhezi.View.e$e$a */
        class a implements a.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.View.e$e$a$a, reason: collision with other inner class name */
            class C0124a implements t.f {
                C0124a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    e.this.j().z(e.this.f8020m, e.this);
                    a0.a aVar = MainApplication.f6868r.r().count;
                    aVar.box--;
                    MainApplication.f6868r.x();
                    ZIgnJ.N.f8280r.j();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                com.secret.prettyhezi.t.a(e.this.f8020m.id, e.this.f8021n, new C0124a());
            }
        }

        /* JADX INFO: renamed from: com.secret.prettyhezi.View.e$e$b */
        class b implements t.f {
            b() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                e.this.j().z(e.this.f8020m, e.this);
            }
        }

        C0123e() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            e eVar = e.this;
            if (eVar.f8159c) {
                com.secret.prettyhezi.Device.a.b(eVar.f8021n, new a());
            } else {
                com.secret.prettyhezi.t.f(eVar.f8020m.id, e.this.f8021n, new b());
            }
        }
    }

    public e(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, i6);
        this.f8029v = null;
        this.f8030w = new c();
        this.f8021n = yclh4J3zF;
        RelativeLayout relativeLayout = new RelativeLayout(yclh4J3zF);
        this.f8022o = relativeLayout;
        addView(relativeLayout, new LinearLayout.LayoutParams(i6, 100));
        com.secret.prettyhezi.controls.r rVar = new com.secret.prettyhezi.controls.r(yclh4J3zF, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f8023p = rVar;
        this.f8022o.addView(rVar, new RelativeLayout.LayoutParams(-1, -1));
        this.f8023p.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f8023p.setOnClickListener(new a());
        TextView textViewC = g4.d.c(yclh4J3zF, 12, -1, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f8024q = textViewC;
        textViewC.setPadding(g4.h.r(2.0f), 0, g4.h.r(2.0f), 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(16.0f));
        layoutParams.addRule(12, -1);
        layoutParams.addRule(11, -1);
        this.f8022o.addView(this.f8024q, layoutParams);
        this.f8024q.setOnClickListener(this.f8030w);
        RelativeLayout relativeLayout2 = new RelativeLayout(yclh4J3zF);
        this.f8026s = relativeLayout2;
        addView(relativeLayout2, new LinearLayout.LayoutParams(-1, g4.h.r(46.0f)));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        this.f8026s.addView(linearLayout, new RelativeLayout.LayoutParams(-1, -1));
        int iR = g4.h.r(8.0f);
        TextView textViewC2 = g4.d.c(yclh4J3zF, 14, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        this.f8025r = textViewC2;
        textViewC2.setPadding(iR, 0, g4.h.r(2.0f), 0);
        this.f8025r.setSingleLine();
        linearLayout.addView(this.f8025r, new LinearLayout.LayoutParams(-2, g4.h.r(20.0f)));
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(19);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g4.h.r(26.0f));
        layoutParams2.leftMargin = iR;
        linearLayout.addView(linearLayout2, layoutParams2);
        this.f8027t = new g(yclh4J3zF);
        this.f8028u = new p(yclh4J3zF, R.drawable.ic_add);
        linearLayout2.addView(this.f8027t, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = g4.h.r(10.0f);
        linearLayout2.addView(this.f8028u, layoutParams3);
        this.f8028u.setOnClickListener(this.f8030w);
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        int i6;
        this.f8020m = (com.secret.prettyhezi.Server.d) nVar;
        this.f8023p.setBackgroundColor(Color.parseColor("#cccccc"));
        com.secret.prettyhezi.Server.l lVar = this.f8020m.co;
        if (lVar != null) {
            this.f8023p.b(lVar.f7319p);
        }
        com.secret.prettyhezi.Server.l lVar2 = this.f8020m.co;
        this.f8158b = (lVar2 == null || (i6 = lVar2.f7320w) < 1) ? g4.h.r(40.0f) : (lVar2.f7318h * this.f8160d) / i6;
        this.f8022o.setLayoutParams(new LinearLayout.LayoutParams(this.f8160d, this.f8158b));
        this.f8024q.setText(this.f8020m.tj.fc + this.f8021n.t0(R.string.followers));
        this.f8025r.setText(this.f8020m.na);
        this.f8027t.c(this.f8020m.tj.cc);
        this.f8028u.a(Integer.toString(this.f8020m.tj.fc));
        this.f8158b += g4.h.r(46.0f);
        if (this.f8159c) {
            this.f8162f = true;
        }
    }

    @Override // com.secret.prettyhezi.View.u
    public RelativeLayout getTopRelativeLayout() {
        return this.f8022o;
    }

    @Override // com.secret.prettyhezi.View.u
    public View i() {
        return this.f8159c ? d() : c();
    }

    @Override // com.secret.prettyhezi.View.u
    public void k() {
        if (this.f8021n instanceof NT2hO) {
            super.k();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8159c ? "删除盒子将扣除用户关注盒子所获得的积分，确定删除" : this.f8021n.t0(R.string.UnfollowBox));
        sb.append("：");
        sb.append(this.f8020m.na);
        sb.append("?");
        this.f8021n.C(sb.toString(), new C0123e(), true);
    }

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
    @Override // com.secret.prettyhezi.View.u
    public void l() {
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this.f8021n);
        xVar.f(this.f8021n.t0(R.string.ChangeBoxName));
        LinearLayout linearLayout = new LinearLayout(this.f8021n);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), 0);
        EditText editText = new EditText(getContext());
        editText.setTextSize(16.0f);
        editText.setTextColor(-16777216);
        editText.setPadding(g4.h.r(4.0f), g4.h.r(6.0f), g4.h.r(4.0f), g4.h.r(6.0f));
        editText.setGravity(16);
        editText.setBackground(g4.h.c(Color.parseColor("#f2f2f2"), 4.0f, Color.parseColor("#888888"), 1.0f));
        editText.setText(this.f8020m.na);
        com.secret.prettyhezi.controls.j.a(editText, 10, 7);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(160.0f), g4.h.r(40.0f));
        layoutParams.topMargin = g4.h.r(10.0f);
        layoutParams.bottomMargin = g4.h.r(4.0f);
        linearLayout.addView(editText, layoutParams);
        xVar.e(linearLayout);
        xVar.d(new String[]{this.f8021n.t0(R.string.cancel), this.f8021n.t0(R.string.ok)}, new d(xVar, editText));
        this.f8021n.y(xVar, null, true);
    }

    void s() {
        LinearLayout linearLayout = this.f8029v;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            return;
        }
        Yclh4J3zF yclh4J3zFJ = g4.h.j();
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zFJ);
        this.f8029v = linearLayout2;
        linearLayout2.setGravity(17);
        this.f8029v.setOrientation(1);
        this.f8029v.setPadding(g4.h.r(6.0f), g4.h.r(2.0f), g4.h.r(6.0f), g4.h.r(2.0f));
        this.f8029v.addView(new com.secret.prettyhezi.controls.z(yclh4J3zFJ, R.drawable.ic_add), new LinearLayout.LayoutParams(g4.h.r(20.0f), g4.h.r(20.0f)));
        this.f8029v.addView(g4.d.b(yclh4J3zFJ, 10.0f, Color.parseColor("#888888"), this.f8021n.t0(R.string.follow)), new LinearLayout.LayoutParams(-2, -2));
        this.f8029v.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#aaaaaa"), 4.0f)));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = g4.h.r(6.0f);
        layoutParams.addRule(11, -1);
        layoutParams.addRule(15, -1);
        this.f8026s.addView(this.f8029v, layoutParams);
        this.f8029v.setOnClickListener(new b());
    }

    void t() {
        this.f8021n.O0(NoVpG.class, this.f8020m.id);
        com.secret.prettyhezi.d.Box.addItem((com.secret.prettyhezi.Server.d) com.secret.prettyhezi.f.a(this.f8020m, com.secret.prettyhezi.Server.d.class));
    }
}
