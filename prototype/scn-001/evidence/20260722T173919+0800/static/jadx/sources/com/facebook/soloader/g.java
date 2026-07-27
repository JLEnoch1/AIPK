package com.facebook.soloader;

import android.os.StrictMode;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public abstract int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException;

    protected void b(int i) throws IOException {
    }

    public String toString() {
        return getClass().getName();
    }
}
