package defpackage;

import android.content.Context;
import com.example.flutter_official_webview.LocalMethodCallHandler;

/* JADX INFO: loaded from: classes3.dex */
public final class e33 implements LocalMethodCallHandler {
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r6, java.lang.String r7, java.lang.Object r8, io.flutter.plugin.common.MethodChannel.Result r9) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            defpackage.pn1.f(r6, r0)
            java.lang.String r0 = "action"
            defpackage.pn1.f(r7, r0)
            boolean r7 = r8 instanceof java.util.Map
            java.lang.String r0 = "参数错误"
            r1 = -1
            if (r7 != 0) goto L1b
            if (r9 == 0) goto L1a
            java.lang.Object r6 = r5.b(r1, r0)
            r9.success(r6)
        L1a:
            return
        L1b:
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r7 = "files"
            java.lang.Object r7 = r8.get(r7)
            boolean r8 = r7 instanceof java.util.List
            if (r8 == 0) goto L86
            r8 = r7
            java.util.List r8 = (java.util.List) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L31
            goto L86
        L31:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.m.s(r7, r0)
            r8.<init>(r0)
            java.util.Iterator r7 = r7.iterator()
        L42:
            boolean r0 = r7.hasNext()
            r2 = 0
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r7.next()
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.toString()
            goto L55
        L54:
            r0 = 0
        L55:
            r3 = 1
            if (r0 == 0) goto L61
            int r4 = r0.length()
            if (r4 != 0) goto L5f
            goto L61
        L5f:
            r4 = 0
            goto L62
        L61:
            r4 = 1
        L62:
            if (r4 == 0) goto L66
        L64:
            r2 = -1
            goto L74
        L66:
            boolean r4 = defpackage.xv0.c(r6, r0)
            if (r4 == 0) goto L6d
            goto L74
        L6d:
            boolean r0 = defpackage.xv0.d(r0)
            if (r0 == 0) goto L64
            r2 = 1
        L74:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r8.add(r0)
            goto L42
        L7c:
            if (r9 == 0) goto L85
            java.lang.Object r6 = r5.d(r2, r8)
            r9.success(r6)
        L85:
            return
        L86:
            if (r9 == 0) goto L8f
            java.lang.Object r6 = r5.b(r1, r0)
            r9.success(r6)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e33.a(android.content.Context, java.lang.String, java.lang.Object, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public Object b(int i, String str) {
        return LocalMethodCallHandler.DefaultImpls.b(this, i, str);
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public boolean c(Context context) {
        return LocalMethodCallHandler.DefaultImpls.d(this, context);
    }

    public Object d(int i, Object obj) {
        return LocalMethodCallHandler.DefaultImpls.c(this, i, obj);
    }
}
