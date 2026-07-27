package com.baidu.platform.comapi.util;

import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JsonBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f6004a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6005b = false;

    private void a() {
        if (this.f6005b) {
            this.f6004a.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
    }

    private void b() {
        this.f6005b = true;
    }

    private void c() {
        this.f6005b = false;
    }

    public JsonBuilder arrayValue() {
        a();
        this.f6004a.append("[");
        c();
        return this;
    }

    public JsonBuilder endArrayValue() {
        this.f6004a.append("]");
        b();
        return this;
    }

    public JsonBuilder endObject() {
        this.f6004a.append("}");
        b();
        return this;
    }

    public String getJson() {
        return this.f6004a.toString();
    }

    public JsonBuilder key(String str) {
        a();
        this.f6004a.append(JSONObject.quote(str));
        this.f6004a.append(Constants.COLON_SEPARATOR);
        c();
        return this;
    }

    public JsonBuilder object() {
        a();
        this.f6004a.append("{");
        c();
        return this;
    }

    public JsonBuilder objectValue(String str) {
        a();
        this.f6004a.append(str);
        b();
        return this;
    }

    public JsonBuilder putObjectValue(String str, String str2) {
        if (str2 != null) {
            key(str).objectValue(str2);
        }
        return this;
    }

    public JsonBuilder putStringValue(String str, String str2) {
        if (str2 != null) {
            key(str).value(str2);
        }
        return this;
    }

    public void reset() {
        this.f6004a.setLength(0);
        this.f6005b = false;
    }

    public String toString() {
        return getJson();
    }

    public JsonBuilder value(boolean z) {
        a();
        this.f6004a.append(z);
        b();
        return this;
    }

    public JsonBuilder valueDirect(String str) {
        a();
        this.f6004a.append(str);
        b();
        return this;
    }

    public JsonBuilder value(int i) {
        a();
        this.f6004a.append(i);
        b();
        return this;
    }

    public JsonBuilder value(long j) {
        a();
        this.f6004a.append(j);
        b();
        return this;
    }

    public JsonBuilder value(double d) {
        a();
        this.f6004a.append(String.valueOf(d));
        b();
        return this;
    }

    public JsonBuilder value(String str) {
        a();
        this.f6004a.append(JSONObject.quote(str));
        b();
        return this;
    }

    public JsonBuilder value(Object obj) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (obj instanceof Byte) {
                return value((int) number.byteValue());
            }
            if (obj instanceof Short) {
                return value((int) number.shortValue());
            }
            if (obj instanceof Integer) {
                return value(number.intValue());
            }
            if (obj instanceof Long) {
                return value(number.longValue());
            }
            if (obj instanceof Float) {
                return value(number.floatValue());
            }
            if (obj instanceof Double) {
                return value(number.doubleValue());
            }
        }
        return value(obj.toString());
    }
}
