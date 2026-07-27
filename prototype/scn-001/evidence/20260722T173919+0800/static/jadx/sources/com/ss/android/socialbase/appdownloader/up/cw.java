package com.ss.android.socialbase.appdownloader.up;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.g.g;
import defpackage.wy4;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class cw {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f17824b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile cw f17825c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j<Integer, Bitmap> f17826a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17828b;

        a(String str, int i) {
            this.f17827a = str;
            this.f17828b = i;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            ByteArrayOutputStream byteArrayOutputStreamG;
            ByteArrayInputStream byteArrayInputStream;
            Closeable closeable;
            Throwable th;
            InputStream inputStreamJ;
            ByteArrayInputStream byteArrayInputStream2;
            Exception e;
            try {
                try {
                    g gVarJ = com.ss.android.socialbase.downloader.downloader.cw.j(true, 0, this.f17827a, null);
                    if (gVarJ == null) {
                        m.j(null, null, null, null);
                        return;
                    }
                    inputStreamJ = gVarJ.j();
                    try {
                        byteArrayOutputStreamG = cw.g(inputStreamJ);
                        try {
                            byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStreamG.toByteArray());
                            try {
                                byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStreamG.toByteArray());
                                try {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                                    int iG = wy4.g(com.ss.android.socialbase.downloader.downloader.cw.nd(), 44.0f);
                                    options.inSampleSize = cw.a(iG, iG, options);
                                    options.inJustDecodeBounds = false;
                                    cw.this.f17826a.put(Integer.valueOf(this.f17828b), BitmapFactory.decodeStream(byteArrayInputStream2, null, options));
                                    m.j(inputStreamJ, byteArrayOutputStreamG, byteArrayInputStream, byteArrayInputStream2);
                                    return;
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Exception e3) {
                                byteArrayInputStream2 = null;
                                e = e3;
                            } catch (Throwable th2) {
                                closeable = null;
                                th = th2;
                                m.j(inputStreamJ, byteArrayOutputStreamG, byteArrayInputStream, closeable);
                                throw th;
                            }
                        } catch (Exception e4) {
                            byteArrayInputStream2 = null;
                            e = e4;
                            byteArrayInputStream = null;
                        } catch (Throwable th3) {
                            closeable = null;
                            th = th3;
                            byteArrayInputStream = null;
                        }
                    } catch (Exception e5) {
                        byteArrayInputStream = null;
                        byteArrayInputStream2 = null;
                        e = e5;
                        byteArrayOutputStreamG = null;
                    } catch (Throwable th4) {
                        byteArrayInputStream = null;
                        closeable = null;
                        th = th4;
                        byteArrayOutputStreamG = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Exception e6) {
                byteArrayOutputStreamG = null;
                byteArrayInputStream = null;
                byteArrayInputStream2 = null;
                e = e6;
                inputStreamJ = null;
            } catch (Throwable th6) {
                byteArrayOutputStreamG = null;
                byteArrayInputStream = null;
                closeable = null;
                th = th6;
                inputStreamJ = null;
            }
            vl.j(e);
            m.j(inputStreamJ, byteArrayOutputStreamG, byteArrayInputStream, byteArrayInputStream2);
        }
    }

    private static class j<K, T> extends LinkedHashMap<K, T> {
        final int j;

        public j(int i, int i2) {
            super(i2, 0.75f, true);
            this.j = i;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, T> entry) {
            return size() > this.j;
        }
    }

    private cw() {
        this.f17826a = null;
        int i = f17824b;
        this.f17826a = new j<>(i, i / 2);
    }

    public static int a(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 > i || options.outHeight > i2) {
            return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
        }
        return 1;
    }

    public static cw d() {
        if (f17825c == null) {
            synchronized (cw.class) {
                if (f17825c == null) {
                    f17825c = new cw();
                }
            }
        }
        return f17825c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ByteArrayOutputStream g(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i < 0) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public Bitmap b(int i) {
        return this.f17826a.get(Integer.valueOf(i));
    }

    public void f(int i, String str) {
        if (TextUtils.isEmpty(str) || b(i) != null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.vl().submit(new a(str, i));
    }
}
