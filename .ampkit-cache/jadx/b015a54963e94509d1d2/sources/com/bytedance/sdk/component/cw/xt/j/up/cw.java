package com.bytedance.sdk.component.cw.xt.j.up;

import com.xiaomi.mipush.sdk.Constants;
import okhttp3.internal.http2.Header;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    public final com.bytedance.sdk.component.cw.j.m ae;
    final int g;
    public final com.bytedance.sdk.component.cw.j.m tl;
    public static final com.bytedance.sdk.component.cw.j.m j = com.bytedance.sdk.component.cw.j.m.j(Constants.COLON_SEPARATOR);
    public static final com.bytedance.sdk.component.cw.j.m xt = com.bytedance.sdk.component.cw.j.m.j(":status");
    public static final com.bytedance.sdk.component.cw.j.m cw = com.bytedance.sdk.component.cw.j.m.j(Header.TARGET_METHOD_UTF8);
    public static final com.bytedance.sdk.component.cw.j.m r = com.bytedance.sdk.component.cw.j.m.j(Header.TARGET_PATH_UTF8);
    public static final com.bytedance.sdk.component.cw.j.m up = com.bytedance.sdk.component.cw.j.m.j(Header.TARGET_SCHEME_UTF8);
    public static final com.bytedance.sdk.component.cw.j.m m = com.bytedance.sdk.component.cw.j.m.j(Header.TARGET_AUTHORITY_UTF8);

    public cw(String str, String str2) {
        this(com.bytedance.sdk.component.cw.j.m.j(str), com.bytedance.sdk.component.cw.j.m.j(str2));
    }

    public boolean equals(Object obj) {
        if (obj instanceof cw) {
            cw cwVar = (cw) obj;
            if (this.ae.equals(cwVar.ae) && this.tl.equals(cwVar.tl)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.ae.hashCode() + 527) * 31) + this.tl.hashCode();
    }

    public String toString() {
        return com.bytedance.sdk.component.cw.xt.j.cw.j("%s: %s", this.ae.j(), this.tl.j());
    }

    public cw(com.bytedance.sdk.component.cw.j.m mVar, String str) {
        this(mVar, com.bytedance.sdk.component.cw.j.m.j(str));
    }

    public cw(com.bytedance.sdk.component.cw.j.m mVar, com.bytedance.sdk.component.cw.j.m mVar2) {
        this.ae = mVar;
        this.tl = mVar2;
        this.g = mVar.ae() + 32 + mVar2.ae();
    }
}
