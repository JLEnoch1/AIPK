package com.alibaba.sdk.android.push.e;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public static String a(int i, int i2, String str) throws com.alibaba.sdk.android.push.a.f {
        try {
            if (i2 == 200) {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("code");
                if (string.equals("OK")) {
                    return jSONObject.has("data") ? a(i, jSONObject.getString("data")) : "";
                }
                throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.b(string, jSONObject.getString("message")));
            }
            throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.p.copy().msg("请求失败" + i2).detail("requestType:" + i).build());
        } catch (JSONException e) {
            throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.i.copy().msg(e.getMessage()).detail("content: " + str).build());
        }
    }

    public static String a(int i, String str) throws com.alibaba.sdk.android.push.a.f {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (i == com.alibaba.sdk.android.push.common.util.a.d.LIST_TAGS.a()) {
                return jSONObject.getString("tags");
            }
            if (i == com.alibaba.sdk.android.push.common.util.a.d.LIST_ALIASES.a()) {
                return jSONObject.getString("alias");
            }
            if (i == com.alibaba.sdk.android.push.common.util.a.d.CONFIG.a()) {
                return jSONObject.getString("deviceId");
            }
            if (i == com.alibaba.sdk.android.push.common.util.a.d.CHECK_PUSH_STATUS.a()) {
                return jSONObject.getBoolean("status") ? "on" : "off";
            }
            throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.i.copy().detail("unknown request type " + i).detail("data : " + str).build());
        } catch (JSONException e) {
            throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.i.copy().detail(e.getMessage()).detail("data : " + str).build());
        }
    }

    public static String a(int i, HttpURLConnection httpURLConnection) throws com.alibaba.sdk.android.push.a.f {
        try {
            if (httpURLConnection.getResponseCode() == 200) {
                JSONObject jSONObject = new JSONObject(a(httpURLConnection));
                String string = jSONObject.getString("code");
                if (string.equals("OK")) {
                    return jSONObject.has("data") ? a(i, jSONObject.getString("data")) : "";
                }
                throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.b(string, jSONObject.getString("message")));
            }
            throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.p.copy().msg("请求失败" + httpURLConnection.getResponseCode()).detail("requestType:" + i).build());
        } catch (IOException e) {
            throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.h.copy().msg(e.getMessage()).detail(Log.getStackTraceString(e)).build());
        } catch (JSONException e2) {
            throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.i.copy().msg(e2.getMessage()).detail("content: " + ((String) null)).build());
        }
    }

    private static String a(HttpURLConnection httpURLConnection) throws IOException {
        int i;
        InputStream inputStream = httpURLConnection.getInputStream();
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        while (!Thread.interrupted() && (i = inputStream.read(bArr)) != -1) {
            byteArrayOutputStream.write(bArr, 0, i);
        }
        return byteArrayOutputStream.toString("utf-8");
    }
}
