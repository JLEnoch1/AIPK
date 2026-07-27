package xyz.adscope.common.network.download;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.Kalle;
import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.Url;
import xyz.adscope.common.network.download.Download;
import xyz.adscope.common.network.exception.DownloadError;
import xyz.adscope.common.network.util.IOUtils;
import xyz.adscope.common.network.util.UrlUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BasicWorker<T extends Download> implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f28130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28132c;
    private Download.ProgressBar d;
    private Download.Policy e;

    private static class AsyncProgressBar implements Download.ProgressBar {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Download.ProgressBar f28133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f28134b = Kalle.getConfig().getMainExecutor();

        AsyncProgressBar(Download.ProgressBar progressBar) {
            this.f28133a = progressBar;
        }

        @Override // xyz.adscope.common.network.download.Download.ProgressBar
        public void onProgress(final int i, final long j, final long j2) {
            this.f28134b.execute(new Runnable() { // from class: xyz.adscope.common.network.download.BasicWorker.AsyncProgressBar.1
                @Override // java.lang.Runnable
                public void run() {
                    AsyncProgressBar.this.f28133a.onProgress(i, j, j2);
                }
            });
        }
    }

    BasicWorker(T t) {
        this.f28130a = t;
        this.f28131b = t.directory();
        this.f28132c = t.fileName();
        this.d = new AsyncProgressBar(t.progressBar());
        this.e = t.policy();
    }

    private String a(Headers headers) {
        String contentDisposition = headers.getContentDisposition();
        String subValue = null;
        if (!TextUtils.isEmpty(contentDisposition)) {
            subValue = Headers.parseSubValue(contentDisposition, "filename", null);
            if (!TextUtils.isEmpty(subValue)) {
                subValue = UrlUtils.urlDecode(subValue, "utf-8");
                if (subValue.startsWith("\"") && subValue.endsWith("\"")) {
                    subValue = subValue.substring(1, subValue.length() - 1);
                }
            }
        }
        if (!TextUtils.isEmpty(subValue)) {
            return subValue;
        }
        Url url = this.f28130a.url();
        String path = url.getPath();
        if (TextUtils.isEmpty(path)) {
            return Integer.toString(url.toString().hashCode());
        }
        String[] strArrSplit = path.split(HXBridgeUtil.SPLIT_MARK);
        return strArrSplit[strArrSplit.length - 1];
    }

    protected abstract Response a(T t);

    public abstract void cancel();

    @Override // java.util.concurrent.Callable
    public String call() throws IOException {
        File file;
        Response responseA;
        int iCode;
        Headers headers;
        long contentLength;
        long j;
        int i;
        if (TextUtils.isEmpty(this.f28131b)) {
            throw new IOException("Please specify the directory.");
        }
        IOUtils.createFolder(new File(this.f28131b));
        try {
            if (TextUtils.isEmpty(this.f28132c)) {
                responseA = a(this.f28130a);
                iCode = responseA.code();
                headers = responseA.headers();
                this.f28132c = a(headers);
                file = new File(this.f28131b, this.f28132c + ".kalle");
            } else {
                file = new File(this.f28131b, this.f28132c + ".kalle");
                if (this.e.isRange() && file.exists()) {
                    this.f28130a.headers().set(Headers.KEY_RANGE, "bytes=" + file.length() + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    responseA = a(this.f28130a);
                    iCode = responseA.code();
                    headers = responseA.headers();
                } else {
                    responseA = a(this.f28130a);
                    iCode = responseA.code();
                    headers = responseA.headers();
                    IOUtils.delFileOrFolder(file);
                }
            }
            if (!this.e.allowDownload(iCode, headers)) {
                throw new DownloadError(iCode, headers, "The download policy prohibits the program from continuing to download.");
            }
            File file2 = new File(this.f28131b, this.f28132c);
            if (file2.exists()) {
                String absolutePath = file2.getAbsolutePath();
                if (this.e.oldAvailable(absolutePath, iCode, headers)) {
                    this.d.onProgress(100, file2.length(), 0L);
                    IOUtils.closeQuietly(responseA);
                    return absolutePath;
                }
                IOUtils.delFileOrFolder(file2);
            }
            if (iCode == 206) {
                String contentRange = headers.getContentRange();
                contentLength = Long.parseLong(contentRange.substring(contentRange.indexOf(47) + 1));
            } else {
                IOUtils.createNewFile(file);
                contentLength = headers.getContentLength();
            }
            long length = file.length();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rws");
            randomAccessFile.seek(length);
            byte[] bArr = new byte[8096];
            long jCurrentTimeMillis = System.currentTimeMillis();
            InputStream inputStreamStream = responseA.body().stream();
            int i2 = 0;
            long j2 = length;
            long j3 = 0;
            long j4 = 0;
            int i3 = 0;
            while (true) {
                int i4 = inputStreamStream.read(bArr);
                if (i4 == -1) {
                    this.d.onProgress(100, j2, j3);
                    file.renameTo(file2);
                    String absolutePath2 = file2.getAbsolutePath();
                    IOUtils.closeQuietly(responseA);
                    return absolutePath2;
                }
                randomAccessFile.write(bArr, i2, i4);
                long j5 = i4;
                j2 += j5;
                j4 += j5;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 < 400) {
                    i = i3;
                } else {
                    long j6 = (1000 * j4) / jCurrentTimeMillis2;
                    if (contentLength != 0) {
                        j = j6;
                        int i5 = (int) ((100 * j2) / contentLength);
                        i = i3;
                        if (i5 != i || j != j3) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            this.d.onProgress(i5, j2, j);
                            jCurrentTimeMillis = jCurrentTimeMillis3;
                            i3 = i5;
                            j4 = 0;
                            j3 = j;
                        }
                    } else {
                        j = j6;
                        i = i3;
                        if (j3 != j) {
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            this.d.onProgress(0, j2, j);
                            jCurrentTimeMillis = jCurrentTimeMillis4;
                            i3 = i;
                            j4 = 0;
                            j3 = j;
                        } else {
                            this.d.onProgress(0, j2, j3);
                        }
                    }
                    i2 = 0;
                }
                i3 = i;
                i2 = 0;
            }
        } catch (Throwable th) {
            IOUtils.closeQuietly(null);
            throw th;
        }
    }
}
