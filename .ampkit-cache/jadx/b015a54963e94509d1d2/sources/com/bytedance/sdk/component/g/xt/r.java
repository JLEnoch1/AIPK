package com.bytedance.sdk.component.g.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {
    protected vl cw;
    private Map<String, Object> j;
    private Object xt;
    protected String r = null;
    protected final Map<String, String> up = new HashMap();
    protected String m = null;
    protected boolean ae = false;

    public r(vl vlVar) {
        this.cw = vlVar;
        xt(UUID.randomUUID().toString());
    }

    public Map<String, Object> cw() {
        return this.j;
    }

    public abstract com.bytedance.sdk.component.g.xt j();

    public void j(String str) {
        this.m = str;
    }

    public void r(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.up.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public void up(Map<String, Object> map) {
        this.j = map;
    }

    public void xt(String str, String str2) {
        this.up.put(str, str2);
    }

    protected void j(ws.j jVar) {
        if (jVar != null && this.up.size() > 0) {
            for (Map.Entry<String, String> entry : this.up.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    jVar.xt(key, value);
                }
            }
        }
    }

    public void xt(String str) {
        this.r = str;
    }

    public Object r() {
        return this.xt;
    }

    public String xt() {
        return this.r;
    }

    public void j(boolean z) {
        this.ae = z;
    }
}
