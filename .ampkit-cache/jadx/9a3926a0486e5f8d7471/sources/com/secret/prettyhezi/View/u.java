package com.secret.prettyhezi.View;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.NT2hO;
import com.secret.prettyhezi.NoVpG;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.d;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f8157l = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f8158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f8160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    View f8161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f8162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f8163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f8164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected com.secret.prettyhezi.Server.n f8165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.secret.prettyhezi.controls.c f8167k;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            u.this.k();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            u.this.l();
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            u.this.k();
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            u.this.m();
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        public void a(View view) {
            u.this.k();
        }
    }

    class f extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NoVpG f8173b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Yclh4J3zF yclh4J3zF, NoVpG noVpG) {
            super(yclh4J3zF);
            this.f8173b = noVpG;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            this.f8173b.A("设置成功，重新进入盒子列表的时候会显示新封面");
        }
    }

    class g extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NoVpG f8175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8176b;

        class a implements t.f {
            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                t tVarJ = u.this.j();
                u uVar = u.this;
                tVarJ.z(uVar.f8165i, uVar);
            }
        }

        g(NoVpG noVpG, int i6) {
            this.f8175a = noVpG;
            this.f8176b = i6;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            this.f8175a.J0();
            long j6 = u.this.f8165i.id;
            int i6 = this.f8176b;
            NoVpG noVpG = this.f8175a;
            com.secret.prettyhezi.Server.v.y(j6, i6, noVpG.f6911s, new t.e(noVpG, new a()));
        }
    }

    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        public void a(View view) {
            u uVar = u.this;
            com.secret.prettyhezi.Server.n nVar = uVar.f8165i;
            if (nVar != null) {
                boolean z5 = !nVar.selected;
                nVar.selected = z5;
                uVar.f8167k.setSelected(z5);
            }
        }
    }

    public u(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        this.f8158b = 0;
        this.f8159c = false;
        this.f8161e = null;
        this.f8162f = true;
        this.f8164h = null;
        this.f8165i = null;
        this.f8166j = true;
        this.f8167k = null;
        this.f8160d = i6;
        setOrientation(1);
        setBackground(g4.h.b(-1, f8157l));
    }

    public abstract void a(com.secret.prettyhezi.Server.n nVar);

    public final void b(com.secret.prettyhezi.Server.n nVar) {
        if (nVar != this.f8165i) {
            this.f8165i = nVar;
            a(nVar);
        }
    }

    public View c() {
        View view = this.f8164h;
        if (view != null) {
            return view;
        }
        String strT0 = this.f8163g;
        if (strT0 == null) {
            strT0 = ((Yclh4J3zF) getContext()).t0(R.string.Delete);
        }
        TextView textViewH = h(strT0);
        this.f8164h = textViewH;
        textViewH.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
        ((TextView) this.f8164h).setMinWidth(g4.h.r(46.0f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(30.0f));
        layoutParams.addRule(11, -1);
        getTopRelativeLayout().addView(this.f8164h, layoutParams);
        this.f8164h.setOnClickListener(new e());
        return this.f8164h;
    }

    public LinearLayout d() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11, -1);
        getTopRelativeLayout().addView(linearLayout, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(46.0f), g4.h.r(30.0f));
        layoutParams2.rightMargin = g4.h.r(12.0f);
        TextView textViewH = h(((Yclh4J3zF) getContext()).t0(R.string.edit));
        linearLayout.addView(textViewH, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(46.0f), g4.h.r(30.0f));
        layoutParams3.rightMargin = g4.h.r(2.0f);
        TextView textViewH2 = h(((Yclh4J3zF) getContext()).t0(R.string.Delete));
        linearLayout.addView(textViewH2, layoutParams3);
        textViewH2.setOnClickListener(new a());
        textViewH.setOnClickListener(new b());
        return linearLayout;
    }

    public RelativeLayout e() {
        return f(false);
    }

    public RelativeLayout f(boolean z5) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        getTopRelativeLayout().addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        if (z5) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(46.0f), g4.h.r(30.0f));
            layoutParams.rightMargin = g4.h.r(12.0f);
            layoutParams.addRule(11, -1);
            TextView textViewH = h(((Yclh4J3zF) getContext()).t0(R.string.Delete));
            relativeLayout.addView(textViewH, layoutParams);
            textViewH.setOnClickListener(new c());
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        TextView textViewH2 = h(((Yclh4J3zF) getContext()).t0(R.string.setAsCover));
        textViewH2.setTextSize(12.0f);
        textViewH2.setPadding(g4.h.r(8.0f), g4.h.r(8.0f), g4.h.r(8.0f), g4.h.r(8.0f));
        relativeLayout.addView(textViewH2, layoutParams2);
        textViewH2.setOnClickListener(new d());
        return relativeLayout;
    }

    public View g() {
        com.secret.prettyhezi.controls.c cVar = this.f8167k;
        if (cVar != null) {
            return cVar;
        }
        com.secret.prettyhezi.controls.c cVar2 = new com.secret.prettyhezi.controls.c(getContext(), null);
        this.f8167k = cVar2;
        cVar2.setBackgroundColor(Color.parseColor("#aaffffff"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11, -1);
        getTopRelativeLayout().addView(this.f8167k, layoutParams);
        this.f8167k.setOnClickListener(new h());
        return this.f8167k;
    }

    int getBoxType() {
        if (this instanceof com.secret.prettyhezi.View.h) {
            return ((com.secret.prettyhezi.Server.h) this.f8165i).f7303t;
        }
        return 0;
    }

    public int getItemHeight() {
        return this.f8158b;
    }

    public RelativeLayout getTopRelativeLayout() {
        return null;
    }

    TextView h(String str) {
        TextView textViewC = g4.d.c(getContext(), 12, -1, str, 17);
        textViewC.setBackground(g4.h.b(-65536, 4.0f));
        return textViewC;
    }

    public View i() {
        if (getTopRelativeLayout() != null) {
            return c();
        }
        return null;
    }

    public t j() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof t) {
                return (t) parent;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k() {
        com.secret.prettyhezi.Server.h hVar;
        i iVar;
        d.a aVarGetModeItems;
        Context context = getContext();
        if (this.f8165i == null || MainApplication.f6868r.r() == null) {
            return;
        }
        if (context instanceof NoVpG) {
            int boxType = getBoxType();
            if (boxType > 0) {
                NoVpG noVpG = (NoVpG) context;
                noVpG.C(noVpG.t0(R.string.RemoveResourceFromBox), new g(noVpG, boxType), true);
                return;
            }
            return;
        }
        if (context instanceof NT2hO) {
            if (this instanceof com.secret.prettyhezi.View.e) {
                aVarGetModeItems = com.secret.prettyhezi.d.Box;
            } else {
                if (this instanceof com.secret.prettyhezi.View.h) {
                    iVar = (com.secret.prettyhezi.View.h) this;
                } else if (this instanceof l) {
                    iVar = (l) this;
                } else {
                    hVar = null;
                    aVarGetModeItems = hVar == null ? com.secret.prettyhezi.d.GetModeItems(hVar.f7303t) : null;
                }
                hVar = iVar.f8066m;
                if (hVar == null) {
                }
            }
            if (aVarGetModeItems != null) {
                aVarGetModeItems.removeItem(this.f8165i);
                j().z(this.f8165i, this);
            }
        }
    }

    public void l() {
    }

    public void m() {
        Context context = getContext();
        if (context instanceof NoVpG) {
            NoVpG noVpG = (NoVpG) context;
            noVpG.J0();
            com.secret.prettyhezi.j.s(com.secret.prettyhezi.Server.v.f7323a + "box/show/edit/json?id=" + noVpG.f6911s, String.format("{\"post_id\":%d,\"type\":%d}", Long.valueOf(this.f8165i.id), Integer.valueOf(getBoxType())), true, new f(noVpG, noVpG));
        }
    }

    public void n(boolean z5) {
        if (!this.f8162f) {
            View view = this.f8161e;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (z5) {
            if (this.f8161e == null) {
                this.f8161e = i();
            }
            this.f8161e.setVisibility(0);
        } else {
            View view2 = this.f8161e;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
    }

    public void o(boolean z5) {
        if (this.f8166j) {
            if (z5) {
                if (this.f8167k == null) {
                    g();
                }
                this.f8167k.setVisibility(0);
                this.f8167k.setSelected(this.f8165i.selected);
                return;
            }
            com.secret.prettyhezi.controls.c cVar = this.f8167k;
            if (cVar != null) {
                cVar.setVisibility(8);
            }
        }
    }

    public void setItemVisible(boolean z5) {
    }
}
