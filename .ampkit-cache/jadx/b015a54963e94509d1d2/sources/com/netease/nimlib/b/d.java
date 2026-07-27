package com.netease.nimlib.b;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14335c;
    private String d;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14338c;
        private String d;

        public a(JSONObject jSONObject, int i, int i2, String str) {
            this.f14337b = 0;
            this.f14338c = 0;
            this.d = "";
            try {
                this.f14336a = jSONObject.getString("key");
                this.f14337b = jSONObject.optInt("match");
                this.f14338c = jSONObject.optInt("operate");
                String strOptString = jSONObject.optString("config");
                this.d = strOptString;
                int i3 = this.f14337b;
                if (i3 != 0) {
                    i = i3;
                }
                this.f14337b = i;
                int i4 = this.f14338c;
                if (i4 != 0) {
                    i2 = i4;
                }
                this.f14338c = i2;
                if (!TextUtils.isEmpty(strOptString)) {
                    str = this.d;
                }
                this.d = str;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        public String a() {
            return this.f14336a;
        }

        public int b() {
            return this.f14337b;
        }

        public int c() {
            return this.f14338c;
        }
    }

    public d(JSONObject jSONObject, List<a> list, List<a> list2, List<a> list3) {
        try {
            this.f14333a = jSONObject.optString("name");
            this.f14335c = jSONObject.optInt("operate");
            this.f14334b = jSONObject.optInt("match");
            this.d = jSONObject.optString("config");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            if (jSONArray == null) {
                return;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2 != null) {
                    a aVar = new a(jSONObject2, this.f14334b, this.f14335c, this.d);
                    int iC = aVar.c();
                    if (iC == 1) {
                        list.add(aVar);
                    } else if (iC == 2) {
                        list2.add(aVar);
                    } else if (iC == 3) {
                        list3.add(aVar);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public int a() {
        return this.f14335c;
    }
}
