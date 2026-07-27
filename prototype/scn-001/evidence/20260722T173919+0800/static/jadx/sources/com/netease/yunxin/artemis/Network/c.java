package com.netease.yunxin.artemis.Network;

import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f17588a = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashMap<String, String> f17589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f17590c;
    private Charset d;

    public c() {
        this.f17589b = new HashMap<>();
        this.f17590c = null;
        this.d = f17588a;
    }

    public final String a() {
        try {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : this.f17589b.entrySet()) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(URLEncoder.encode(entry.getKey(), this.d.name()));
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(URLEncoder.encode(entry.getValue(), this.d.name()));
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public final String b() {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : this.f17589b.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public c(HashMap<String, String> map) {
        this();
        this.f17589b = map;
    }

    public c(byte[] bArr) {
        this();
        this.f17590c = bArr;
    }

    public final void a(String str, String str2) {
        this.f17589b.put(str, str2);
    }

    public final String a(String str) {
        return this.f17589b.get(str);
    }
}
