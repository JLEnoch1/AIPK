package xyz.adscope.common.v2.image.loader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import xyz.adscope.common.v2.cache.LruCacheModel;
import xyz.adscope.common.v2.cache2.IResourceCacheCallback;
import xyz.adscope.common.v2.cache2.ImageLruCache2;
import xyz.adscope.common.v2.encrypt.impl.MD5Util;

/* JADX INFO: loaded from: classes6.dex */
public class BitmapHolder {
    private final LimitedLinkedHashMap<String, Bitmap> mLruBitmapCache;

    private static class BitmapHandler extends Handler {
        private static final int LOADED_DONE = 1;
        private static final int LOADED_FAILED = 99;
        private final IBitmapResult mCallback;

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            if (message.what == 1) {
                Object obj = message.obj;
                if (obj instanceof Bitmap) {
                    this.mCallback.onImageLoaded((Bitmap) obj);
                } else {
                    this.mCallback.onImageLoadFailed();
                }
            }
            if (message.what == 99) {
                this.mCallback.onImageLoadFailed();
            }
        }

        private BitmapHandler(IBitmapResult iBitmapResult) {
            super(Looper.getMainLooper());
            this.mCallback = iBitmapResult;
        }
    }

    private static class InstanceHolder {
        private static BitmapHolder instance = new BitmapHolder();

        private InstanceHolder() {
        }
    }

    private static class LimitedLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
        private final int maxCapacity;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
            return size() > this.maxCapacity;
        }

        private LimitedLinkedHashMap(int i) {
            super(i, 0.75f, true);
            this.maxCapacity = i;
        }
    }

    private class ResourceCacheCallback2 extends IResourceCacheCallback {
        private final Handler mHandler;

        @Override // xyz.adscope.common.v2.cache2.IResourceCacheCallback
        public void onCacheException(String str) {
            this.mHandler.sendEmptyMessage(99);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:10:0x0031
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        @Override // xyz.adscope.common.v2.cache2.IResourceCacheCallback
        public void onCacheFile(java.lang.String r5, java.io.File r6) {
            /*
                r4 = this;
                boolean r0 = r6.exists()
                r1 = 99
                if (r0 == 0) goto L37
                long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lf
                r6.setLastModified(r2)     // Catch: java.lang.Throwable -> Lf
            Lf:
                android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Exception -> L31
                r0.<init>()     // Catch: java.lang.Exception -> L31
                java.lang.String r6 = r6.getAbsolutePath()     // Catch: java.lang.Exception -> L31
                android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeFile(r6, r0)     // Catch: java.lang.Exception -> L31
                if (r6 == 0) goto L2b
                xyz.adscope.common.v2.image.loader.BitmapHolder r0 = xyz.adscope.common.v2.image.loader.BitmapHolder.this     // Catch: java.lang.Exception -> L31
                xyz.adscope.common.v2.image.loader.BitmapHolder.access$500(r0, r5, r6)     // Catch: java.lang.Exception -> L31
                xyz.adscope.common.v2.image.loader.BitmapHolder r5 = xyz.adscope.common.v2.image.loader.BitmapHolder.this     // Catch: java.lang.Exception -> L31
                android.os.Handler r0 = r4.mHandler     // Catch: java.lang.Exception -> L31
                xyz.adscope.common.v2.image.loader.BitmapHolder.access$600(r5, r0, r6)     // Catch: java.lang.Exception -> L31
                goto L3c
            L2b:
                android.os.Handler r5 = r4.mHandler     // Catch: java.lang.Exception -> L31
                r5.sendEmptyMessage(r1)     // Catch: java.lang.Exception -> L31
                goto L3c
            L31:
                android.os.Handler r5 = r4.mHandler
                r5.sendEmptyMessage(r1)
                goto L3c
            L37:
                android.os.Handler r5 = r4.mHandler
                r5.sendEmptyMessage(r1)
            L3c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: xyz.adscope.common.v2.image.loader.BitmapHolder.ResourceCacheCallback2.onCacheFile(java.lang.String, java.io.File):void");
        }

        @Override // xyz.adscope.common.v2.cache2.IResourceCacheCallback
        public void onCacheInputStream(String str, InputStream inputStream, File file) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferQualityOverSpeed = false;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            if (bitmapDecodeStream == null) {
                this.mHandler.sendEmptyMessage(99);
                return;
            }
            BitmapHolder.this.cacheBitmapLru(str, bitmapDecodeStream);
            BitmapHolder.this.sendSuccessMessage(this.mHandler, bitmapDecodeStream);
            try {
                bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(file));
            } catch (FileNotFoundException unused) {
            }
        }

        private ResourceCacheCallback2(Handler handler) {
            this.mHandler = handler;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cacheBitmapLru(String str, Bitmap bitmap) {
        synchronized (this.mLruBitmapCache) {
            this.mLruBitmapCache.put(str, bitmap);
        }
    }

    private Bitmap getCacheBitmapLru(String str) {
        Bitmap bitmap;
        synchronized (this.mLruBitmapCache) {
            bitmap = this.mLruBitmapCache.get(str);
        }
        return bitmap;
    }

    private String getCacheTaskKey(String str) {
        return MD5Util.md5(str);
    }

    public static BitmapHolder getInstance() {
        return InstanceHolder.instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSuccessMessage(Handler handler, Bitmap bitmap) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = bitmap;
        handler.sendMessage(messageObtain);
    }

    public void loadImage(Context context, String str, boolean z, IBitmapResult iBitmapResult) {
        Bitmap cacheBitmapLru = getCacheBitmapLru(getCacheTaskKey(str));
        BitmapHandler bitmapHandler = new BitmapHandler(iBitmapResult);
        if (cacheBitmapLru != null) {
            sendSuccessMessage(bitmapHandler, cacheBitmapLru);
        } else {
            ImageLruCache2.getInstance().getCacheResource(context, str, z ? LruCacheModel.TEMPORARY : LruCacheModel.PERMANENT, new ResourceCacheCallback2(bitmapHandler));
        }
    }

    private BitmapHolder() {
        this.mLruBitmapCache = new LimitedLinkedHashMap<>(20);
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }
}
