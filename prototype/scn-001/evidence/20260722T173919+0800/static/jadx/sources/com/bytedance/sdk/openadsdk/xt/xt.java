package com.bytedance.sdk.openadsdk.xt;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.cw.cw;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.v.up;
import com.bytedance.sdk.openadsdk.l.g;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private Set<String> cw;
    private Map<String, com.bytedance.sdk.openadsdk.xt.j> j;
    private ReentrantLock xt;

    private static final class j {
        private static final xt j = new xt();
    }

    private JSONArray cw(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creatives");
        JSONArray jSONArray = new JSONArray();
        if (jSONArrayOptJSONArray2 == null) {
            return jSONArray;
        }
        for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("precache_brand_video")) != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    jSONArray.put(jSONArrayOptJSONArray.opt(i2));
                }
            }
        }
        return jSONArray;
    }

    private void delete(Map<String, com.bytedance.sdk.openadsdk.xt.j> map) {
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            map.get(it.next()).xt(g.j());
        }
    }

    private void r() {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.j.keySet().iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.openadsdk.xt.j jVar = this.j.get(it.next());
            if (jVar != null) {
                jSONArray.put(jVar.up());
            }
        }
        com.bytedance.sdk.openadsdk.core.xt.j().j("sdk_brand_video_cahce", jSONArray.toString());
    }

    private Map<String, com.bytedance.sdk.openadsdk.xt.j> up() {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, com.bytedance.sdk.openadsdk.xt.j>> it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, com.bytedance.sdk.openadsdk.xt.j> next = it.next();
            if (next.getValue().r()) {
                map.put(next.getKey(), next.getValue());
                it.remove();
            } else {
                arrayList.add(next.getValue());
            }
        }
        int size = this.j.size() - v.xt().os();
        if (size > 0) {
            Collections.sort(arrayList, new Comparator<com.bytedance.sdk.openadsdk.xt.j>() { // from class: com.bytedance.sdk.openadsdk.xt.xt.3
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public int compare(com.bytedance.sdk.openadsdk.xt.j jVar, com.bytedance.sdk.openadsdk.xt.j jVar2) {
                    long jCw = jVar2.cw() - jVar.cw();
                    if (jCw == 0) {
                        String strJ = g.j();
                        jCw = jVar.j(strJ) - jVar2.j(strJ);
                    }
                    return (int) jCw;
                }
            });
            for (int i = 0; i < size; i++) {
                com.bytedance.sdk.openadsdk.xt.j jVar = (com.bytedance.sdk.openadsdk.xt.j) arrayList.get(i);
                this.j.remove(jVar.xt());
                map.put(jVar.xt(), jVar);
            }
        }
        return map;
    }

    private com.bytedance.sdk.component.g.j xt() {
        return up.j().xt();
    }

    private xt() {
        this.j = new HashMap();
        this.xt = new ReentrantLock();
        this.cw = new HashSet();
        String strXt = com.bytedance.sdk.openadsdk.core.xt.j().xt("sdk_brand_video_cahce", "");
        if (TextUtils.isEmpty(strXt)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strXt);
            for (int i = 0; i < jSONArray.length(); i++) {
                xt(jSONArray.optJSONObject(i));
            }
        } catch (Throwable unused) {
        }
    }

    private void xt(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.xt.j jVar = new com.bytedance.sdk.openadsdk.xt.j(jSONObject);
            this.j.put(jVar.xt(), jVar);
        }
    }

    public static xt j() {
        return j.j;
    }

    public void j(JSONObject jSONObject) {
        final JSONArray jSONArrayCw = cw(jSONObject);
        if (jSONArrayCw == null || jSONArrayCw.length() == 0) {
            return;
        }
        tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.xt.xt.1
            @Override // java.lang.Runnable
            public void run() {
                jSONArrayCw.length();
                xt.this.j(jSONArrayCw);
            }
        }, 20000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(JSONArray jSONArray) {
        try {
            this.xt.lock();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                xt(jSONArray.optJSONObject(i));
            }
            Map<String, com.bytedance.sdk.openadsdk.xt.j> mapUp = up();
            int iCw = cw();
            r();
            delete(mapUp);
            this.xt.unlock();
            j(iCw);
        } catch (Throwable th) {
            this.xt.unlock();
            throw th;
        }
    }

    private int cw() {
        Iterator<String> it = this.j.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            r rVarJ = j(this.j.get(it.next()));
            if (rVarJ != null) {
                String strUp = rVarJ.up();
                String strI = rVarJ.i();
                String strAv = rVarJ.av();
                File file = new File(strUp, strI);
                if (!file.exists() || file.length() <= 0) {
                    i++;
                    if (this.cw.contains(strI)) {
                        vl.j("BrandVideoCacheManager", " task :" + strI + " is running!");
                    } else {
                        this.cw.add(strI);
                        j(strAv, strUp, strI);
                    }
                }
            }
        }
        return i;
    }

    private void j(int i) {
        File[] fileArrListFiles = new File(g.j()).listFiles();
        int iOs = v.xt().os();
        if (fileArrListFiles == null || fileArrListFiles.length <= iOs - i) {
            return;
        }
        for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
            String strJ = j(fileArrListFiles[i2]);
            if (!this.j.containsKey(strJ) && fileArrListFiles[i2].exists()) {
                fileArrListFiles[i2].delete();
                vl.xt("BrandVideoCacheManager", "delete not need:".concat(String.valueOf(strJ)));
            }
        }
    }

    private String j(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        return iLastIndexOf != -1 ? name.substring(0, iLastIndexOf) : name;
    }

    private void j(final String str, String str2, final String str3) {
        com.bytedance.sdk.component.g.xt.xt xtVarR = xt().r();
        xtVarR.j(str);
        xtVarR.j(str2, str3);
        xtVarR.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.xt.xt.2
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                xt.this.j(str3);
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                vl.xt("BrandVideoCacheManager", "download " + str + " failed: " + iOException);
                xt.this.j(str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str) {
        try {
            this.xt.lock();
            this.cw.remove(str);
        } finally {
            this.xt.unlock();
        }
    }

    private r j(com.bytedance.sdk.openadsdk.xt.j jVar) {
        if (jVar == null) {
            return null;
        }
        String strXt = jVar.xt();
        if (TextUtils.isEmpty(strXt)) {
            strXt = com.bytedance.sdk.component.utils.up.xt(jVar.j());
        }
        cw cwVar = new cw();
        cwVar.cw(jVar.j());
        cwVar.up(strXt);
        cwVar.up(0);
        r rVar = new r(g.j(), cwVar, cwVar, 0, 0);
        rVar.j(g.j());
        return rVar;
    }
}
