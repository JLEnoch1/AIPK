package xyz.adscope.common.v2.cache;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public interface IResourceLruCache {

    public interface IResourceCacheCallback {
        void onCacheDone(File file);

        void onCacheException();
    }

    void cacheResource(Context context, String str, LruCacheModel lruCacheModel);

    void getCacheResource(Context context, String str, LruCacheModel lruCacheModel, IResourceCacheCallback iResourceCacheCallback);

    void releaseCacheDirMemory(Context context);
}
