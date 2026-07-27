package com.netease.yunxin.artemis.a;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f17598b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f17599a;

    private g() {
    }

    public static g a() {
        if (f17598b == null) {
            f17598b = new g();
        }
        return f17598b;
    }

    public final void a(String str) {
        SharedPreferences.Editor editorEdit = this.f17599a.getSharedPreferences("probe_rec", 0).edit();
        editorEdit.putString("next_fetch_time", str);
        editorEdit.apply();
    }
}
