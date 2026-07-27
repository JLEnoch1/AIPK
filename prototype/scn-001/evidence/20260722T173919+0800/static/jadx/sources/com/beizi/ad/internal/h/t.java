package com.beizi.ad.internal.h;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.collection.LruCache;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class t {
    private static t d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f6643a = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LruCache<String, String> f6644b = new LruCache<>(1048576);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f6645c = new Handler();

    public interface a {
        void a();

        void a(String str);
    }

    private boolean c() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static t a() {
        return b();
    }

    private static t b() {
        if (d == null) {
            synchronized (t.class) {
                if (d == null) {
                    d = new t();
                }
            }
        }
        return d;
    }

    public void a(final Context context, final String str, final a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = this.f6644b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            aVar.a(str2);
            return;
        }
        File file = new File(com.beizi.ad.lance.a.h.d(context), f.a(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
        String absolutePath = (!file.exists() || file.length() <= 0) ? null : file.getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            this.f6644b.put(str, absolutePath);
            aVar.a(absolutePath);
        } else {
            this.f6643a.submit(new Runnable() { // from class: com.beizi.ad.internal.h.t.1
                @Override // java.lang.Runnable
                public void run() {
                    InputStream inputStream;
                    File file2;
                    FileOutputStream fileOutputStream;
                    BufferedInputStream bufferedInputStream;
                    byte[] bArr;
                    try {
                        inputStream = ((HttpURLConnection) new URL(str).openConnection()).getInputStream();
                        String str3 = str;
                        file2 = new File(com.beizi.ad.lance.a.h.d(context), f.a(str3.substring(str3.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
                        fileOutputStream = new FileOutputStream(file2);
                        bufferedInputStream = new BufferedInputStream(inputStream);
                        bArr = new byte[1024];
                    } catch (Exception unused) {
                        t.this.f6645c.post(new Runnable() { // from class: com.beizi.ad.internal.h.t.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                aVar.a();
                            }
                        });
                    }
                    while (true) {
                        int i = bufferedInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                        com.beizi.ad.lance.a.h.e(context);
                    }
                    final String absolutePath2 = file2.getAbsolutePath();
                    t.this.f6645c.post(new Runnable() { // from class: com.beizi.ad.internal.h.t.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.a(absolutePath2);
                        }
                    });
                    t.this.f6644b.put(str, absolutePath2);
                    fileOutputStream.close();
                    inputStream.close();
                    bufferedInputStream.close();
                    com.beizi.ad.lance.a.h.e(context);
                }
            });
        }
    }

    public void a(final Context context, final String str, final boolean z, final a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final String str2 = this.f6644b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            if (z) {
                if (c()) {
                    aVar.a(str2);
                    return;
                }
                Handler handler = this.f6645c;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.beizi.ad.internal.h.t.2
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.a(str2);
                        }
                    });
                    return;
                }
                return;
            }
            aVar.a(str2);
            return;
        }
        File file = new File(com.beizi.ad.lance.a.h.d(context), f.a(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
        final String absolutePath = (!file.exists() || file.length() <= 0) ? null : file.getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            this.f6644b.put(str, absolutePath);
            if (z) {
                if (c()) {
                    aVar.a(absolutePath);
                    return;
                }
                Handler handler2 = this.f6645c;
                if (handler2 != null) {
                    handler2.post(new Runnable() { // from class: com.beizi.ad.internal.h.t.3
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.a(absolutePath);
                        }
                    });
                    return;
                }
                return;
            }
            aVar.a(absolutePath);
            return;
        }
        this.f6643a.submit(new Runnable() { // from class: com.beizi.ad.internal.h.t.4
            @Override // java.lang.Runnable
            public void run() {
                InputStream inputStream;
                File file2;
                FileOutputStream fileOutputStream;
                BufferedInputStream bufferedInputStream;
                byte[] bArr;
                try {
                    inputStream = ((HttpURLConnection) new URL(str).openConnection()).getInputStream();
                    String str3 = str;
                    file2 = new File(com.beizi.ad.lance.a.h.d(context), f.a(str3.substring(str3.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
                    fileOutputStream = new FileOutputStream(file2);
                    bufferedInputStream = new BufferedInputStream(inputStream);
                    bArr = new byte[1024];
                } catch (Exception unused) {
                    aVar.a();
                }
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                    com.beizi.ad.lance.a.h.e(context);
                }
                final String absolutePath2 = file2.getAbsolutePath();
                if (!z) {
                    aVar.a(absolutePath2);
                } else if (t.this.f6645c != null) {
                    t.this.f6645c.post(new Runnable() { // from class: com.beizi.ad.internal.h.t.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.a(absolutePath2);
                        }
                    });
                }
                t.this.f6644b.put(str, absolutePath2);
                fileOutputStream.close();
                inputStream.close();
                bufferedInputStream.close();
                com.beizi.ad.lance.a.h.e(context);
            }
        });
    }
}
