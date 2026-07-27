package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import e0.b0;

/* JADX INFO: loaded from: classes.dex */
class k extends RecyclerView.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f5333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.datepicker.a f5334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MaterialCalendar.l f5335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5336f;

    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f5337b;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f5337b = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
            if (this.f5337b.getAdapter().l(i6)) {
                k.this.f5335e.a(this.f5337b.getAdapter().getItem(i6).longValue());
            }
        }
    }

    public static class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final TextView f5339t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final MaterialCalendarGridView f5340u;

        b(LinearLayout linearLayout, boolean z5) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(u2.e.D);
            this.f5339t = textView;
            b0.m0(textView, true);
            this.f5340u = (MaterialCalendarGridView) linearLayout.findViewById(u2.e.f13788z);
            if (z5) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    k(Context context, d dVar, com.google.android.material.datepicker.a aVar, MaterialCalendar.l lVar) {
        i iVarM = aVar.m();
        i iVarJ = aVar.j();
        i iVarL = aVar.l();
        if (iVarM.compareTo(iVarL) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (iVarL.compareTo(iVarJ) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int iZ1 = j.f5328f * MaterialCalendar.z1(context);
        int iZ12 = MaterialDatePicker.B1(context) ? MaterialCalendar.z1(context) : 0;
        this.f5333c = context;
        this.f5336f = iZ1 + iZ12;
        this.f5334d = aVar;
        this.f5335e = lVar;
        r(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f5334d.k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long d(int i6) {
        return this.f5334d.m().n(i6).m();
    }

    i u(int i6) {
        return this.f5334d.m().n(i6);
    }

    CharSequence v(int i6) {
        return u(i6).l(this.f5333c);
    }

    int w(i iVar) {
        return this.f5334d.m().o(iVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void i(b bVar, int i6) {
        i iVarN = this.f5334d.m().n(i6);
        bVar.f5339t.setText(iVarN.l(bVar.f2221a.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f5340u.findViewById(u2.e.f13788z);
        if (materialCalendarGridView.getAdapter() == null || !iVarN.equals(materialCalendarGridView.getAdapter().f5329b)) {
            j jVar = new j(iVarN, null, this.f5334d);
            materialCalendarGridView.setNumColumns(iVarN.f5324d);
            materialCalendarGridView.setAdapter((ListAdapter) jVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().k(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b k(ViewGroup viewGroup, int i6) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(u2.g.f13804o, viewGroup, false);
        if (!MaterialDatePicker.B1(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f5336f));
        return new b(linearLayout, true);
    }
}
