package xyz.adscope.common.v2.cache;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class VideoLruCache extends IBaseLruCache {
    private static final String VIDEO_PERMANENT_DIR;
    private static final String VIDEO_TEMPORARY_DIR;

    private static class InstanceHolder {
        private static VideoLruCache instance = new VideoLruCache();

        private InstanceHolder() {
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("Video_permanent");
        String str = File.separator;
        sb.append(str);
        VIDEO_PERMANENT_DIR = sb.toString();
        VIDEO_TEMPORARY_DIR = "Video_temporary" + str;
    }

    public static VideoLruCache getInstance() {
        return InstanceHolder.instance;
    }

    @Override // xyz.adscope.common.v2.cache.IBaseLruCache
    protected File getCacheDir(Context context, LruCacheModel lruCacheModel) {
        if (context != null) {
            File file = lruCacheModel == LruCacheModel.PERMANENT ? new File(context.getCacheDir(), VIDEO_PERMANENT_DIR) : null;
            if (lruCacheModel == LruCacheModel.TEMPORARY) {
                file = new File(context.getCacheDir(), VIDEO_TEMPORARY_DIR);
            }
            if (file != null) {
                try {
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    return file;
                } catch (SecurityException unused) {
                }
            }
        }
        return null;
    }

    @Override // xyz.adscope.common.v2.cache.IBaseLruCache
    protected int maxCacheSizeM() {
        return 300;
    }

    private VideoLruCache() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }
}
