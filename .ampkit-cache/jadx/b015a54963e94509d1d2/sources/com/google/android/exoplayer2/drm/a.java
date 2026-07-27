package com.google.android.exoplayer2.drm;

import com.xiaomi.mipush.sdk.Constants;
import defpackage.p54;
import defpackage.yy1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class a {
    public static byte[] a(byte[] bArr) {
        return p54.f25124a >= 27 ? bArr : p54.n0(c(p54.D(bArr)));
    }

    public static byte[] b(byte[] bArr) {
        if (p54.f25124a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(p54.D(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(d(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return p54.n0(sb.toString());
        } catch (JSONException e) {
            yy1.d("ClearKeyUtil", "Failed to adjust response data: " + p54.D(bArr), e);
            return bArr;
        }
    }

    private static String c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    private static String d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
