package com.ss.android.socialbase.appdownloader.m.j;

import com.bytedance.sdk.component.utils.vl;
import defpackage.vq4;

/* JADX INFO: loaded from: classes5.dex */
public class tl extends Exception {
    protected int cw;
    protected Throwable j;
    protected int xt;

    public tl(String str, vq4 vq4Var, Throwable th) {
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        String str4 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str + " ";
        }
        sb.append(str2);
        if (vq4Var == null) {
            str3 = "";
        } else {
            str3 = "(position:" + vq4Var.r() + ") ";
        }
        sb.append(str3);
        if (th != null) {
            str4 = "caused by: " + th;
        }
        sb.append(str4);
        super(sb.toString());
        this.xt = -1;
        this.cw = -1;
        if (vq4Var != null) {
            this.xt = vq4Var.cw();
            this.cw = vq4Var.m();
        }
        this.j = th;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.j == null) {
            super.printStackTrace();
            return;
        }
        synchronized (System.err) {
            System.err.println(super.getMessage() + "; nested exception is:");
            vl.j(this.j);
        }
    }
}
