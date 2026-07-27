package com.bytedance.sdk.component.adexpress.r;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1 A[DONT_GENERATE] */
    @com.bytedance.component.sdk.annotation.RequiresApi(api = 17)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap j(android.content.Context r5, android.graphics.Bitmap r6, int r7) {
        /*
            r0 = 0
            boolean r1 = com.bytedance.sdk.component.adexpress.r.j()     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto Le
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L88
            r2 = 26
            if (r1 >= r2) goto Le
            return r0
        Le:
            if (r6 == 0) goto L87
            boolean r1 = r6.isRecycled()     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L18
            goto L87
        L18:
            int r1 = r6.getWidth()     // Catch: java.lang.Throwable -> L88
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L88
            r2 = 1045220557(0x3e4ccccd, float:0.2)
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)     // Catch: java.lang.Throwable -> L88
            int r3 = r6.getHeight()     // Catch: java.lang.Throwable -> L88
            float r3 = (float) r3     // Catch: java.lang.Throwable -> L88
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)     // Catch: java.lang.Throwable -> L88
            r3 = 0
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createScaledBitmap(r6, r1, r2, r3)     // Catch: java.lang.Throwable -> L88
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r6)     // Catch: java.lang.Throwable -> L88
            android.renderscript.RenderScript r5 = android.renderscript.RenderScript.create(r5)     // Catch: java.lang.Throwable -> L88
            if (r5 != 0) goto L46
            if (r5 == 0) goto L45
            r5.destroy()
        L45:
            return r0
        L46:
            android.renderscript.Element r2 = android.renderscript.Element.U8_4(r5)     // Catch: java.lang.Throwable -> L7f
            android.renderscript.ScriptIntrinsicBlur r2 = android.renderscript.ScriptIntrinsicBlur.create(r5, r2)     // Catch: java.lang.Throwable -> L7f
            android.renderscript.Allocation r6 = android.renderscript.Allocation.createFromBitmap(r5, r6)     // Catch: java.lang.Throwable -> L7b
            android.renderscript.Allocation r3 = android.renderscript.Allocation.createFromBitmap(r5, r1)     // Catch: java.lang.Throwable -> L74
            float r7 = (float) r7
            r2.setRadius(r7)     // Catch: java.lang.Throwable -> L72
            r2.setInput(r6)     // Catch: java.lang.Throwable -> L72
            r2.forEach(r3)     // Catch: java.lang.Throwable -> L72
            r3.copyTo(r1)     // Catch: java.lang.Throwable -> L72
            if (r6 == 0) goto L68
            r6.destroy()
        L68:
            r3.destroy()
            r2.destroy()
            r5.destroy()
            return r1
        L72:
            r7 = move-exception
            goto L76
        L74:
            r7 = move-exception
            r3 = r0
        L76:
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L8d
        L7b:
            r6 = move-exception
            r7 = r0
            r3 = r7
            goto L83
        L7f:
            r6 = move-exception
            r7 = r0
            r2 = r7
            r3 = r2
        L83:
            r4 = r6
            r6 = r5
            r5 = r4
            goto L8d
        L87:
            return r0
        L88:
            r5 = move-exception
            r6 = r0
            r7 = r6
            r2 = r7
            r3 = r2
        L8d:
            com.bytedance.sdk.component.utils.vl.j(r5)     // Catch: java.lang.Throwable -> La5
            if (r7 == 0) goto L95
            r7.destroy()
        L95:
            if (r3 == 0) goto L9a
            r3.destroy()
        L9a:
            if (r2 == 0) goto L9f
            r2.destroy()
        L9f:
            if (r6 == 0) goto La4
            r6.destroy()
        La4:
            return r0
        La5:
            r5 = move-exception
            if (r7 == 0) goto Lab
            r7.destroy()
        Lab:
            if (r3 == 0) goto Lb0
            r3.destroy()
        Lb0:
            if (r2 == 0) goto Lb5
            r2.destroy()
        Lb5:
            if (r6 == 0) goto Lba
            r6.destroy()
        Lba:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.r.xt.j(android.content.Context, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }
}
