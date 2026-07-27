package com.bytedance.adsdk.lottie.cw;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class j implements r {
    private final HttpURLConnection j;

    public j(HttpURLConnection httpURLConnection) {
        this.j = httpURLConnection;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.j.disconnect();
    }

    @Override // com.bytedance.adsdk.lottie.cw.r
    public String cw() {
        return this.j.getContentType();
    }

    @Override // com.bytedance.adsdk.lottie.cw.r
    public boolean j() {
        try {
            return this.j.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.bytedance.adsdk.lottie.cw.r
    public String r() {
        try {
            if (j()) {
                return null;
            }
            return "Unable to fetch " + this.j.getURL() + ". Failed with " + this.j.getResponseCode() + "\n" + j(this.j);
        } catch (IOException e) {
            com.bytedance.adsdk.lottie.up.up.j("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // com.bytedance.adsdk.lottie.cw.r
    public InputStream xt() throws IOException {
        return this.j.getInputStream();
    }

    private String j(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }
}
