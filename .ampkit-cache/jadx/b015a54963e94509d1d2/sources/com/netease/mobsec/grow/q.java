package com.netease.mobsec.grow;

import android.content.Context;
import com.umeng.analytics.pro.by;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14150a;

    public static class a extends Exception {
    }

    public q(Context context) {
        this.f14150a = context;
    }

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 211) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 45) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x02a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(byte[] bArr) throws Throwable {
        HttpURLConnection httpURLConnection;
        String str;
        try {
            boolean z = false;
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(a(new char[]{'*', 240, 128, 241, 199, 171, 252, 137, '@', 209, 'V', 'h', 29, 209, '!', 179, ')', 'A', 'k', 208, 'A', 243, 167, 227, 133, 'Y', 'v', 2, 134, 224, 149, '*', ')', 11, 193, 'Z', 155, 137, 231}, "\u0380ͻ˿ɧʶʿ")).openConnection(Proxy.NO_PROXY);
            try {
                if (httpURLConnection2 instanceof HttpsURLConnection) {
                    SSLContext sSLContext = SSLContext.getInstance(a(new char[]{'d', '=', 172}, "˾̽ɾɥ̀͛"));
                    sSLContext.init(null, null, new SecureRandom());
                    ((HttpsURLConnection) httpURLConnection2).setSSLSocketFactory(sSLContext.getSocketFactory());
                }
                httpURLConnection2.setRequestMethod(a(new char[]{'b', 189, 146, '0'}, "˪̺ɯ͍ʅʺ"));
                httpURLConnection2.setRequestProperty(a(new char[]{181, 5, '-', 16, 214, 186, '7', 180, 'P', 145, 'X', 145}, "Ͷˀ͟ɬ̻Ͱ"), a(new char[]{151, 203, 'z', '+', '0', 182, 143, '3', ';', '3', 198, '=', '6', 145, 202, 235, 143, 133, 217, 'C', 237, 18, 240, 'u', 206, 'Q', 27, 'x', '?', 188, 238, '3', 'U', 24, 135, '$', 255, 'H'}, "̥Ͷ̭̋ɰʞ"));
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setDoInput(true);
                httpURLConnection2.setConnectTimeout(by.f18323b);
                httpURLConnection2.setReadTimeout(by.f18323b);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setFixedLengthStreamingMode(bArr.length);
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                if (httpURLConnection2.getResponseCode() != 200) {
                    throw new a();
                }
                InputStream inputStream = httpURLConnection2.getInputStream();
                String strA = a(new char[]{212, 31, 'C', 145, 199}, "ͻ˴˧̹˽˷");
                if (inputStream != null) {
                    int length = strA.length();
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = true;
                            break;
                        }
                        if (!Character.isWhitespace(strA.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                    if (z) {
                        str = null;
                    } else {
                        try {
                            str = new String(h.a(inputStream), strA);
                        } catch (UnsupportedEncodingException unused) {
                            str = null;
                        }
                    }
                }
                httpURLConnection2.disconnect();
                return str;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
    }
}
