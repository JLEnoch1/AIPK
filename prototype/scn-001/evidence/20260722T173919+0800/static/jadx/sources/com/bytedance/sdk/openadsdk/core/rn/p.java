package com.bytedance.sdk.openadsdk.core.rn;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class p {
    private String j;

    private p() {
        xt();
    }

    private void cw() {
        try {
            com.bytedance.sdk.openadsdk.core.component.splash.j.j.j().cw();
        } catch (Throwable unused) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j().xt();
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.p.tl.j();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.component.adexpress.j.xt.xt.xt();
            com.bytedance.sdk.openadsdk.core.ugeno.up.j.xt().m();
        } catch (Throwable unused4) {
        }
        try {
            Function<SparseArray<Object>, Object> functionGx = com.bytedance.sdk.openadsdk.core.oq.i().gx();
            if (functionGx != null) {
                functionGx.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Void.class).xt());
            }
        } catch (Throwable unused5) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.cw.cw.j().oq();
            com.bytedance.sdk.openadsdk.core.cw.r.j().v();
            com.bytedance.sdk.openadsdk.core.cw.up.j().av();
        } catch (Throwable unused6) {
        }
    }

    public static p j() {
        return new p();
    }

    private void xt() {
        File fileJ;
        Context context = com.bytedance.sdk.openadsdk.core.v.getContext();
        if (context == null) {
            return;
        }
        try {
            if ("mounted".equals(com.bytedance.sdk.openadsdk.l.cw.j()) && (fileJ = com.bytedance.sdk.openadsdk.api.plugin.xt.j(context, "TTCache")) != null) {
                fileJ.mkdirs();
                this.j = fileJ.getPath();
            }
            if (TextUtils.isEmpty(this.j)) {
                File file = new File(com.bytedance.sdk.openadsdk.api.plugin.xt.j(context), "TTCache");
                file.mkdirs();
                this.j = file.getPath();
            }
        } catch (Throwable unused) {
        }
    }

    public void j(Thread thread, Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            zContains = string != null ? string.contains(TTAdConstant.class.getPackage().getName()) : false;
            com.bytedance.sdk.openadsdk.core.ae.r.j().j(thread, th);
        } catch (Throwable unused) {
        }
        if (zContains) {
            xt(thread, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void xt(java.lang.Thread r19, java.lang.Throwable r20) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rn.p.xt(java.lang.Thread, java.lang.Throwable):void");
    }
}
