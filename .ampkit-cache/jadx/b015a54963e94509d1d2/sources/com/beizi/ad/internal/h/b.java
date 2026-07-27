package com.beizi.ad.internal.h;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    public interface a {
        @UiThread
        void a();

        @UiThread
        void a(InterfaceC0134b interfaceC0134b);

        @UiThread
        void a(d dVar);
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.h.b$b, reason: collision with other inner class name */
    public interface InterfaceC0134b {
        @UiThread
        void a(int i);

        @UiThread
        void a(long j, long j2);

        @WorkerThread
        boolean a(File file);

        @UiThread
        void b(File file);
    }

    public static final class c implements a, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private HandlerThread f6579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private InterfaceC0134b f6580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Handler f6581c;
        private Handler d = new Handler(Looper.getMainLooper());
        private d e;

        public c() {
            HandlerThread handlerThread = new HandlerThread("download");
            this.f6579a = handlerThread;
            handlerThread.start();
            this.f6581c = new Handler(this.f6579a.getLooper());
        }

        private void b(final File file) {
            this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.b.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f6580b != null) {
                        c.this.f6580b.b(file);
                    }
                }
            });
        }

        @Override // java.lang.Runnable
        @WorkerThread
        public void run() throws Throwable {
            HttpURLConnection httpURLConnection;
            InputStream inputStream;
            byte[] bArr;
            RandomAccessFile randomAccessFile;
            d dVar = this.e;
            dVar.f6589a = true;
            File file = new File(dVar.e);
            if (!file.exists() && !file.mkdirs()) {
                a(3);
                return;
            }
            String str = dVar.e + File.separator + dVar.f;
            File file2 = new File(str);
            RandomAccessFile randomAccessFile2 = null;
            try {
                httpURLConnection = (HttpURLConnection) new URL(dVar.d).openConnection();
                try {
                    if (dVar.h != 0) {
                        httpURLConnection.setRequestProperty(Headers.KEY_RANGE, "bytes=" + dVar.h + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    }
                    httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200 || responseCode == 206) {
                        String headerField = httpURLConnection.getHeaderField(Headers.KEY_CONTENT_DISPOSITION);
                        String contentType = httpURLConnection.getContentType();
                        long contentLengthLong = Build.VERSION.SDK_INT >= 24 ? httpURLConnection.getContentLengthLong() : httpURLConnection.getContentLength();
                        if (responseCode == 200) {
                            dVar.h = 0L;
                            dVar.g = contentLengthLong;
                        }
                        Log.d("download", headerField + contentType);
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            try {
                                bArr = new byte[8192];
                                randomAccessFile = new RandomAccessFile(str, "rw");
                            } catch (IOException e) {
                                e = e;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            randomAccessFile.seek(dVar.h);
                            int i = 0;
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                if (i2 != -1) {
                                    i++;
                                    randomAccessFile.write(bArr, 0, i2);
                                    dVar.h += (long) i2;
                                    if (i % 64 == 0) {
                                        if (dVar.f6590b) {
                                            dVar.f6589a = false;
                                            a(1);
                                            try {
                                                randomAccessFile.getFD().sync();
                                            } catch (IOException unused) {
                                            }
                                            try {
                                                randomAccessFile.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                inputStream.close();
                                            } catch (IOException unused3) {
                                            }
                                            httpURLConnection.disconnect();
                                            return;
                                        }
                                        if (dVar.f6591c) {
                                            dVar.f6589a = false;
                                            a(6);
                                            try {
                                                randomAccessFile.getFD().sync();
                                            } catch (IOException unused4) {
                                            }
                                            try {
                                                randomAccessFile.close();
                                            } catch (IOException unused5) {
                                            }
                                            try {
                                                inputStream.close();
                                            } catch (IOException unused6) {
                                            }
                                            httpURLConnection.disconnect();
                                            return;
                                        }
                                        if (i % 16 == 0) {
                                            a(dVar.h, dVar.g);
                                        }
                                    }
                                } else {
                                    randomAccessFile.getFD().sync();
                                    if (a(file2)) {
                                        dVar.f6589a = false;
                                        b(file2);
                                    } else {
                                        dVar.f6589a = false;
                                        a(4);
                                    }
                                    randomAccessFile2 = randomAccessFile;
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                            randomAccessFile2 = randomAccessFile;
                            e.printStackTrace();
                            dVar.f6589a = false;
                            a(5);
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.getFD().sync();
                                } catch (IOException unused7) {
                                }
                            }
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (IOException unused8) {
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused9) {
                                }
                            }
                            if (httpURLConnection == null) {
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile2 = randomAccessFile;
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.getFD().sync();
                                } catch (IOException unused10) {
                                }
                            }
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (IOException unused11) {
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused12) {
                                }
                            }
                            if (httpURLConnection == null) {
                                throw th;
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    } else {
                        dVar.f6589a = false;
                        a(2);
                        inputStream = null;
                    }
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.getFD().sync();
                        } catch (IOException unused13) {
                        }
                    }
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException unused14) {
                        }
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused15) {
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                }
            } catch (IOException e4) {
                e = e4;
                httpURLConnection = null;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                inputStream = null;
            }
            httpURLConnection.disconnect();
        }

        @Override // com.beizi.ad.internal.h.b.a
        public void a(InterfaceC0134b interfaceC0134b) {
            this.f6580b = interfaceC0134b;
        }

        @Override // com.beizi.ad.internal.h.b.a
        public void a(d dVar) {
            if (!dVar.f6589a) {
                d dVar2 = this.e;
                if (dVar2 != null && !dVar.equals(dVar2)) {
                    this.e.f6590b = true;
                }
                this.e = dVar;
                dVar.a();
                Handler handler = this.f6581c;
                if (handler != null) {
                    handler.post(this);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Invalid request,it's downloading");
        }

        @Override // com.beizi.ad.internal.h.b.a
        public void a() {
            HandlerThread handlerThread = this.f6579a;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            this.f6581c = null;
            this.f6579a = null;
        }

        private void a(final long j, final long j2) {
            this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.b.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f6580b != null) {
                        c.this.f6580b.a(j, j2);
                    }
                }
            });
        }

        private boolean a(File file) {
            InterfaceC0134b interfaceC0134b = this.f6580b;
            return interfaceC0134b != null && interfaceC0134b.a(file);
        }

        private void a(final int i) {
            this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.b.c.3
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f6580b != null) {
                        c.this.f6580b.a(i);
                    }
                }
            });
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f6589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f6590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f6591c;
        private String d;
        private String e;
        private String f;
        private volatile long g;
        private volatile long h;

        public d(String str, String str2, String str3) {
            this.d = str;
            this.e = str2;
            this.f = str3;
            a();
        }

        public void a() {
            this.g = 0L;
            this.h = 0L;
            this.f6590b = false;
            this.f6591c = false;
            this.f6589a = false;
        }
    }

    public static a a() {
        return new c();
    }
}
