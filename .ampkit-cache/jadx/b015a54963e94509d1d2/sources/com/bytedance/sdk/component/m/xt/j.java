package com.bytedance.sdk.component.m.xt;

import com.bytedance.sdk.component.utils.vl;
import com.taobao.agoo.a.a.b;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.sdk.component.m.r<r> {
    private Map<String, String> j(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list != null && list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(5:46|3|4|51|5)|(7:49|6|(1:8)(1:54)|38|39|40|41)|9|47|10|(2:12|13)|14|40|41|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    @Override // com.bytedance.sdk.component.m.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r<byte[]> call(com.bytedance.sdk.component.m.up upVar) throws Throwable {
        Closeable closeable;
        InputStream inputStream;
        byte[] byteArray;
        ?? byteArrayOutputStream;
        String message;
        ?? r6;
        HttpURLConnection httpURLConnection;
        byte[] bArr;
        InputStream inputStream2 = null;
        Map<String, String> mapJ = null;
        int i = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(upVar.j()).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
            } catch (Throwable th) {
                th = th;
            }
            try {
                bArr = new byte[1024];
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (MalformedURLException e) {
                e = e;
                byteArray = null;
                byteArrayOutputStream = byteArray;
            } catch (IOException e2) {
                e = e2;
                byteArray = null;
                byteArrayOutputStream = byteArray;
                vl.xt("InternalHttpClient", "IOException:" + e.getMessage());
                message = e.getMessage();
                r6 = byteArrayOutputStream;
                com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream);
                com.bytedance.sdk.component.m.cw.cw.xt.j(r6);
                return new r<>(i, byteArray, message, mapJ);
            } catch (Throwable th2) {
                th = th2;
                closeable = null;
                inputStream2 = inputStream;
                com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream2);
                com.bytedance.sdk.component.m.cw.cw.xt.j(closeable);
                throw th;
            }
        } catch (MalformedURLException e3) {
            e = e3;
            inputStream = null;
            byteArray = null;
        } catch (IOException e4) {
            e = e4;
            inputStream = null;
            byteArray = null;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream2);
            com.bytedance.sdk.component.m.cw.cw.xt.j(closeable);
            throw th;
        }
        while (true) {
            try {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (MalformedURLException e5) {
                e = e5;
                byteArray = null;
            } catch (IOException e6) {
                e = e6;
                byteArray = null;
            }
            vl.xt("InternalHttpClient", "MalformedURLException:" + e.getMessage());
            message = e.getMessage();
            r6 = byteArrayOutputStream;
            com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream);
            com.bytedance.sdk.component.m.cw.cw.xt.j(r6);
            return new r<>(i, byteArray, message, mapJ);
        }
        i = 200;
        byteArray = byteArrayOutputStream.toByteArray();
        mapJ = upVar.xt() ? j(httpURLConnection) : null;
        com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream);
        com.bytedance.sdk.component.m.cw.cw.xt.j(byteArrayOutputStream);
        message = b.JSON_SUCCESS;
        return new r<>(i, byteArray, message, mapJ);
    }
}
