package xyz.adscope.common.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.ImageView;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.litepal_n.crud.LitePalSupport;
import com.umeng.analytics.pro.ei;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import xyz.adscope.common.cache.CacheManager;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.imageloader.inter.IImageLoaderCallback;
import xyz.adscope.common.network.ssl.TLSSocketFactory;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class ImageUtils {
    private static ImageUtils d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f27980a = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LruCache<String, Bitmap> f27981b = new LruCache<>(4194304);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f27982c = new Handler();

    public interface BitmapLoadedListener {
        void onBitmapLoadFailed();

        void onBitmapLoaded(Bitmap bitmap);
    }

    public static ImageUtils with() {
        return a();
    }

    public void getBitmap(Context context, String str, BitmapLoadedListener bitmapLoadedListener) {
        getBitmap(context, str, true, bitmapLoadedListener);
    }

    public void getCacheBitmap(final Context context, final String str, final boolean z, BitmapLoadedListener bitmapLoadedListener) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = this.f27981b.get(str);
        if (bitmap != null) {
            bitmapLoadedListener.onBitmapLoaded(bitmap);
            return;
        }
        Bitmap bitmapByFileName = CacheManager.getInstance(context).getBitmapByFileName(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1), z);
        if (bitmapByFileName == null) {
            this.f27980a.submit(new Runnable() { // from class: xyz.adscope.common.imageloader.ImageUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        HttpURLConnection httpURLConnectionC = ImageUtils.this.c(str);
                        if (httpURLConnectionC.getResponseCode() == 200) {
                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnectionC.getInputStream());
                            httpURLConnectionC.disconnect();
                            ImageUtils.this.f27981b.put(str, bitmapDecodeStream);
                            String str2 = str;
                            CacheManager.getInstance(context).saveImage(str2.substring(str2.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1), bitmapDecodeStream, z);
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        } else {
            this.f27981b.put(str, bitmapByFileName);
            bitmapLoadedListener.onBitmapLoaded(bitmapByFileName);
        }
    }

    public RequestCreatorRunnble load(String str) {
        return new RequestCreatorRunnble(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            messageDigest.update(str.getBytes());
            return a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HttpURLConnection c(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            if (str.startsWith(CommonConstants.HTTPS_PREFIX)) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(new TLSSocketFactory());
            }
            return httpURLConnection;
        } catch (Exception e) {
            LogUtil.e("BeiZiImageUtils", "Exception e : " + e);
            return null;
        }
    }

    public void getBitmap(final Context context, final String str, final boolean z, final BitmapLoadedListener bitmapLoadedListener) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = this.f27981b.get(str);
        if (bitmap != null) {
            bitmapLoadedListener.onBitmapLoaded(bitmap);
            return;
        }
        Bitmap bitmapByFileName = CacheManager.getInstance(context).getBitmapByFileName(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1), z);
        if (bitmapByFileName == null) {
            this.f27980a.submit(new Runnable() { // from class: xyz.adscope.common.imageloader.ImageUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        HttpURLConnection httpURLConnectionC = ImageUtils.this.c(str);
                        if (httpURLConnectionC.getResponseCode() == 200) {
                            final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnectionC.getInputStream());
                            httpURLConnectionC.disconnect();
                            ImageUtils.this.f27982c.post(new Runnable() { // from class: xyz.adscope.common.imageloader.ImageUtils.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    bitmapLoadedListener.onBitmapLoaded(bitmapDecodeStream);
                                }
                            });
                            ImageUtils.this.f27981b.put(str, bitmapDecodeStream);
                            String str2 = str;
                            CacheManager.getInstance(context).saveImage(str2.substring(str2.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1), bitmapDecodeStream, z);
                        }
                    } catch (Exception unused) {
                        ImageUtils.this.f27982c.post(new Runnable() { // from class: xyz.adscope.common.imageloader.ImageUtils.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                bitmapLoadedListener.onBitmapLoadFailed();
                            }
                        });
                    }
                }
            });
        } else {
            this.f27981b.put(str, bitmapByFileName);
            bitmapLoadedListener.onBitmapLoaded(bitmapByFileName);
        }
    }

    private static ImageUtils a() {
        if (d == null) {
            synchronized (ImageUtils.class) {
                if (d == null) {
                    d = new ImageUtils();
                }
            }
        }
        return d;
    }

    public class RequestCreatorRunnble implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f27992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f27994c;
        ImageView d;
        IImageLoaderCallback e;

        public RequestCreatorRunnble(String str) {
            this.f27992a = str;
        }

        private Bitmap a(Context context) {
            String str = this.f27992a;
            File file = new File(StorageUtils.getCacheDirectory(context), ImageUtils.b(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
            LogUtil.d("BeiZiImageUtils", "BeiZiImageUtils getBitmapFile file == " + file);
            if (!file.exists() || file.length() <= 0) {
                return null;
            }
            return BitmapFactory.decodeFile(file.getAbsolutePath());
        }

        public RequestCreatorRunnble callback(IImageLoaderCallback iImageLoaderCallback) {
            this.e = iImageLoaderCallback;
            return this;
        }

        public RequestCreatorRunnble error(int i) {
            this.f27994c = i;
            return this;
        }

        public void into(ImageView imageView) {
            this.d = imageView;
            if (TextUtils.isEmpty(this.f27992a)) {
                return;
            }
            Bitmap bitmap = (Bitmap) ImageUtils.this.f27981b.get(this.f27992a);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                IImageLoaderCallback iImageLoaderCallback = this.e;
                if (iImageLoaderCallback != null) {
                    iImageLoaderCallback.successCallback(bitmap);
                    return;
                }
                return;
            }
            Bitmap bitmapA = a(imageView.getContext());
            if (bitmapA == null) {
                ImageUtils.this.f27980a.submit(this);
                return;
            }
            imageView.setImageBitmap(bitmapA);
            ImageUtils.this.f27981b.put(this.f27992a, bitmapA);
            IImageLoaderCallback iImageLoaderCallback2 = this.e;
            if (iImageLoaderCallback2 != null) {
                iImageLoaderCallback2.successCallback(bitmapA);
            }
        }

        public RequestCreatorRunnble placeholder(int i) {
            this.f27993b = i;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnectionC = ImageUtils.this.c(this.f27992a);
                if (httpURLConnectionC.getResponseCode() == 200) {
                    final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnectionC.getInputStream());
                    ImageUtils.this.f27982c.post(new Runnable() { // from class: xyz.adscope.common.imageloader.ImageUtils.RequestCreatorRunnble.1
                        @Override // java.lang.Runnable
                        public void run() {
                            RequestCreatorRunnble.this.d.setImageBitmap(bitmapDecodeStream);
                        }
                    });
                    ImageUtils.this.f27981b.put(this.f27992a, bitmapDecodeStream);
                    String str = this.f27992a;
                    File file = new File(StorageUtils.getCacheDirectory(this.d.getContext()), ImageUtils.b(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
                    LogUtil.d("BeiZiImageUtils", "BeiZiImageUtils run file == " + file);
                    bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(file));
                    IImageLoaderCallback iImageLoaderCallback = this.e;
                    if (iImageLoaderCallback != null) {
                        iImageLoaderCallback.successCallback(bitmapDecodeStream);
                    }
                } else {
                    a();
                    IImageLoaderCallback iImageLoaderCallback2 = this.e;
                    if (iImageLoaderCallback2 != null) {
                        iImageLoaderCallback2.failCallback("net error");
                    }
                }
            } catch (FileNotFoundException e) {
                IImageLoaderCallback iImageLoaderCallback3 = this.e;
                if (iImageLoaderCallback3 != null) {
                    iImageLoaderCallback3.failCallback("fileNotFound " + e.toString());
                }
            } catch (Exception e2) {
                LogUtil.e("BeiZiImageUtils", "e : " + e2);
                a();
                IImageLoaderCallback iImageLoaderCallback4 = this.e;
                if (iImageLoaderCallback4 != null) {
                    iImageLoaderCallback4.failCallback("exception " + e2.toString());
                }
            }
        }

        private void a() {
            ImageUtils.this.f27982c.post(new Runnable() { // from class: xyz.adscope.common.imageloader.ImageUtils.RequestCreatorRunnble.2
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            int i = (b2 >>> 4) & 15;
            int i2 = 0;
            while (true) {
                sb.append((char) ((i < 0 || i > 9) ? (i - 10) + 97 : i + 48));
                i = b2 & ei.m;
                int i3 = i2 + 1;
                if (i2 >= 1) {
                    break;
                }
                i2 = i3;
            }
        }
        return sb.toString();
    }
}
