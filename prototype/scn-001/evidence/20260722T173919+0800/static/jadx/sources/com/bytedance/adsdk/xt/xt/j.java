package com.bytedance.adsdk.xt.xt;

import com.bytedance.adsdk.xt.xt.cw.j.ae;
import com.bytedance.adsdk.xt.xt.cw.j.cw;
import com.bytedance.adsdk.xt.xt.cw.j.g;
import com.bytedance.adsdk.xt.xt.cw.j.m;
import com.bytedance.adsdk.xt.xt.cw.j.oq;
import com.bytedance.adsdk.xt.xt.cw.j.r;
import com.bytedance.adsdk.xt.xt.cw.j.tl;
import com.bytedance.adsdk.xt.xt.cw.j.up;
import com.bytedance.adsdk.xt.xt.cw.j.xt;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final com.bytedance.adsdk.xt.xt.cw.j j;
    private com.bytedance.adsdk.xt.xt.xt.j cw;
    private Deque<com.bytedance.adsdk.xt.xt.xt.j> r = new LinkedList();
    private String up;
    private final com.bytedance.adsdk.xt.xt.cw.j xt;

    static {
        int i = 8;
        m[] mVarArr = {new oq(), new r(), new g(), new xt(), new up(), new com.bytedance.adsdk.xt.xt.cw.j.j(), new ae(), new cw(), new tl()};
        final com.bytedance.adsdk.xt.xt.cw.j jVar = new com.bytedance.adsdk.xt.xt.cw.j() { // from class: com.bytedance.adsdk.xt.xt.j.1
            @Override // com.bytedance.adsdk.xt.xt.cw.j
            public int j(String str, int i2, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque) {
                return i2;
            }
        };
        while (i >= 0) {
            final m mVar = mVarArr[i];
            i--;
            jVar = new com.bytedance.adsdk.xt.xt.cw.j() { // from class: com.bytedance.adsdk.xt.xt.j.2
                @Override // com.bytedance.adsdk.xt.xt.cw.j
                public int j(String str, int i2, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque) {
                    return mVar.j(str, i2, deque, jVar);
                }
            };
        }
        j = jVar;
    }

    private j(String str, com.bytedance.adsdk.xt.xt.cw.j jVar) {
        this.xt = jVar;
        this.up = str;
        try {
            j();
        } catch (Exception e) {
            throw new com.bytedance.adsdk.xt.j.xt(str, e);
        }
    }

    public static j j(String str) {
        return new j(str, j);
    }

    private void j() {
        int length = this.up.length();
        int i = 0;
        while (i < length) {
            int iJ = this.xt.j(this.up, i, this.r);
            if (iJ == i) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.up.substring(0, i));
            }
            i = iJ;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.xt.xt.xt.j jVarPollFirst = this.r.pollFirst();
            if (jVarPollFirst == null) {
                this.cw = com.bytedance.adsdk.xt.xt.up.xt.j(arrayList, this.up, i);
                this.r = null;
                return;
            }
            arrayList.add(0, jVarPollFirst);
        }
    }

    public <T> T j(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("default_key", jSONObject);
        return (T) j(map);
    }

    public <T> T j(Map<String, JSONObject> map) {
        return (T) this.cw.j(map);
    }
}
