package xyz.adscope.common.cache.video;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import xyz.adscope.common.tool.security.MD5Util;
import xyz.adscope.common.tool.utils.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public class VideoCacheManager {
    private static VideoCacheManager d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f27943a = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LruCache<String, String> f27944b = new LruCache<>(1048576);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f27945c = new Handler();

    public interface VideoLoadedListener {
        void onVideoLoadFailed();

        void onVideoLoaded(String str);
    }

    public static VideoCacheManager with() {
        return a();
    }

    public void getCacheVideo(final Context context, final String str, final VideoLoadedListener videoLoadedListener) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = this.f27944b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            videoLoadedListener.onVideoLoaded(str2);
            return;
        }
        File file = new File(FileUtils.getResourceCacheDirectory(context), MD5Util.md5(str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
        String absolutePath = (!file.exists() || file.length() <= 0) ? null : file.getAbsolutePath();
        if (TextUtils.isEmpty(absolutePath)) {
            this.f27943a.submit(new Runnable() { // from class: xyz.adscope.common.cache.video.VideoCacheManager.1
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
                        file2 = new File(FileUtils.getResourceCacheDirectory(context), MD5Util.md5(str3.substring(str3.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1)));
                        fileOutputStream = new FileOutputStream(file2);
                        bufferedInputStream = new BufferedInputStream(inputStream);
                        bArr = new byte[1024];
                    } catch (Exception unused) {
                        VideoCacheManager.this.f27945c.post(new Runnable() { // from class: xyz.adscope.common.cache.video.VideoCacheManager.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                videoLoadedListener.onVideoLoadFailed();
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
                        FileUtils.deleteOldFiles(context);
                    }
                    final String absolutePath2 = file2.getAbsolutePath();
                    VideoCacheManager.this.f27945c.post(new Runnable() { // from class: xyz.adscope.common.cache.video.VideoCacheManager.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            videoLoadedListener.onVideoLoaded(absolutePath2);
                        }
                    });
                    VideoCacheManager.this.f27944b.put(str, absolutePath2);
                    fileOutputStream.close();
                    inputStream.close();
                    bufferedInputStream.close();
                    FileUtils.deleteOldFiles(context);
                }
            });
        } else {
            this.f27944b.put(str, absolutePath);
            videoLoadedListener.onVideoLoaded(absolutePath);
        }
    }

    private static VideoCacheManager a() {
        if (d == null) {
            synchronized (VideoCacheManager.class) {
                if (d == null) {
                    d = new VideoCacheManager();
                }
            }
        }
        return d;
    }
}
