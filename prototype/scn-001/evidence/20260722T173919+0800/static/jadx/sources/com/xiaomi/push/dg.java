package com.xiaomi.push;

import android.util.Log;
import android.util.Pair;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
class dg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ df f19379a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f378a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Throwable f379a;

    dg(df dfVar, String str, Throwable th) {
        this.f19379a = dfVar;
        this.f378a = str;
        this.f379a = th;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        df.f375a.add(new Pair(String.format("%1$s %2$s %3$s ", df.f374a.format(new Date()), this.f19379a.f19377b, this.f378a), this.f379a));
        if (df.f375a.size() > 20000) {
            int size = (df.f375a.size() - AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH) + 50;
            for (int i = 0; i < size; i++) {
                try {
                    if (df.f375a.size() > 0) {
                        df.f375a.remove(0);
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            df.f375a.add(new Pair(String.format("%1$s %2$s %3$s ", df.f374a.format(new Date()), this.f19379a.f19377b, "flush " + size + " lines logs."), null));
        }
        try {
            if (aa.d()) {
                this.f19379a.m324a();
            } else {
                Log.w(this.f19379a.f19377b, "SDCard is unavailable.");
            }
        } catch (Exception e) {
            Log.e(this.f19379a.f19377b, "", e);
        }
    }
}
