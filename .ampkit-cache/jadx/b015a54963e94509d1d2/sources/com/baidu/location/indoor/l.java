package com.baidu.location.indoor;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4521c;

    private enum a {
        UNKNOWN(0),
        NORMAL(1);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4524c;

        a(int i) {
            this.f4524c = i;
        }

        public int a() {
            return this.f4524c;
        }
    }

    public l(JSONObject jSONObject) {
        this.f4519a = "";
        this.f4520b = 0;
        this.f4521c = 0;
        try {
            if (jSONObject.has("rect_type")) {
                int iOptInt = jSONObject.optInt("rect_type");
                a aVar = a.NORMAL;
                if ((iOptInt & aVar.a()) == aVar.a()) {
                    this.f4521c = 1;
                } else {
                    this.f4521c = 0;
                }
            }
            if (jSONObject.has("is_support_poi_data")) {
                this.f4520b = jSONObject.optInt("is_support_poi_data");
            }
            if (jSONObject.has("city_code")) {
                this.f4519a = jSONObject.optString("city_code");
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "OutdoorParkingArea{cityCode='" + this.f4519a + "', isSupportPoiData=" + this.f4520b + ", isOutdoorParkingRect=" + this.f4521c + '}';
    }
}
