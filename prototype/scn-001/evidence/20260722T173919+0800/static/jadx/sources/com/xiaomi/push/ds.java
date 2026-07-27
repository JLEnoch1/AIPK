package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.ai;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ds extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19389a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f385a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.aq f386a;

    public ds(Context context) {
        this.f19389a = context;
        this.f385a = context.getSharedPreferences("mipush_extra", 0);
        this.f386a = com.xiaomi.push.service.aq.a(context);
    }

    private List<hn> a(File file) {
        RandomAccessFile randomAccessFile;
        FileInputStream fileInputStream;
        di diVarM326a = dj.a().m326a();
        String strA = diVarM326a == null ? "" : diVarM326a.a();
        FileLock fileLock = null;
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (dm.f19383a) {
            try {
                File file2 = new File(this.f19389a.getExternalFilesDir(null), "push_cdata.lock");
                y.m781a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    FileLock fileLockLock = randomAccessFile.getChannel().lock();
                    try {
                        fileInputStream = new FileInputStream(file);
                        while (fileInputStream.read(bArr) == 4) {
                            try {
                                int iA = ac.a(bArr);
                                byte[] bArr2 = new byte[iA];
                                if (fileInputStream.read(bArr2) != iA) {
                                    break;
                                }
                                byte[] bArrA = dl.a(strA, bArr2);
                                if (bArrA != null && bArrA.length != 0) {
                                    hn hnVar = new hn();
                                    ip.a(hnVar, bArrA);
                                    arrayList.add(hnVar);
                                    a(hnVar);
                                }
                            } catch (Exception unused) {
                                fileLock = fileLockLock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                y.a(fileInputStream);
                            } catch (Throwable th) {
                                th = th;
                                fileLock = fileLockLock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused3) {
                                    }
                                }
                                y.a(fileInputStream);
                                y.a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            try {
                                fileLockLock.release();
                            } catch (IOException unused4) {
                            }
                        }
                        y.a(fileInputStream);
                    } catch (Exception unused5) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                } catch (Exception unused6) {
                    fileInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
            } catch (Exception unused7) {
                randomAccessFile = null;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
                fileInputStream = null;
            }
            y.a(randomAccessFile);
        }
        return arrayList;
    }

    private void a() {
        SharedPreferences.Editor editorEdit = this.f385a.edit();
        editorEdit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    private void a(hn hnVar) {
        if (hnVar.f643a != hh.AppInstallList || hnVar.f644a.startsWith("same_")) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f385a.edit();
        editorEdit.putLong("dc_job_result_time_4", hnVar.f642a);
        editorEdit.putString("dc_job_result_4", bm.a(hnVar.f644a));
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m331a() {
        if (bg.e(this.f19389a)) {
            return false;
        }
        if ((bg.g(this.f19389a) || bg.f(this.f19389a)) && !c()) {
            return true;
        }
        return (bg.h(this.f19389a) && !b()) || bg.i(this.f19389a);
    }

    private boolean b() {
        if (!this.f386a.a(hk.Upload3GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f385a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(RemoteMessageConst.DEFAULT_TTL, this.f386a.a(hk.Upload3GFrequency.a(), 432000)));
    }

    private boolean c() {
        if (!this.f386a.a(hk.Upload4GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f385a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(RemoteMessageConst.DEFAULT_TTL, this.f386a.a(hk.Upload4GFrequency.a(), 259200)));
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "1";
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.f19389a.getExternalFilesDir(null), "push_cdata.data");
        if (!bg.d(this.f19389a)) {
            if (file.length() > 1863680) {
                file.delete();
                return;
            }
            return;
        }
        if (!m331a() && file.exists()) {
            List<hn> listA = a(file);
            if (!ad.a(listA)) {
                int size = listA.size();
                if (size > 4000) {
                    listA = listA.subList(size + AVMDLDataLoader.AVMDLErrorIsInvalidRequestInfo, size);
                }
                hy hyVar = new hy();
                hyVar.a(listA);
                byte[] bArrA = y.a(ip.a(hyVar));
                ie ieVar = new ie("-1", false);
                ieVar.c(hp.DataCollection.f652a);
                ieVar.a(bArrA);
                di diVarM326a = dj.a().m326a();
                if (diVarM326a != null) {
                    diVarM326a.a(ieVar, hf.Notification, null);
                }
                a();
            }
            file.delete();
        }
    }
}
