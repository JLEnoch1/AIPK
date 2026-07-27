package com.baidu.mapauto.auth.net.format;

import com.baidu.mapapi.http.HttpClient;
import java.io.File;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f5209c;

    static {
        String string = UUID.randomUUID().toString();
        f5207a = string;
        f5208b = "\r\n--" + string + HttpClient.NEWLINE;
        f5209c = "\r\n--" + string + "--\r\n";
    }

    public final String a(HashMap map) {
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof File) {
                throw new UnsupportedOperationException();
            }
            if (obj != null) {
                String string = obj.toString();
                sb.append(f5208b);
                sb.append("Content-Disposition: form-data; name=\"");
                sb.append(str);
                sb.append("\"\r\n");
                sb.append(HttpClient.NEWLINE);
                sb.append(string);
            }
        }
        sb.append(f5209c);
        return sb.toString();
    }
}
