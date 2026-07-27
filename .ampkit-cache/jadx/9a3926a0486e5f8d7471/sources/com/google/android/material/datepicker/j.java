package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class j extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f5328f = s.k().getMaximum(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i f5329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Collection f5330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f5331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a f5332e;

    j(i iVar, d dVar, a aVar) {
        this.f5329b = iVar;
        this.f5332e = aVar;
        this.f5330c = dVar.c();
    }

    private void e(Context context) {
        if (this.f5331d == null) {
            this.f5331d = new c(context);
        }
    }

    private boolean f(long j6) {
        throw null;
    }

    private void i(TextView textView, long j6) {
        b bVar;
        if (textView == null) {
            return;
        }
        if (this.f5332e.i().a(j6)) {
            textView.setEnabled(true);
            if (f(j6)) {
                bVar = this.f5331d.f5309b;
            } else {
                long timeInMillis = s.i().getTimeInMillis();
                c cVar = this.f5331d;
                bVar = timeInMillis == j6 ? cVar.f5310c : cVar.f5308a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f5331d.f5314g;
        }
        bVar.b(textView);
    }

    private void j(MaterialCalendarGridView materialCalendarGridView, long j6) {
        if (i.g(j6).equals(this.f5329b)) {
            i((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(this.f5329b.k(j6)) - materialCalendarGridView.getFirstVisiblePosition()), j6);
        }
    }

    int a(int i6) {
        return b() + (i6 - 1);
    }

    int b() {
        return this.f5329b.i();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i6) {
        if (i6 < this.f5329b.i() || i6 > g()) {
            return null;
        }
        return Long.valueOf(this.f5329b.j(h(i6)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextView getView(int i6, View view, ViewGroup viewGroup) {
        e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(u2.g.f13801l, viewGroup, false);
        }
        int iB = i6 - b();
        if (iB >= 0) {
            i iVar = this.f5329b;
            if (iB >= iVar.f5325e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i7 = iB + 1;
                textView.setTag(iVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i7)));
                long j6 = this.f5329b.j(i7);
                textView.setContentDescription(this.f5329b.f5323c == i.h().f5323c ? f.a(j6) : f.d(j6));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        }
        Long item = getItem(i6);
        if (item == null) {
            return textView;
        }
        i(textView, item.longValue());
        return textView;
    }

    int g() {
        return (this.f5329b.i() + this.f5329b.f5325e) - 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f5329b.f5325e + b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6 / this.f5329b.f5324d;
    }

    int h(int i6) {
        return (i6 - this.f5329b.i()) + 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public void k(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f5330c.iterator();
        while (it.hasNext()) {
            j(materialCalendarGridView, ((Long) it.next()).longValue());
        }
    }

    boolean l(int i6) {
        return i6 >= b() && i6 <= g();
    }
}
