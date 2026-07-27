package com.umeng.crash;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f18877a;

    h() {
    }

    @Override // com.umeng.crash.g
    public final void a(String str, String str2) {
        if (f18877a) {
            Log.d(str, str2);
        }
    }

    @Override // com.umeng.crash.g
    public final void b(String str, String str2) {
        if (f18877a) {
            Log.i(str, str2);
        }
    }

    @Override // com.umeng.crash.g
    public final void c(String str, String str2) {
        if (f18877a) {
            Log.w(str, str2);
        }
    }

    @Override // com.umeng.crash.g
    public final void d(String str, String str2) {
        if (f18877a) {
            Log.e(str, str2);
        }
    }

    @Override // com.umeng.crash.g
    public final void a(String str, String str2, Throwable th) {
        if (f18877a) {
            Log.e(str, str2, th);
        }
    }
}
