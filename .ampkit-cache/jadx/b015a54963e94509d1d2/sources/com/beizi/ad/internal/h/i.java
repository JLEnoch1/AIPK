package com.beizi.ad.internal.h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.collection.LruCache;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f6601a;
    private static i e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f6602b = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LruCache<String, Bitmap> f6603c = new LruCache<>(4194304);
    private Handler d = new Handler(Looper.getMainLooper());

    public interface a {
        void a();

        void a(Bitmap bitmap);
    }

    private static i b() {
        if (e == null) {
            synchronized (i.class) {
                if (e == null) {
                    e = new i();
                }
            }
        }
        return e;
    }

    private boolean c() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static i a(Context context) {
        if (com.beizi.ad.internal.h.a().j != null) {
            f6601a = com.beizi.ad.internal.h.a().j;
        } else {
            f6601a = context;
        }
        return b();
    }

    public b a(String str) {
        return new b(str);
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f6625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f6626b;

        public b(String str) {
            this.f6625a = str;
        }

        private void b() {
            i.this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.i.b.2
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }

        public void a(ImageView imageView) {
            this.f6626b = imageView;
            if (TextUtils.isEmpty(this.f6625a)) {
                return;
            }
            Bitmap bitmap = (Bitmap) i.this.f6603c.get(this.f6625a);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                return;
            }
            Bitmap bitmapA = a();
            if (bitmapA == null) {
                i.this.f6602b.submit(this);
            } else {
                imageView.setImageBitmap(bitmapA);
                i.this.f6603c.put(this.f6625a, bitmapA);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f6625a).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(2000);
                if (httpURLConnection.getResponseCode() == 200) {
                    final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    i.this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.i.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.this.f6626b.setImageBitmap(bitmapDecodeStream);
                        }
                    });
                    i.this.f6603c.put(this.f6625a, bitmapDecodeStream);
                    String str = this.f6625a;
                    bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(com.beizi.ad.lance.a.h.c(i.f6601a), f.a(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)))));
                } else {
                    b();
                }
            } catch (FileNotFoundException unused) {
            } catch (Exception e) {
                e.printStackTrace();
                b();
            }
        }

        private Bitmap a() {
            String str = this.f6625a;
            File file = new File(com.beizi.ad.lance.a.h.c(i.f6601a), f.a(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
            if (!file.exists() || file.length() <= 0) {
                return null;
            }
            return BitmapFactory.decodeFile(file.getAbsolutePath());
        }
    }

    public void a(final String str, final a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = this.f6603c.get(str);
        if (bitmap != null) {
            aVar.a(bitmap);
            return;
        }
        File file = new File(com.beizi.ad.lance.a.h.d(f6601a), f.a(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
        Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f6603c.put(str, bitmapDecodeFile);
            aVar.a(bitmapDecodeFile);
        } else {
            this.f6602b.submit(new Runnable() { // from class: com.beizi.ad.internal.h.i.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setConnectTimeout(2000);
                        if (httpURLConnection.getResponseCode() == 200) {
                            final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                            httpURLConnection.disconnect();
                            i.this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.i.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    aVar.a(bitmapDecodeStream);
                                }
                            });
                            i.this.f6603c.put(str, bitmapDecodeStream);
                            String str2 = str;
                            bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(com.beizi.ad.lance.a.h.d(i.f6601a), f.a(str2.substring(str2.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)))));
                        }
                    } catch (Exception unused) {
                        i.this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.i.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                aVar.a();
                            }
                        });
                    }
                    com.beizi.ad.lance.a.h.e(i.f6601a);
                }
            });
        }
    }

    public void b(final String str, final a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = this.f6603c.get(str);
        if (bitmap != null) {
            aVar.a(bitmap);
            return;
        }
        File file = new File(com.beizi.ad.lance.a.h.c(f6601a), f.a(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
        Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f6603c.put(str, bitmapDecodeFile);
            aVar.a(bitmapDecodeFile);
        } else {
            this.f6602b.submit(new Runnable() { // from class: com.beizi.ad.internal.h.i.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setConnectTimeout(2000);
                        if (httpURLConnection.getResponseCode() == 200) {
                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                            httpURLConnection.disconnect();
                            i.this.f6603c.put(str, bitmapDecodeStream);
                            String str2 = str;
                            bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(com.beizi.ad.lance.a.h.c(i.f6601a), f.a(str2.substring(str2.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)))));
                        }
                    } catch (Exception unused) {
                        i.this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.i.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                aVar.a();
                            }
                        });
                    }
                }
            });
        }
    }

    public void a(final String str, final boolean z, final a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final Bitmap bitmap = this.f6603c.get(str);
        if (bitmap != null) {
            if (z) {
                if (c()) {
                    aVar.a(bitmap);
                    return;
                }
                Handler handler = this.d;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.beizi.ad.internal.h.i.2
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.a(bitmap);
                        }
                    });
                    return;
                }
                return;
            }
            aVar.a(bitmap);
            return;
        }
        File file = new File(com.beizi.ad.lance.a.h.d(f6601a), f.a(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
        final Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f6603c.put(str, bitmapDecodeFile);
            if (z) {
                if (c()) {
                    aVar.a(bitmapDecodeFile);
                    return;
                }
                Handler handler2 = this.d;
                if (handler2 != null) {
                    handler2.post(new Runnable() { // from class: com.beizi.ad.internal.h.i.3
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.a(bitmapDecodeFile);
                        }
                    });
                    return;
                }
                return;
            }
            aVar.a(bitmapDecodeFile);
            return;
        }
        this.f6602b.submit(new Runnable() { // from class: com.beizi.ad.internal.h.i.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(2000);
                    if (httpURLConnection.getResponseCode() == 200) {
                        final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                        httpURLConnection.disconnect();
                        if (!z) {
                            aVar.a(bitmapDecodeStream);
                        } else if (i.this.d != null) {
                            i.this.d.post(new Runnable() { // from class: com.beizi.ad.internal.h.i.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    aVar.a(bitmapDecodeStream);
                                }
                            });
                        }
                        i.this.f6603c.put(str, bitmapDecodeStream);
                        String str2 = str;
                        bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(com.beizi.ad.lance.a.h.d(i.f6601a), f.a(str2.substring(str2.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)))));
                    }
                } catch (Exception unused) {
                    aVar.a();
                }
                com.beizi.ad.lance.a.h.e(i.f6601a);
            }
        });
    }
}
