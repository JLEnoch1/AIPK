package com.bykv.vk.openvk.component.video.j.xt.j;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.openvk.component.video.j.xt.r;
import com.bykv.vk.openvk.component.video.j.xt.up;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends com.bykv.vk.openvk.component.video.j.xt.j.j {
    private volatile long ae;
    private final ReentrantReadWriteLock cw;
    private final xt g;
    public final File j;
    private final Set<j> m;
    private final Runnable oq;
    private final Handler qv;
    private final ReentrantReadWriteLock.ReadLock r;
    private volatile float tl;
    private final ReentrantReadWriteLock.WriteLock up;
    private final LinkedHashMap<String, File> xt = new LinkedHashMap<>(0, 0.75f, true);

    public interface j {
        void j(String str);

        void j(Set<String> set);
    }

    private static final class xt {
        private final Map<String, Integer> j;

        private xt() {
            this.j = new HashMap();
        }

        synchronized boolean cw(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.j.containsKey(str);
        }

        synchronized void j(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.j.get(str);
                if (num == null) {
                    this.j.put(str, 1);
                    return;
                }
                this.j.put(str, Integer.valueOf(num.intValue() + 1));
            }
        }

        synchronized void xt(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = this.j.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.j.remove(str);
                    return;
                }
                this.j.put(str, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public cw(File file) throws IOException {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.cw = reentrantReadWriteLock;
        this.r = reentrantReadWriteLock.readLock();
        this.up = reentrantReadWriteLock.writeLock();
        this.m = Collections.newSetFromMap(new ConcurrentHashMap());
        this.ae = 104857600L;
        this.tl = 0.5f;
        this.g = new xt();
        this.oq = new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.xt.j.cw.1
            @Override // java.lang.Runnable
            public void run() {
                ae.xt(new g("cleanupCmd", 1) { // from class: com.bykv.vk.openvk.component.video.j.xt.j.cw.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        cw cwVar = cw.this;
                        cwVar.xt(cwVar.ae);
                    }
                });
            }
        };
        this.qv = new Handler(Looper.getMainLooper());
        if (file != null && file.exists() && file.isDirectory() && file.canRead() && file.canWrite()) {
            this.j = file;
            ae.xt(new g("DiskLruCache", 5) { // from class: com.bykv.vk.openvk.component.video.j.xt.j.cw.2
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.xt();
                }
            });
            return;
        }
        if (file == null) {
            str = " dir null";
        } else {
            str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
        }
        throw new IOException("dir error!  ".concat(String.valueOf(str)));
    }

    private void cw() {
        this.qv.removeCallbacks(this.oq);
        this.qv.postDelayed(this.oq, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.j.j
    public File r(String str) {
        if (!this.r.tryLock()) {
            return null;
        }
        File file = this.xt.get(str);
        this.r.unlock();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt() {
        this.up.lock();
        try {
            File[] fileArrListFiles = this.j.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                final HashMap map = new HashMap(fileArrListFiles.length);
                ArrayList<File> arrayList = new ArrayList(fileArrListFiles.length);
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        map.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator<File>() { // from class: com.bykv.vk.openvk.component.video.j.xt.j.cw.3
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        long jLongValue = ((Long) map.get(file2)).longValue() - ((Long) map.get(file3)).longValue();
                        if (jLongValue < 0) {
                            return -1;
                        }
                        return jLongValue > 0 ? 1 : 0;
                    }
                });
                for (File file2 : arrayList) {
                    this.xt.put(j(file2), file2);
                }
            }
            this.up.unlock();
            cw();
        } catch (Throwable th) {
            this.up.unlock();
            throw th;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.j.j
    public File cw(String str) {
        this.r.lock();
        File file = this.xt.get(str);
        this.r.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.j, str);
        this.up.lock();
        this.xt.put(str, file2);
        this.up.unlock();
        Iterator<j> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().j(str);
        }
        cw();
        return file2;
    }

    public void j(j jVar) {
        if (jVar != null) {
            this.m.add(jVar);
        }
    }

    public void j(long j2) {
        this.ae = j2;
        cw();
    }

    public void j() {
        r.cw().r();
        Context context = up.getContext();
        if (context != null) {
            com.bykv.vk.openvk.component.video.j.xt.xt.cw.j(context).j(0);
        }
        this.qv.removeCallbacks(this.oq);
        ae.xt(new g("clear", 1) { // from class: com.bykv.vk.openvk.component.video.j.xt.j.cw.4
            @Override // java.lang.Runnable
            public void run() {
                cw.this.xt(0L);
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.j.j
    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.g.j(str);
    }

    private String j(File file) {
        return file.getName();
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.j.j
    public void xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.g.xt(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4 A[LOOP:3: B:41:0x00de->B:43:0x00e4, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void xt(long j2) {
        HashSet hashSet;
        Iterator<j> it;
        long length;
        final HashSet hashSet2 = new HashSet();
        this.up.lock();
        HashSet hashSet3 = null;
        try {
            Iterator<Map.Entry<String, File>> it2 = this.xt.entrySet().iterator();
            length = 0;
            while (it2.hasNext()) {
                length += it2.next().getValue().length();
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (length <= j2) {
                return;
            }
            long j3 = (long) (j2 * this.tl);
            hashSet = new HashSet();
            try {
                for (Map.Entry<String, File> entry : this.xt.entrySet()) {
                    File value = entry.getValue();
                    if (value != null && value.exists()) {
                        if (!this.g.cw(j(value))) {
                            long length2 = value.length();
                            File file = new File(value.getAbsolutePath() + "-tmp");
                            if (value.renameTo(file)) {
                                hashSet2.add(file);
                                length -= length2;
                                hashSet.add(entry.getKey());
                            }
                        }
                    } else {
                        hashSet.add(entry.getKey());
                    }
                    if (length <= j3) {
                        break;
                    }
                }
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    this.xt.remove((String) it3.next());
                }
            } catch (Throwable th2) {
                th = th2;
                hashSet3 = hashSet;
                vl.j(th);
                this.up.unlock();
                hashSet = hashSet3;
            }
            it = this.m.iterator();
            while (it.hasNext()) {
                it.next().j(hashSet);
            }
            ae.xt(new g("trimSize", 1) { // from class: com.bykv.vk.openvk.component.video.j.xt.j.cw.5
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it4 = hashSet2.iterator();
                    while (it4.hasNext()) {
                        try {
                            ((File) it4.next()).delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            vl.j(th);
            this.up.unlock();
            hashSet = hashSet3;
            it = this.m.iterator();
            while (it.hasNext()) {
            }
            ae.xt(new g("trimSize", 1) { // from class: com.bykv.vk.openvk.component.video.j.xt.j.cw.5
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it4 = hashSet2.iterator();
                    while (it4.hasNext()) {
                        try {
                            ((File) it4.next()).delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } finally {
            this.up.unlock();
        }
    }
}
