package com.bytedance.sdk.openadsdk.core.live.j;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.c;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements r {
    protected JSONObject cw;
    protected volatile Function<SparseArray<Object>, Object> j = null;
    protected volatile String xt;

    public void a_(String str) {
    }

    protected boolean a_(n nVar) {
        if (nVar == null) {
            return false;
        }
        return j(nVar.re(), nVar.ww());
    }

    protected int cw(n nVar) {
        i iVarM125if;
        if (1 != com.bytedance.sdk.openadsdk.core.live.xt.j().up()) {
            return 2;
        }
        if (!com.bytedance.sdk.openadsdk.core.live.up.j.j(nVar)) {
            return 3;
        }
        if (nVar != null && uf.xt(v.getContext()) && (iVarM125if = nVar.m125if()) != null) {
            String strXt = iVarM125if.xt();
            if (!TextUtils.isEmpty(strXt)) {
                Uri uri = Uri.parse(strXt);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                return uf.xt(v.getContext(), intent, true) ? 0 : 4;
            }
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public long cw() {
        return -1L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void j() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(String str, n nVar, long j) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return;
        }
        this.j = function;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void r(n nVar) {
    }

    protected abstract boolean x_();

    protected long xt(n nVar) {
        if (nVar == null) {
            return 0L;
        }
        String strRe = nVar.re();
        if (TextUtils.isEmpty(strRe)) {
            strRe = j(nVar.m125if());
        }
        try {
            return Long.parseLong(strRe);
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public boolean j(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (Long.parseLong(str) <= 0) {
                return false;
            }
            switch (i) {
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    protected String j(i iVar) {
        Map<String, String> mapJ;
        if (iVar == null) {
            return null;
        }
        String strXt = iVar.xt();
        if (TextUtils.isEmpty(strXt)) {
            return null;
        }
        if ((strXt.startsWith("snssdk2329") || strXt.startsWith("snssdk1128")) && (mapJ = c.j(strXt)) != null) {
            return mapJ.get("room_id");
        }
        return null;
    }

    protected String j(n nVar, String str, Map map) {
        if (map == null) {
            return str;
        }
        try {
            String str2 = (String) map.get("dpa_tag");
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            String strUp = com.bytedance.sdk.openadsdk.core.tj.v.up(nVar, str2);
            if (TextUtils.isEmpty(strUp)) {
                return str;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(strUp);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
            return jSONObject.toString();
        } catch (Exception e) {
            vl.xt("TTLiveSDkBridge", e);
            ws.j().j("getEcomLiveParams", e);
            return str;
        }
    }

    protected void j(n nVar, String str, int i, int i2, int i3) {
        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, str, i, i2, i3, x_());
    }

    protected boolean j(n nVar, int i) {
        return nVar.ww() == 7 || i == 103;
    }
}
