package com.bytedance.sdk.component.adexpress.up;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.j.ch;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private WeakReference<ch> j;

    public r(ch chVar) {
        this.j = new WeakReference<>(chVar);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<ch> weakReference = this.j;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.j.get().invokeMethod(str);
    }

    public void j(ch chVar) {
        this.j = new WeakReference<>(chVar);
    }
}
