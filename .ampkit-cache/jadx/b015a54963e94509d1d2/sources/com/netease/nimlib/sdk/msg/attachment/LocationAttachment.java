package com.netease.nimlib.sdk.msg.attachment;

import com.netease.nimlib.o.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class LocationAttachment implements MsgAttachment {
    public static final String KEY_DESC = "title";
    public static final String KEY_LATITUDE = "lat";
    public static final String KEY_LONGITUDE = "lng";
    private String address;
    private double latitude;
    private double longitude;

    public LocationAttachment() {
    }

    private void fromJson(String str) {
        JSONObject jSONObjectA = l.a(str);
        this.latitude = l.d(jSONObjectA, "lat");
        this.longitude = l.d(jSONObjectA, "lng");
        this.address = l.e(jSONObjectA, "title");
    }

    public String getAddress() {
        return this.address;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.MsgAttachment
    public String toJson(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lat", this.latitude);
            jSONObject.put("lng", this.longitude);
            jSONObject.put("title", this.address);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public LocationAttachment(String str) {
        fromJson(str);
    }
}
