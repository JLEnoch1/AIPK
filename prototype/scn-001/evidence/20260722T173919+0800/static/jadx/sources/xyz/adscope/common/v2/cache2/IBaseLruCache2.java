package xyz.adscope.common.v2.cache2;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.v2.cache.LruCacheModel;
import xyz.adscope.common.v2.cache2.IBaseLruCache2;
import xyz.adscope.common.v2.encrypt.impl.MD5Util;
import xyz.adscope.common.v2.persistent.file.FileUtils;
import xyz.adscope.common.v2.thread.pool.ScopeThreadPoolManager;
import xyz.adscope.common.v2.tool.date.DateUtil;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IBaseLruCache2 implements IResourceLruCache2 {
    private final long M2BYTE = 1048576;
    protected final Object lock = new Object();
    private final long mMaxCacheSizeByte = ((long) maxCacheSizeM()) * 1048576;
    private final Map<String, ResourceCacheTask<?>> cacheTaskHolder = new HashMap();
    private final Map<String, List<IResourceCacheCallback>> callbackHolder = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    static class CacheResDelTask implements Runnable {
        private final File mCacheDir;
        private final int mExpireDays;
        private final long mMaxCacheSizeByte;

        private void deleteExpire() {
            File[] fileArrFilterFileByExpire = FileUtils.filterFileByExpire(this.mCacheDir, DateUtil.getTimeMillisBeforeDay(7));
            if (fileArrFilterFileByExpire == null || fileArrFilterFileByExpire.length <= 0) {
                return;
            }
            deleteFiles(fileArrFilterFileByExpire);
        }

        private void deleteFiles(File[] fileArr) {
            if (fileArr != null) {
                for (File file : fileArr) {
                    file.delete();
                }
            }
        }

        private void deleteOverMemory() {
            if (FileUtils.getFolderSizeByte(this.mCacheDir) > this.mMaxCacheSizeByte) {
                ArrayList arrayList = new ArrayList();
                File[] fileArrListFiles = this.mCacheDir.listFiles();
                if (fileArrListFiles != null) {
                    Collections.addAll(arrayList, fileArrListFiles);
                    Collections.sort(arrayList, new Comparator() { // from class: xyz.adscope.common.v2.cache2.a
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return IBaseLruCache2.CacheResDelTask.lambda$deleteOverMemory$0((File) obj, (File) obj2);
                        }
                    });
                    int size = arrayList.size() / 2;
                    if (size > 0) {
                        File[] fileArr = new File[size];
                        for (int i = 0; i < size; i++) {
                            fileArr[i] = (File) arrayList.get(i);
                        }
                        deleteFiles(fileArr);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$deleteOverMemory$0(File file, File file2) {
            return file.lastModified() < file2.lastModified() ? 1 : -1;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = this.mCacheDir;
            if (file != null && file.exists() && this.mCacheDir.isDirectory()) {
                deleteExpire();
                deleteOverMemory();
            }
        }

        private CacheResDelTask(File file, long j) {
            this.mExpireDays = 7;
            this.mCacheDir = file;
            this.mMaxCacheSizeByte = j;
        }
    }

    protected interface LruCacheHttpRespCallback<T> {
        void onCacheException(String str);

        void onCacheReady(String str, T t);
    }

    protected static abstract class ResourceCacheTask<T> implements Runnable {
        protected final File mCacheFile;
        protected LruCacheHttpRespCallback<T> mHttpRespCallback;
        protected final String mTaskKey;
        protected final String mURL;

        protected ResourceCacheTask(String str, File file, String str2) {
            this.mURL = str;
            this.mCacheFile = file;
            this.mTaskKey = str2;
        }

        protected void setHttpResponseCallback(LruCacheHttpRespCallback<T> lruCacheHttpRespCallback) {
            this.mHttpRespCallback = lruCacheHttpRespCallback;
        }
    }

    IBaseLruCache2() {
    }

    private void clearResource(Context context, File file) {
        ScopeThreadPoolManager.getInstance().getOrCreateImplement(context.getApplicationContext()).executeResourceCacheTask(new CacheResDelTask(file, this.mMaxCacheSizeByte));
    }

    private boolean hasCache(Context context, String str, LruCacheModel lruCacheModel) {
        File cacheDir = getCacheDir(context, lruCacheModel);
        if (cacheDir == null || !cacheDir.exists()) {
            return false;
        }
        return FileUtils.hasFile(cacheDir, getCacheFileName(str));
    }

    private boolean isCaching(String str) {
        boolean zContainsKey;
        synchronized (this.cacheTaskHolder) {
            zContainsKey = this.cacheTaskHolder.containsKey(getCacheTaskKey(str));
        }
        return zContainsKey;
    }

    private void putCacheTask(String str, ResourceCacheTask<?> resourceCacheTask) {
        synchronized (this.cacheTaskHolder) {
            this.cacheTaskHolder.put(str, resourceCacheTask);
        }
    }

    private void saveResCallback(String str, IResourceCacheCallback iResourceCacheCallback) {
        synchronized (this.callbackHolder) {
            List<IResourceCacheCallback> arrayList = this.callbackHolder.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(iResourceCacheCallback);
            this.callbackHolder.put(str, arrayList);
        }
    }

    @Override // xyz.adscope.common.v2.cache2.IResourceLruCache2
    public void cacheResource(Context context, String str, LruCacheModel lruCacheModel) {
        if (TextUtils.isEmpty(str) || hasCache(context, str, lruCacheModel) || isCaching(str)) {
            return;
        }
        String cacheFileName = getCacheFileName(str);
        File cacheDir = getCacheDir(context, lruCacheModel);
        if (cacheDir != null) {
            String cacheTaskKey = getCacheTaskKey(str);
            ResourceCacheTask<?> resourceCacheTask = getResourceCacheTask(str, new File(cacheDir, cacheFileName), cacheTaskKey);
            putCacheTask(cacheTaskKey, resourceCacheTask);
            ScopeThreadPoolManager.getInstance().getOrCreateImplement(context.getApplicationContext()).executeResourceCacheTask(resourceCacheTask);
        }
    }

    protected void callbackResource(String str, File file) {
        ArrayList<IResourceCacheCallback> arrayList;
        synchronized (this.callbackHolder) {
            List<IResourceCacheCallback> list = this.callbackHolder.get(str);
            if (list != null) {
                arrayList = new ArrayList(list);
                list.clear();
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            for (IResourceCacheCallback iResourceCacheCallback : arrayList) {
                if (iResourceCacheCallback != null) {
                    if (file == null || !file.exists()) {
                        iResourceCacheCallback.onCacheException(str);
                    } else {
                        iResourceCacheCallback.onCacheFile(str, file);
                    }
                }
            }
        }
    }

    protected void callbackResourceInputStream(String str, InputStream inputStream, File file) {
        ArrayList<IResourceCacheCallback> arrayList;
        synchronized (this.callbackHolder) {
            List<IResourceCacheCallback> list = this.callbackHolder.get(str);
            if (list != null) {
                arrayList = new ArrayList(list);
                list.clear();
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            for (IResourceCacheCallback iResourceCacheCallback : arrayList) {
                if (iResourceCacheCallback != null) {
                    if (inputStream != null) {
                        iResourceCacheCallback.onCacheInputStream(str, inputStream, file);
                    } else {
                        iResourceCacheCallback.onCacheException(str);
                    }
                }
            }
        }
    }

    protected abstract File getCacheDir(Context context, LruCacheModel lruCacheModel);

    protected String getCacheFileName(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String fileSuffixFromURL = StringUtil.getFileSuffixFromURL(str);
        if (TextUtils.isEmpty(fileSuffixFromURL)) {
            return "";
        }
        return MD5Util.md5(str) + "." + fileSuffixFromURL;
    }

    @Override // xyz.adscope.common.v2.cache2.IResourceLruCache2
    public void getCacheResource(Context context, String str, LruCacheModel lruCacheModel, IResourceCacheCallback iResourceCacheCallback) {
        String cacheTaskKey = getCacheTaskKey(str);
        synchronized (this.lock) {
            if (isCaching(str)) {
                saveResCallback(cacheTaskKey, iResourceCacheCallback);
            } else {
                File cacheDir = getCacheDir(context, lruCacheModel);
                if (cacheDir != null) {
                    File file = new File(cacheDir, getCacheFileName(str));
                    if (!file.exists()) {
                        saveResCallback(cacheTaskKey, iResourceCacheCallback);
                        cacheResource(context, str, lruCacheModel);
                    } else if (iResourceCacheCallback != null) {
                        iResourceCacheCallback.onCacheFile(cacheTaskKey, file);
                    }
                }
            }
        }
    }

    protected String getCacheTaskKey(String str) {
        return MD5Util.md5(str);
    }

    protected abstract ResourceCacheTask<?> getResourceCacheTask(String str, File file, String str2);

    protected abstract int maxCacheSizeM();

    @Override // xyz.adscope.common.v2.cache2.IResourceLruCache2
    public void releaseCacheDirMemory(Context context) {
        File cacheDir = getCacheDir(context, LruCacheModel.TEMPORARY);
        if (cacheDir != null) {
            clearResource(context, cacheDir);
        }
    }

    protected void removeCacheTask(String str) {
        synchronized (this.cacheTaskHolder) {
            this.cacheTaskHolder.remove(str);
        }
    }
}
