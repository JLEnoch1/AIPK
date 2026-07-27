package anetwork.channel.download;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anet.channel.util.StringUtils;
import anetwork.channel.Header;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import anetwork.channel.http.NetworkSdkSetting;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.Channels;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes.dex */
public class DownloadManager {
    public static final int ERROR_DOWNLOAD_CANCELLED = -105;
    public static final int ERROR_EXCEPTION_HAPPEN = -104;
    public static final int ERROR_FILE_FOLDER_INVALID = -101;
    public static final int ERROR_FILE_RENAME_FAILED = -106;
    public static final int ERROR_IO_EXCEPTION = -103;
    public static final int ERROR_REQUEST_FAIL = -102;
    public static final int ERROR_URL_INVALID = -100;
    public static final String TAG = "anet.DownloadManager";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SparseArray<b> f1814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    AtomicInteger f1815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ThreadPoolExecutor f1816c;
    Context d;

    public interface DownloadListener {
        void onFail(int i, int i2, String str);

        void onProgress(int i, long j, long j2);

        void onSuccess(int i, String str);
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static DownloadManager f1817a = new DownloadManager();

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.d.getExternalFilesDir(null));
        sb.append(HXBridgeUtil.SPLIT_MARK);
        sb.append("downloads");
        sb.append(HXBridgeUtil.SPLIT_MARK);
        sb.append(str);
        return sb.toString();
    }

    public static DownloadManager getInstance() {
        return a.f1817a;
    }

    public void cancel(int i) {
        synchronized (this.f1814a) {
            b bVar = this.f1814a.get(i);
            if (bVar != null) {
                if (ALog.isPrintLog(2)) {
                    ALog.i(TAG, "try cancel task" + i + " url=" + bVar.f1819b.toString(), null, new Object[0]);
                }
                this.f1814a.remove(i);
                bVar.a();
            }
        }
    }

    public int enqueue(String str, String str2, DownloadListener downloadListener) {
        return enqueue(str, null, str2, downloadListener);
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f1818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final URL f1819b;
        private final String d;
        private final CopyOnWriteArrayList<DownloadListener> e;
        private final AtomicBoolean f = new AtomicBoolean(false);
        private final AtomicBoolean g = new AtomicBoolean(false);
        private volatile Connection h = null;
        private boolean i;

        b(URL url, String str, String str2, DownloadListener downloadListener) {
            this.i = true;
            this.f1818a = DownloadManager.this.f1815b.getAndIncrement();
            this.f1819b = url;
            str2 = TextUtils.isEmpty(str2) ? a(url) : str2;
            if (TextUtils.isEmpty(str)) {
                this.d = DownloadManager.this.b(str2);
            } else {
                if (str.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                    this.d = str + str2;
                } else {
                    this.d = str + '/' + str2;
                }
                if (str.startsWith("/data/user") || str.startsWith("/data/data")) {
                    this.i = false;
                }
            }
            CopyOnWriteArrayList<DownloadListener> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.e = copyOnWriteArrayList;
            copyOnWriteArrayList.add(downloadListener);
        }

        public boolean a(DownloadListener downloadListener) {
            if (this.g.get()) {
                return false;
            }
            this.e.add(downloadListener);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:197:0x026a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:201:0x0258 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:209:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:215:0x0249 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:225:0x0280 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:227:0x0250 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:237:0x0278 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:245:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            RandomAccessFile randomAccessFile;
            ParcelableInputStream parcelableInputStream;
            BufferedOutputStream bufferedOutputStream;
            ParcelableInputStream inputStream;
            long j;
            if (this.f.get()) {
                return;
            }
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    File fileA = DownloadManager.this.a(this.f1819b.toString(), this.i);
                    boolean zExists = fileA.exists();
                    RequestImpl requestImpl = new RequestImpl(this.f1819b);
                    requestImpl.setRetryTime(0);
                    requestImpl.setFollowRedirects(true);
                    if (zExists) {
                        requestImpl.addHeader(Headers.KEY_RANGE, "bytes=" + fileA.length() + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    }
                    DegradableNetwork degradableNetwork = new DegradableNetwork(DownloadManager.this.d);
                    this.h = degradableNetwork.getConnection(requestImpl, null);
                    int statusCode = this.h.getStatusCode();
                    if (statusCode > 0 && (statusCode == 200 || statusCode == 206 || statusCode == 416)) {
                        if (zExists) {
                            if (statusCode == 416) {
                                a(requestImpl.getHeaders());
                                if (this.f.get()) {
                                    synchronized (DownloadManager.this.f1814a) {
                                        DownloadManager.this.f1814a.remove(this.f1818a);
                                    }
                                    return;
                                }
                                this.h = degradableNetwork.getConnection(requestImpl, null);
                                zExists = false;
                            }
                            if (statusCode == 200) {
                                zExists = false;
                            }
                        }
                        if (this.f.get()) {
                            synchronized (DownloadManager.this.f1814a) {
                                DownloadManager.this.f1814a.remove(this.f1818a);
                            }
                            return;
                        }
                        if (zExists) {
                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(fileA, "rw");
                            try {
                                long length = randomAccessFile2.length();
                                randomAccessFile2.seek(length);
                                randomAccessFile = randomAccessFile2;
                                bufferedOutputStream = new BufferedOutputStream(Channels.newOutputStream(randomAccessFile2.getChannel()));
                                j = length;
                            } catch (Exception e) {
                                e = e;
                                inputStream = null;
                                randomAccessFile = randomAccessFile2;
                                bufferedOutputStream = null;
                                ALog.e(DownloadManager.TAG, "file download failed!", null, e, new Object[0]);
                                a(-104, e.toString());
                                if (bufferedOutputStream != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                                if (inputStream != null) {
                                }
                                synchronized (DownloadManager.this.f1814a) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                parcelableInputStream = null;
                                randomAccessFile = randomAccessFile2;
                                if (bufferedOutputStream2 != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                                if (parcelableInputStream != null) {
                                }
                                synchronized (DownloadManager.this.f1814a) {
                                }
                            }
                        } else {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileA));
                            j = 0;
                            randomAccessFile = null;
                        }
                        try {
                            long jA = a(statusCode, this.h.getConnHeadFields(), j);
                            inputStream = this.h.getInputStream();
                            try {
                                if (inputStream == null) {
                                    a(-103, "input stream is null.");
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                    if (randomAccessFile != null) {
                                        try {
                                            randomAccessFile.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    synchronized (DownloadManager.this.f1814a) {
                                        DownloadManager.this.f1814a.remove(this.f1818a);
                                    }
                                    return;
                                }
                                byte[] bArr = new byte[2048];
                                int i = 0;
                                while (true) {
                                    int i2 = inputStream.read(bArr);
                                    if (i2 == -1) {
                                        bufferedOutputStream.flush();
                                        if (this.f.get()) {
                                            try {
                                                bufferedOutputStream.close();
                                            } catch (Exception unused4) {
                                            }
                                            if (randomAccessFile != null) {
                                                try {
                                                    randomAccessFile.close();
                                                } catch (Exception unused5) {
                                                }
                                            }
                                            try {
                                                inputStream.close();
                                            } catch (Exception unused6) {
                                            }
                                            synchronized (DownloadManager.this.f1814a) {
                                                DownloadManager.this.f1814a.remove(this.f1818a);
                                            }
                                            return;
                                        }
                                        if (fileA.renameTo(new File(this.d))) {
                                            a(this.d);
                                        } else {
                                            a(-106, "file rename to " + this.d + " failed");
                                        }
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (Exception unused7) {
                                        }
                                        if (randomAccessFile != null) {
                                            try {
                                                randomAccessFile.close();
                                            } catch (Exception unused8) {
                                            }
                                        }
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused9) {
                                        }
                                        synchronized (DownloadManager.this.f1814a) {
                                            DownloadManager.this.f1814a.remove(this.f1818a);
                                        }
                                        return;
                                    }
                                    if (this.f.get()) {
                                        this.h.cancel();
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (Exception unused10) {
                                        }
                                        if (randomAccessFile != null) {
                                            try {
                                                randomAccessFile.close();
                                            } catch (Exception unused11) {
                                            }
                                        }
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused12) {
                                        }
                                        synchronized (DownloadManager.this.f1814a) {
                                            DownloadManager.this.f1814a.remove(this.f1818a);
                                        }
                                        return;
                                    }
                                    i += i2;
                                    bufferedOutputStream.write(bArr, 0, i2);
                                    a(((long) i) + j, jA);
                                }
                            } catch (Exception e2) {
                                e = e2;
                                ALog.e(DownloadManager.TAG, "file download failed!", null, e, new Object[0]);
                                a(-104, e.toString());
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (Exception unused13) {
                                    }
                                }
                                if (randomAccessFile != null) {
                                    try {
                                        randomAccessFile.close();
                                    } catch (Exception unused14) {
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused15) {
                                    }
                                }
                                synchronized (DownloadManager.this.f1814a) {
                                    DownloadManager.this.f1814a.remove(this.f1818a);
                                }
                                return;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            inputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            parcelableInputStream = null;
                            bufferedOutputStream2 = bufferedOutputStream;
                            if (bufferedOutputStream2 != null) {
                                try {
                                    bufferedOutputStream2.close();
                                } catch (Exception unused16) {
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (Exception unused17) {
                                }
                            }
                            if (parcelableInputStream != null) {
                                try {
                                    parcelableInputStream.close();
                                } catch (Exception unused18) {
                                }
                            }
                            synchronized (DownloadManager.this.f1814a) {
                                DownloadManager.this.f1814a.remove(this.f1818a);
                            }
                            throw th;
                        }
                    }
                    a(-102, "ResponseCode:" + statusCode);
                    synchronized (DownloadManager.this.f1814a) {
                        DownloadManager.this.f1814a.remove(this.f1818a);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e4) {
                e = e4;
                bufferedOutputStream = null;
                randomAccessFile = null;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
                parcelableInputStream = null;
            }
        }

        public void a() {
            this.f.set(true);
            a(-105, "download canceled.");
            if (this.h != null) {
                try {
                    this.h.cancel();
                } catch (RemoteException unused) {
                }
            }
        }

        private void a(String str) {
            if (this.g.compareAndSet(false, true)) {
                Iterator<DownloadListener> it = this.e.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess(this.f1818a, str);
                }
            }
        }

        private void a(int i, String str) {
            if (this.g.compareAndSet(false, true)) {
                Iterator<DownloadListener> it = this.e.iterator();
                while (it.hasNext()) {
                    it.next().onFail(this.f1818a, i, str);
                }
            }
        }

        private void a(long j, long j2) {
            if (this.g.get()) {
                return;
            }
            Iterator<DownloadListener> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onProgress(this.f1818a, j, j2);
            }
        }

        private long a(int i, Map<String, List<String>> map, long j) {
            int iLastIndexOf;
            try {
                if (i == 200) {
                    return Long.parseLong(HttpHelper.getSingleHeaderFieldByKey(map, "Content-Length"));
                }
                if (i != 206) {
                    return 0L;
                }
                String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, Headers.KEY_CONTENT_RANGE);
                long j2 = (singleHeaderFieldByKey == null || (iLastIndexOf = singleHeaderFieldByKey.lastIndexOf(47)) == -1) ? 0L : Long.parseLong(singleHeaderFieldByKey.substring(iLastIndexOf + 1));
                if (j2 == 0) {
                    try {
                        return Long.parseLong(HttpHelper.getSingleHeaderFieldByKey(map, "Content-Length")) + j;
                    } catch (Exception unused) {
                    }
                }
                return j2;
            } catch (Exception unused2) {
                return 0L;
            }
        }

        private void a(List<Header> list) {
            if (list != null) {
                ListIterator<Header> listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    if (Headers.KEY_RANGE.equalsIgnoreCase(listIterator.next().getName())) {
                        listIterator.remove();
                        return;
                    }
                }
            }
        }

        private String a(URL url) {
            String path = url.getPath();
            int iLastIndexOf = path.lastIndexOf(47);
            String strSubstring = iLastIndexOf != -1 ? path.substring(iLastIndexOf + 1, path.length()) : null;
            if (!TextUtils.isEmpty(strSubstring)) {
                return strSubstring;
            }
            String strMd5ToHex = StringUtils.md5ToHex(url.toString());
            return strMd5ToHex == null ? url.getFile() : strMd5ToHex;
        }
    }

    private DownloadManager() {
        this.f1814a = new SparseArray<>(6);
        this.f1815b = new AtomicInteger(0);
        this.f1816c = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.d = null;
        this.d = NetworkSdkSetting.getContext();
        this.f1816c.allowCoreThreadTimeOut(true);
        a();
    }

    public int enqueue(String str, String str2, String str3, DownloadListener downloadListener) {
        int i = 0;
        if (ALog.isPrintLog(2)) {
            ALog.i(TAG, "enqueue", null, "folder", str2, "filename", str3, "url", str);
        }
        if (this.d == null) {
            ALog.e(TAG, "network sdk not initialized.", null, new Object[0]);
            return -1;
        }
        try {
            URL url = new URL(str);
            if (!TextUtils.isEmpty(str2) && !a(str2)) {
                ALog.e(TAG, "file folder invalid.", null, new Object[0]);
                if (downloadListener != null) {
                    downloadListener.onFail(-1, -101, "file folder path invalid");
                }
                return -1;
            }
            synchronized (this.f1814a) {
                int size = this.f1814a.size();
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    b bVarValueAt = this.f1814a.valueAt(i);
                    if (!url.equals(bVarValueAt.f1819b)) {
                        i++;
                    } else if (bVarValueAt.a(downloadListener)) {
                        return bVarValueAt.f1818a;
                    }
                }
                b bVar = new b(url, str2, str3, downloadListener);
                this.f1814a.put(bVar.f1818a, bVar);
                this.f1816c.submit(bVar);
                return bVar.f1818a;
            }
        } catch (MalformedURLException e) {
            ALog.e(TAG, "url invalid.", null, e, new Object[0]);
            if (downloadListener != null) {
                downloadListener.onFail(-1, -100, "url invalid");
            }
            return -1;
        }
    }

    private void a() {
        if (this.d != null) {
            File file = new File(this.d.getExternalFilesDir(null), "downloads");
            if (file.exists()) {
                return;
            }
            file.mkdir();
        }
    }

    private boolean a(String str) {
        if (this.d != null) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    return true;
                }
                return file.mkdir();
            } catch (Exception unused) {
                ALog.e(TAG, "create folder failed", null, "folder", str);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File a(String str, boolean z) {
        String strMd5ToHex = StringUtils.md5ToHex(str);
        if (strMd5ToHex != null) {
            str = strMd5ToHex;
        }
        if (z) {
            return new File(this.d.getExternalCacheDir(), str);
        }
        return new File(this.d.getCacheDir(), str);
    }
}
