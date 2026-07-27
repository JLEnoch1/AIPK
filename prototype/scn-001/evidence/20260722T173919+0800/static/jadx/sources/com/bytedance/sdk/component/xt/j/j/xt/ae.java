package com.bytedance.sdk.component.xt.j.j.xt;

import com.bytedance.sdk.component.xt.j.i;
import com.bytedance.sdk.component.xt.j.oq;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends i {
    HttpURLConnection j;
    InputStream xt;

    ae(HttpURLConnection httpURLConnection) throws IOException {
        this.j = httpURLConnection;
        this.xt = new up(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.xt.j.i, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.xt.close();
            this.j.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public InputStream cw() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public long j() {
        try {
            return this.j.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public byte[] r() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i = this.xt.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, i);
                } catch (Exception unused) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return new byte[0];
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th;
                }
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (Throwable unused4) {
            }
            return byteArray;
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public oq up() {
        if (this.j.getContentType() != null) {
            return oq.j(this.j.getContentType());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public String xt() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.xt));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
                stringBuffer.append(line + "\n");
            }
        } catch (Exception unused) {
            return "";
        }
    }
}
