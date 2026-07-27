package com.netease.nimlib.n.d.a;

import com.netease.nimlib.n.b.f;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class a implements com.netease.nimlib.n.d.a.a.c {
    @Override // com.netease.nimlib.n.d.a.a.c
    public boolean a(com.netease.nimlib.n.e.d dVar) {
        if (!Objects.equals(dVar.g(), String.valueOf(f.kHTTP.a())) && !Objects.equals(dVar.g(), String.valueOf(f.kTCP.a()))) {
            return false;
        }
        Iterator<com.netease.nimlib.n.c.d> it = dVar.m().iterator();
        while (it.hasNext()) {
            if (Boolean.FALSE.equals(it.next().c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.netease.nimlib.n.d.a.a.c
    public boolean a(Map<String, Object> map) {
        try {
            if (Objects.equals(map.get(com.umeng.ccg.a.z), String.valueOf(f.kHTTP.a())) || Objects.equals(map.get(com.umeng.ccg.a.z), String.valueOf(f.kTCP.a()))) {
                Object obj = map.get("extension");
                if (!(obj instanceof JSONArray)) {
                    return false;
                }
                JSONArray jSONArray = (JSONArray) obj;
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (Boolean.FALSE.equals(jSONArray.optJSONObject(i).opt("net_connect"))) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }
}
