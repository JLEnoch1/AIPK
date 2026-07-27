package com.ss.android.socialbase.downloader.qv;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
class i {
    private boolean ae;
    final String cw;
    private String g;
    final String j;
    private int m;
    private final AtomicLong oq;
    final boolean r;
    private int tl;
    private final List<jy> up;
    final String xt;

    public i(String str, boolean z) {
        this.up = new ArrayList();
        this.oq = new AtomicLong();
        this.j = str;
        this.r = z;
        this.xt = null;
        this.cw = null;
    }

    private String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            int iLastIndexOf = str.lastIndexOf(".");
            if (iLastIndexOf <= 0 || iLastIndexOf >= str.length()) {
                return null;
            }
            return str.substring(0, iLastIndexOf);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            return null;
        }
    }

    private String up() {
        if (this.g == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.j);
            sb.append(HXBridgeUtil.UNDERLINE_STR);
            String str = this.xt;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append(HXBridgeUtil.UNDERLINE_STR);
            sb.append(this.r);
            this.g = sb.toString();
        }
        return this.g;
    }

    public synchronized void cw() {
        this.ae = false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return up().equals(((i) obj).up());
        }
        return false;
    }

    public int hashCode() {
        if (this.tl == 0) {
            this.tl = up().hashCode();
        }
        return this.tl;
    }

    public synchronized boolean r() {
        return this.ae;
    }

    public String toString() {
        return "UrlRecord{url='" + this.j + "', ip='" + this.xt + "', ipFamily='" + this.cw + "', isMainUrl=" + this.r + ", failedTimes=" + this.m + ", isCurrentFailed=" + this.ae + '}';
    }

    public synchronized void xt(jy jyVar) {
        try {
            this.up.remove(jyVar);
        } catch (Throwable unused) {
        }
    }

    public synchronized void xt() {
        this.m++;
        this.ae = true;
    }

    public synchronized void j(jy jyVar) {
        this.up.add(jyVar);
    }

    public i(String str, String str2) {
        this.up = new ArrayList();
        this.oq = new AtomicLong();
        this.j = str;
        this.r = false;
        this.xt = str2;
        this.cw = j(str2);
    }

    public synchronized int j() {
        return this.up.size();
    }

    public void j(long j) {
        this.oq.addAndGet(j);
    }
}
