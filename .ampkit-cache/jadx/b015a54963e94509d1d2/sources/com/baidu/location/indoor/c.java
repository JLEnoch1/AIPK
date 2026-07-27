package com.baidu.location.indoor;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.b.r;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CopyOnWriteArrayList<com.baidu.location.indoor.b> f4441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CopyOnWriteArrayList<l> f4442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f4443c;
    private a d;
    private boolean e;
    private com.baidu.location.indoor.b f;
    private long g;
    private String h;
    private l i;

    /* JADX INFO: renamed from: com.baidu.location.indoor.c$1, reason: invalid class name */
    class AnonymousClass1 {
    }

    class a extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f4445b;

        @Override // com.baidu.location.h.g
        public void a(boolean z) throws Throwable {
            if (z && !TextUtils.isEmpty(this.dA)) {
                try {
                    byte[] bArrB = com.baidu.location.h.i.b(Base64.decode(new JSONObject(this.dA).optString("data").getBytes(), 0));
                    String str = bArrB != null ? new String(bArrB, "UTF-8") : "";
                    JSONObject jSONObject = new JSONObject(str);
                    if (this.f4445b.f4443c != null) {
                        this.f4445b.f4443c.getString("Indoor-> BleWalkNavConfig_ver", "0");
                        String string = jSONObject.has("ver") ? jSONObject.getString("ver") : null;
                        SharedPreferences.Editor editorEdit = this.f4445b.f4443c.edit();
                        editorEdit.putString("Indoor-> BleWalkNavConfig_data", str);
                        editorEdit.putString("Indoor-> BleWalkNavConfig_ver", string);
                        editorEdit.apply();
                        this.f4445b.a(str);
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        this.f4445b.g = jCurrentTimeMillis;
                        editorEdit.putLong("Indoor-> BleWalkNavConfig_lastCheckTime", jCurrentTimeMillis);
                        editorEdit.putString("Indoor-> BleWalkNavConfig_cityCode", this.f4445b.h);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
            this.f4444a = false;
        }

        @Override // com.baidu.location.h.g
        public void b() {
            this.dz = 2;
            this.f4445b.f4443c.getString("Indoor-> BleWalkNavConfig_ver", "0");
            this.dB.put("ver", "0");
            this.dB.put("newIn", "newIn");
            this.dB.put("sdk", Float.valueOf(9.521f));
            this.dB.put("stp", 1);
            this.dB.put("city_code", this.f4445b.h);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f4446a = new c(null);
    }

    private c() {
        this.f4443c = null;
        this.d = null;
        this.e = false;
        this.f = null;
        this.g = 0L;
        this.h = "";
        this.i = null;
        this.h = r.a().a("mapcity", "");
    }

    /* synthetic */ c(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static c a() {
        return b.f4446a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("city_indoor_loc_rects")) {
                JSONArray jSONArray = jSONObject.getJSONArray("city_indoor_loc_rects");
                if (jSONArray.length() > 0) {
                    ArrayList<com.baidu.location.indoor.b> arrayList = new ArrayList<>();
                    ArrayList<l> arrayList2 = new ArrayList<>();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.has("city_code")) {
                                jSONObjectOptJSONObject.optString("city_code");
                            }
                            a(jSONObjectOptJSONObject, arrayList);
                            b(jSONObjectOptJSONObject, arrayList2);
                        }
                    }
                    a(arrayList);
                    b(arrayList2);
                }
            }
        } catch (Exception unused) {
        }
    }

    private void a(ArrayList<com.baidu.location.indoor.b> arrayList) {
        CopyOnWriteArrayList<com.baidu.location.indoor.b> copyOnWriteArrayList = this.f4441a;
        if (copyOnWriteArrayList == null) {
            this.f4441a = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.size() > 0) {
            this.f4441a.clear();
        }
        if (arrayList.size() > 0) {
            this.f4441a.addAll(arrayList);
        }
    }

    private void a(JSONObject jSONObject, ArrayList<com.baidu.location.indoor.b> arrayList) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("indoor_loc_rect_info") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("indoor_loc_rect_info")) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(new com.baidu.location.indoor.b(jSONArrayOptJSONArray.optJSONObject(i)));
        }
    }

    private void b(ArrayList<l> arrayList) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.f4442b;
        if (copyOnWriteArrayList == null) {
            this.f4442b = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.size() > 0) {
            this.f4442b.clear();
        }
        if (arrayList.size() > 0) {
            this.f4442b.addAll(arrayList);
        }
    }

    private void b(JSONObject jSONObject, ArrayList<l> arrayList) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("outdoor_loc_rect_info") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("outdoor_loc_rect_info")) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(new l(jSONArrayOptJSONArray.optJSONObject(i)));
        }
    }

    public synchronized com.baidu.location.indoor.b b() {
        return this.f;
    }
}
