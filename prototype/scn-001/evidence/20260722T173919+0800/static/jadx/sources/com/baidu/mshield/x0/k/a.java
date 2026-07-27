package com.baidu.mshield.x0.k;

import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.x0.d.b;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x0.j.a;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.baidu.mshield.x0.k.a$a, reason: collision with other inner class name */
    public static class C0112a implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f5646a;

        public C0112a(Context context) {
            this.f5646a = context;
        }

        @Override // com.baidu.mshield.x0.j.a.b
        public void a(int i) {
            b.a(this.f5646a, (com.baidu.mshield.x0.l.a) null);
            com.baidu.mshield.x0.c.a.a(this.f5646a);
        }
    }

    public static void a(Context context, Intent intent) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r3, java.lang.String r4) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r0.<init>()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r1 = "secac="
            r0.append(r1)     // Catch: java.lang.Throwable -> L4c
            r0.append(r4)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L4c
            com.baidu.mshield.b.c.a.b(r0)     // Catch: java.lang.Throwable -> L4c
            int r0 = r4.hashCode()     // Catch: java.lang.Throwable -> L4c
            r1 = 1083937949(0x409b949d, float:4.8618913)
            r2 = 1
            if (r0 == r1) goto L31
            r1 = 1278732294(0x4c37e806, float:4.8209944E7)
            if (r0 == r1) goto L27
            goto L3b
        L27:
            java.lang.String r0 = "com.baidu.mshield.x0.detect.app.fr"
            boolean r4 = r4.equals(r0)     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L3b
            r4 = 1
            goto L3c
        L31:
            java.lang.String r0 = "com.baidu.mshield.x0.timer.pp.action"
            boolean r4 = r4.equals(r0)     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L3b
            r4 = 0
            goto L3c
        L3b:
            r4 = -1
        L3c:
            if (r4 == 0) goto L48
            if (r4 == r2) goto L41
            goto L50
        L41:
            com.baidu.mshield.x0.c.c.a(r3)     // Catch: java.lang.Throwable -> L4c
            com.baidu.mshield.x0.d.b.c(r3)     // Catch: java.lang.Throwable -> L4c
            goto L50
        L48:
            a(r3)     // Catch: java.lang.Throwable -> L4c
            goto L50
        L4c:
            r3 = move-exception
            com.baidu.mshield.x0.d.d.a(r3)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.k.a.a(android.content.Context, java.lang.String):void");
    }

    public static void a(Context context) {
        try {
            com.baidu.mshield.x0.j.a.a(context).a((a.b) new C0112a(context), true);
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
