package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import e0.b0;
import f0.y;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialCalendar<S> extends m {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static final Object f5237j0 = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    static final Object f5238k0 = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    static final Object f5239l0 = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    static final Object f5240m0 = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f5241a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private com.google.android.material.datepicker.a f5242b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private com.google.android.material.datepicker.i f5243c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private k f5244d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private com.google.android.material.datepicker.c f5245e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private RecyclerView f5246f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private RecyclerView f5247g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private View f5248h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f5249i0;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5250a;

        a(int i6) {
            this.f5250a = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f5247g0.o1(this.f5250a);
        }
    }

    class b extends e0.a {
        b() {
        }

        @Override // e0.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            yVar.Y(null);
        }
    }

    class c extends n {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i6, boolean z5, int i7) {
            super(context, i6, z5);
            this.I = i7;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void M1(RecyclerView.z zVar, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = MaterialCalendar.this.f5247g0.getWidth();
                iArr[1] = MaterialCalendar.this.f5247g0.getWidth();
            } else {
                iArr[0] = MaterialCalendar.this.f5247g0.getHeight();
                iArr[1] = MaterialCalendar.this.f5247g0.getHeight();
            }
        }
    }

    class d implements l {
        d() {
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.l
        public void a(long j6) {
            if (MaterialCalendar.this.f5242b0.i().a(j6)) {
                MaterialCalendar.q1(MaterialCalendar.this);
                throw null;
            }
        }
    }

    class e extends RecyclerView.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f5254a = s.k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f5255b = s.k();

        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
            if ((recyclerView.getAdapter() instanceof t) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                MaterialCalendar.q1(MaterialCalendar.this);
                throw null;
            }
        }
    }

    class f extends e0.a {
        f() {
        }

        @Override // e0.a
        public void g(View view, y yVar) {
            MaterialCalendar materialCalendar;
            int i6;
            super.g(view, yVar);
            if (MaterialCalendar.this.f5249i0.getVisibility() == 0) {
                materialCalendar = MaterialCalendar.this;
                i6 = u2.h.f13831w;
            } else {
                materialCalendar = MaterialCalendar.this;
                i6 = u2.h.f13829u;
            }
            yVar.h0(materialCalendar.I(i6));
        }
    }

    class g extends RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.k f5258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f5259b;

        g(com.google.android.material.datepicker.k kVar, MaterialButton materialButton) {
            this.f5258a = kVar;
            this.f5259b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, int i6) {
            if (i6 == 0) {
                recyclerView.announceForAccessibility(this.f5259b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(RecyclerView recyclerView, int i6, int i7) {
            LinearLayoutManager linearLayoutManagerA1 = MaterialCalendar.this.A1();
            int iZ1 = i6 < 0 ? linearLayoutManagerA1.Z1() : linearLayoutManagerA1.c2();
            MaterialCalendar.this.f5243c0 = this.f5258a.u(iZ1);
            this.f5259b.setText(this.f5258a.v(iZ1));
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.F1();
        }
    }

    class i implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.k f5262b;

        i(com.google.android.material.datepicker.k kVar) {
            this.f5262b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iZ1 = MaterialCalendar.this.A1().Z1() + 1;
            if (iZ1 < MaterialCalendar.this.f5247g0.getAdapter().c()) {
                MaterialCalendar.this.D1(this.f5262b.u(iZ1));
            }
        }
    }

    class j implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.k f5264b;

        j(com.google.android.material.datepicker.k kVar) {
            this.f5264b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iC2 = MaterialCalendar.this.A1().c2() - 1;
            if (iC2 >= 0) {
                MaterialCalendar.this.D1(this.f5264b.u(iC2));
            }
        }
    }

    enum k {
        DAY,
        YEAR
    }

    interface l {
        void a(long j6);
    }

    public static MaterialCalendar B1(com.google.android.material.datepicker.d dVar, int i6, com.google.android.material.datepicker.a aVar) {
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i6);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.l());
        materialCalendar.f1(bundle);
        return materialCalendar;
    }

    private void C1(int i6) {
        this.f5247g0.post(new a(i6));
    }

    static /* synthetic */ com.google.android.material.datepicker.d q1(MaterialCalendar materialCalendar) {
        materialCalendar.getClass();
        return null;
    }

    private void t1(View view, com.google.android.material.datepicker.k kVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(u2.e.A);
        materialButton.setTag(f5240m0);
        b0.l0(materialButton, new f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(u2.e.C);
        materialButton2.setTag(f5238k0);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(u2.e.B);
        materialButton3.setTag(f5239l0);
        this.f5248h0 = view.findViewById(u2.e.J);
        this.f5249i0 = view.findViewById(u2.e.E);
        E1(k.DAY);
        materialButton.setText(this.f5243c0.l(view.getContext()));
        this.f5247g0.k(new g(kVar, materialButton));
        materialButton.setOnClickListener(new h());
        materialButton3.setOnClickListener(new i(kVar));
        materialButton2.setOnClickListener(new j(kVar));
    }

    private RecyclerView.n u1() {
        return new e();
    }

    static int z1(Context context) {
        return context.getResources().getDimensionPixelSize(u2.c.f13753x);
    }

    LinearLayoutManager A1() {
        return (LinearLayoutManager) this.f5247g0.getLayoutManager();
    }

    void D1(com.google.android.material.datepicker.i iVar) {
        RecyclerView recyclerView;
        int i6;
        com.google.android.material.datepicker.k kVar = (com.google.android.material.datepicker.k) this.f5247g0.getAdapter();
        int iW = kVar.w(iVar);
        int iW2 = iW - kVar.w(this.f5243c0);
        boolean z5 = Math.abs(iW2) > 3;
        boolean z6 = iW2 > 0;
        this.f5243c0 = iVar;
        if (!z5 || !z6) {
            if (z5) {
                recyclerView = this.f5247g0;
                i6 = iW + 3;
            }
            C1(iW);
        }
        recyclerView = this.f5247g0;
        i6 = iW - 3;
        recyclerView.g1(i6);
        C1(iW);
    }

    void E1(k kVar) {
        this.f5244d0 = kVar;
        if (kVar == k.YEAR) {
            this.f5246f0.getLayoutManager().x1(((t) this.f5246f0.getAdapter()).t(this.f5243c0.f5323c));
            this.f5248h0.setVisibility(0);
            this.f5249i0.setVisibility(8);
        } else if (kVar == k.DAY) {
            this.f5248h0.setVisibility(8);
            this.f5249i0.setVisibility(0);
            D1(this.f5243c0);
        }
    }

    void F1() {
        k kVar = this.f5244d0;
        k kVar2 = k.YEAR;
        if (kVar == kVar2) {
            E1(k.DAY);
        } else if (kVar == k.DAY) {
            E1(kVar2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Z(Bundle bundle) {
        super.Z(bundle);
        if (bundle == null) {
            bundle = n();
        }
        this.f5241a0 = bundle.getInt("THEME_RES_ID_KEY");
        android.support.v4.media.a.a(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.f5242b0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f5243c0 = (com.google.android.material.datepicker.i) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i6;
        int i7;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(p(), this.f5241a0);
        this.f5245e0 = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        com.google.android.material.datepicker.i iVarM = this.f5242b0.m();
        if (MaterialDatePicker.B1(contextThemeWrapper)) {
            i6 = u2.g.f13805p;
            i7 = 1;
        } else {
            i6 = u2.g.f13803n;
            i7 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i6, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(u2.e.F);
        b0.l0(gridView, new b());
        gridView.setAdapter((ListAdapter) new com.google.android.material.datepicker.h());
        gridView.setNumColumns(iVarM.f5324d);
        gridView.setEnabled(false);
        this.f5247g0 = (RecyclerView) viewInflate.findViewById(u2.e.I);
        this.f5247g0.setLayoutManager(new c(p(), i7, false, i7));
        this.f5247g0.setTag(f5237j0);
        com.google.android.material.datepicker.k kVar = new com.google.android.material.datepicker.k(contextThemeWrapper, null, this.f5242b0, new d());
        this.f5247g0.setAdapter(kVar);
        int integer = contextThemeWrapper.getResources().getInteger(u2.f.f13789a);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(u2.e.J);
        this.f5246f0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f5246f0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f5246f0.setAdapter(new t(this));
            this.f5246f0.h(u1());
        }
        if (viewInflate.findViewById(u2.e.A) != null) {
            t1(viewInflate, kVar);
        }
        if (!MaterialDatePicker.B1(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f5247g0);
        }
        this.f5247g0.g1(kVar.w(this.f5243c0));
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.m
    public boolean m1(com.google.android.material.datepicker.l lVar) {
        return super.m1(lVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void v0(Bundle bundle) {
        super.v0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f5241a0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f5242b0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f5243c0);
    }

    com.google.android.material.datepicker.a v1() {
        return this.f5242b0;
    }

    com.google.android.material.datepicker.c w1() {
        return this.f5245e0;
    }

    com.google.android.material.datepicker.i x1() {
        return this.f5243c0;
    }

    public com.google.android.material.datepicker.d y1() {
        return null;
    }
}
