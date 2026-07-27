package com.bytedance.sdk.component.adexpress.j.cw;

import android.text.TextUtils;
import android.util.Pair;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private String cw;
    private String j;
    private Map<String, j> m = new ConcurrentHashMap();
    private List<C0274j> r;
    private xt up;
    private String xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.j.cw.j$j, reason: collision with other inner class name */
    public static class C0274j {
        private int cw;
        private String j;
        private String xt;

        public int cw() {
            return this.cw;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0274j)) {
                return super.equals(obj);
            }
            String str2 = this.j;
            if (str2 != null) {
                C0274j c0274j = (C0274j) obj;
                if (str2.equals(c0274j.j()) && (str = this.xt) != null && str.equals(c0274j.xt())) {
                    return true;
                }
            }
            return false;
        }

        public String j() {
            return this.j;
        }

        public String xt() {
            return this.xt;
        }

        public void j(String str) {
            this.j = str;
        }

        public void xt(String str) {
            this.xt = str;
        }

        public void j(int i) {
            this.cw = i;
        }
    }

    public static class xt {
        private List<Pair<String, String>> cw;
        private String j;
        private String xt;

        public String j() {
            return this.j;
        }

        public void xt(String str) {
            this.xt = str;
        }

        public void j(String str) {
            this.j = str;
        }

        public List<Pair<String, String>> xt() {
            return this.cw;
        }

        public void j(List<Pair<String, String>> list) {
            this.cw = list;
        }
    }

    public JSONObject ae() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", xt());
            jSONObject.putOpt("version", cw());
            jSONObject.putOpt("main", r());
            JSONArray jSONArray = new JSONArray();
            if (getResources() != null) {
                for (C0274j c0274j : getResources()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0274j.j());
                    jSONObject2.putOpt(FileAttachment.KEY_MD5, c0274j.xt());
                    jSONObject2.putOpt(MapBundleKey.MapObjKey.OBJ_LEVEL, Integer.valueOf(c0274j.cw()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.m.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z = false;
                for (String str : this.m.keySet()) {
                    j jVar = this.m.get(str);
                    if (jVar != null) {
                        jSONObject3.put(str, jVar.ae());
                        z = true;
                    }
                }
                if (z) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            xt xtVarUp = up();
            if (xtVarUp != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", xtVarUp.j);
                jSONObject4.put(FileAttachment.KEY_MD5, xtVarUp.xt);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> listXt = xtVarUp.xt();
                if (listXt != null) {
                    for (Pair<String, String> pair : listXt) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String cw() {
        return this.xt;
    }

    public List<C0274j> getResources() {
        if (this.r == null) {
            this.r = new ArrayList();
        }
        return this.r;
    }

    public Map<String, j> j() {
        return this.m;
    }

    public boolean m() {
        return (TextUtils.isEmpty(r()) || TextUtils.isEmpty(cw()) || TextUtils.isEmpty(xt())) ? false : true;
    }

    public String r() {
        return this.cw;
    }

    public String tl() {
        JSONObject jSONObjectAe;
        if (!m() || (jSONObjectAe = ae()) == null) {
            return null;
        }
        return jSONObjectAe.toString();
    }

    public xt up() {
        return this.up;
    }

    public String xt() {
        return this.j;
    }

    public static j r(String str) {
        if (str == null) {
            return null;
        }
        try {
            return j(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void cw(String str) {
        this.cw = str;
    }

    public void j(String str) {
        this.j = str;
    }

    public void xt(String str) {
        this.xt = str;
    }

    public void j(xt xtVar) {
        this.up = xtVar;
    }

    public void j(List<C0274j> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.r = list;
    }

    public static j j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        j jVar = new j();
        jVar.j(jSONObject.optString("name"));
        jVar.xt(jSONObject.optString("version"));
        jVar.cw(jSONObject.optString("main"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                C0274j c0274j = new C0274j();
                c0274j.j(jSONObjectOptJSONObject2.optString("url"));
                c0274j.xt(jSONObjectOptJSONObject2.optString(FileAttachment.KEY_MD5));
                c0274j.j(jSONObjectOptJSONObject2.optInt(MapBundleKey.MapObjKey.OBJ_LEVEL));
                arrayList.add(c0274j);
            }
        }
        jVar.j(arrayList);
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("engines");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    j jVarJ = j(jSONObjectOptJSONObject3.optJSONObject(next));
                    if (jVarJ != null) {
                        jVar.j().put(next, jVarJ);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        if (jSONObject.has("resources_archive") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            xt xtVar = new xt();
            xtVar.j(jSONObjectOptJSONObject.optString("url"));
            xtVar.xt(jSONObjectOptJSONObject.optString(FileAttachment.KEY_MD5));
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("map");
            if (jSONObjectOptJSONObject4 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    arrayList2.add(new Pair<>(next2, jSONObjectOptJSONObject4.optString(next2)));
                }
                xtVar.j(arrayList2);
            }
            jVar.j(xtVar);
        }
        if (jVar.m()) {
            return jVar;
        }
        return null;
    }
}
