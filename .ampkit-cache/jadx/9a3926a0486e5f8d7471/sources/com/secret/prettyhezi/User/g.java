package com.secret.prettyhezi.User;

import android.graphics.Color;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.LbOH8SUL;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class g extends x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Yclh4J3zF f7845g;

    class a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7846a;

        a(Yclh4J3zF yclh4J3zF) {
            this.f7846a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (this.f7846a.j(g.this)) {
                if (i6 == 1) {
                    g.this.l();
                } else if (i6 == 2) {
                    g.this.f7845g.N0(LbOH8SUL.class);
                }
            }
        }
    }

    class b implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f7848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f7849b;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
                if (zVar.code != 200) {
                    f(zVar.err);
                    return;
                }
                b bVar = b.this;
                g.this.f7845g.j(bVar.f7848a);
                g.this.f7845g.E("你已成为正式会员", null, true);
                MainApplication.f6868r.r().grade = 1;
                MainApplication.f6868r.x();
                ZIgnJ.N.f8280r.n();
            }
        }

        b(x xVar, EditText editText) {
            this.f7848a = xVar;
            this.f7849b = editText;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (i6 == 0) {
                g.this.f7845g.j(this.f7848a);
                return;
            }
            if (i6 == 1) {
                String strTrim = this.f7849b.getText().toString().trim();
                if (strTrim.length() < 5 || strTrim.length() > 7) {
                    g.this.f7845g.q("请输入正确的注册码");
                    return;
                }
                g.this.f7845g.J0();
                com.secret.prettyhezi.j.r(v.f7323a + "user/grade/json", new d(strTrim), true, new a(g.this.f7845g));
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EditText f7852a;

        c(EditText editText) {
            this.f7852a = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7852a.requestFocus();
        }
    }

    static class d implements Serializable {
        public String code;

        d(String str) {
            this.code = str;
        }
    }

    public g(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        this.f7845g = yclh4J3zF;
        f(i6 != 2 ? i6 != 3 ? "成为正式会员解锁此功能" : "今日额度已用完,成为正式会员查看更多" : "非正式会员不能查看热门资源");
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textViewB = g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#333333"), "正式会员可以开通盒子，积分，游戏等功能");
        textViewB.setLineSpacing(g4.h.r(2.0f), 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = g4.h.r(8.0f);
        linearLayout.addView(textViewB, layoutParams);
        TextView textViewC = g4.d.c(yclh4J3zF, 12, -65536, "现在成为正式会员将获得24小时全站超级权限卡", 17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(8.0f);
        linearLayout.addView(textViewC, layoutParams2);
        e(linearLayout);
        d(new String[]{yclh4J3zF.t0(R.string.cancel), "已有注册码", "立即购买"}, new a(yclh4J3zF));
    }

    public static void j(Yclh4J3zF yclh4J3zF) {
        k(yclh4J3zF, 1);
    }

    public static void k(Yclh4J3zF yclh4J3zF, int i6) {
        yclh4J3zF.y(new g(yclh4J3zF, i6), null, true);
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
    void l() {
        x xVar = new x(this.f7845g);
        xVar.f("输入注册码成为正式用户");
        LinearLayout linearLayout = new LinearLayout(this.f7845g);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), 0);
        EditText editText = new EditText(getContext());
        editText.setTextSize(16.0f);
        editText.setTextColor(-16777216);
        editText.setPadding(g4.h.r(4.0f), g4.h.r(6.0f), g4.h.r(4.0f), g4.h.r(6.0f));
        editText.setGravity(16);
        editText.setBackground(g4.h.c(Color.parseColor("#f2f2f2"), 4.0f, Color.parseColor("#888888"), 1.0f));
        com.secret.prettyhezi.controls.j.a(editText, 8, 6);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(160.0f), g4.h.r(40.0f));
        layoutParams.topMargin = g4.h.r(10.0f);
        layoutParams.bottomMargin = g4.h.r(4.0f);
        linearLayout.addView(editText, layoutParams);
        xVar.e(linearLayout);
        xVar.d(new String[]{this.f7845g.t0(R.string.cancel), this.f7845g.t0(R.string.ok)}, new b(xVar, editText));
        this.f7845g.y(xVar, null, true);
        editText.postDelayed(new c(editText), 200L);
    }
}
