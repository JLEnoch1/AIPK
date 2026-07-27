package com.bytedance.sdk.component.xt.j.j.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.cw.xt.l;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.i;
import com.bytedance.sdk.component.xt.j.jy;
import com.bytedance.sdk.component.xt.j.qv;
import com.bytedance.sdk.component.xt.j.ws;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public class m extends av {
    public long cw;
    HttpURLConnection j;
    public long r;
    l up = null;
    ws xt;

    public m(HttpURLConnection httpURLConnection, ws wsVar) {
        this.j = httpURLConnection;
        this.xt = wsVar;
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public com.bytedance.sdk.component.xt.j.m ae() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.j.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!Headers.KEY_CONTENT_RANGE.equalsIgnoreCase(entry.getKey()) || cw() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.bytedance.sdk.component.xt.j.m((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.bytedance.sdk.component.xt.j.av, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            m().close();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public int cw() {
        try {
            return this.j.getResponseCode();
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public qv g() {
        return new qv(this.up);
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public long j() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public i m() {
        try {
            return new ae(this.j);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public boolean r() {
        return cw() >= 200 && cw() < 300;
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public jy tl() {
        return jy.HTTP_1_1;
    }

    public String toString() {
        return "";
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public String up() throws IOException {
        return this.j.getResponseMessage();
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public long xt() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public String j(String str) {
        return this.j.getHeaderField(str);
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public String j(String str, String str2) {
        return !TextUtils.isEmpty(j(str)) ? j(str) : str2;
    }
}
