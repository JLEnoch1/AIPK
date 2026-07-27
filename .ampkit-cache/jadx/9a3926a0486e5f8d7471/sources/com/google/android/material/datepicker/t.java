package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class t extends RecyclerView.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MaterialCalendar f5346c;

    public static class a extends RecyclerView.c0 {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final TextView f5347t;

        a(TextView textView) {
            super(textView);
            this.f5347t = textView;
        }
    }

    t(MaterialCalendar materialCalendar) {
        this.f5346c = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f5346c.v1().n();
    }

    int t(int i6) {
        return i6 - this.f5346c.v1().m().f5323c;
    }

    int u(int i6) {
        return this.f5346c.v1().m().f5323c + i6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void i(a aVar, int i6) {
        int iU = u(i6);
        String string = aVar.f5347t.getContext().getString(u2.h.f13827s);
        aVar.f5347t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iU)));
        aVar.f5347t.setContentDescription(String.format(string, Integer.valueOf(iU)));
        c cVarW1 = this.f5346c.w1();
        if (s.i().get(1) == iU) {
            b bVar = cVarW1.f5313f;
        } else {
            b bVar2 = cVarW1.f5311d;
        }
        this.f5346c.y1();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public a k(ViewGroup viewGroup, int i6) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(u2.g.f13806q, viewGroup, false));
    }
}
