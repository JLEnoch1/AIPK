package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class h extends BaseAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f5317e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Calendar f5318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5320d;

    static {
        f5317e = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public h() {
        Calendar calendarK = s.k();
        this.f5318b = calendarK;
        this.f5319c = calendarK.getMaximum(7);
        this.f5320d = calendarK.getFirstDayOfWeek();
    }

    private int b(int i6) {
        int i7 = i6 + this.f5320d;
        int i8 = this.f5319c;
        return i7 > i8 ? i7 - i8 : i7;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i6) {
        if (i6 >= this.f5319c) {
            return null;
        }
        return Integer.valueOf(b(i6));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f5319c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(u2.g.f13802m, viewGroup, false);
        }
        this.f5318b.set(7, b(i6));
        textView.setText(this.f5318b.getDisplayName(7, f5317e, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(u2.h.f13826r), this.f5318b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
