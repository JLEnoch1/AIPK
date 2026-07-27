package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.ai;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes5.dex */
public abstract class dq extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f19388a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Context f384a;

    public dq(Context context, int i) {
        this.f19388a = i;
        this.f384a = context;
    }

    public static void a(Context context, hn hnVar) {
        di diVarM326a = dj.a().m326a();
        String strA = diVarM326a == null ? "" : diVarM326a.a();
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(hnVar.a())) {
            return;
        }
        a(context, hnVar, strA);
    }

    private static void a(Context context, hn hnVar, String str) {
        BufferedOutputStream bufferedOutputStream;
        RandomAccessFile randomAccessFile;
        byte[] bArrB = dl.b(str, ip.a(hnVar));
        if (bArrB == null || bArrB.length == 0) {
            return;
        }
        synchronized (dm.f19383a) {
            FileLock fileLock = null;
            try {
                try {
                    File file = new File(context.getExternalFilesDir(null), "push_cdata.lock");
                    y.m781a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        FileLock fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(context.getExternalFilesDir(null), "push_cdata.data"), true));
                            try {
                                bufferedOutputStream.write(ac.a(bArrB.length));
                                bufferedOutputStream.write(bArrB);
                                bufferedOutputStream.flush();
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException unused) {
                                    }
                                }
                                y.a(bufferedOutputStream);
                            } catch (IOException e) {
                                e = e;
                                fileLock = fileLockLock;
                                try {
                                    e.printStackTrace();
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    y.a(bufferedOutputStream);
                                } catch (Throwable th) {
                                    th = th;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    y.a(bufferedOutputStream);
                                    y.a(randomAccessFile);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileLock = fileLockLock;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                y.a(bufferedOutputStream);
                                y.a(randomAccessFile);
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            bufferedOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        bufferedOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream = null;
                randomAccessFile = null;
            } catch (Throwable th6) {
                th = th6;
                bufferedOutputStream = null;
                randomAccessFile = null;
            }
            y.a(randomAccessFile);
        }
    }

    private String c() {
        return "dc_job_result_time_" + mo263a();
    }

    private String d() {
        return "dc_job_result_" + mo263a();
    }

    /* JADX INFO: renamed from: a */
    public abstract hh mo328a();

    protected boolean a() {
        return dl.a(this.f384a, String.valueOf(mo263a()), this.f19388a);
    }

    public abstract String b();

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected boolean m329b() {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    protected boolean m330c() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        if (a()) {
            com.xiaomi.channel.commonutils.logger.b.m148a("DC run job mutual: " + mo263a());
            return;
        }
        di diVarM326a = dj.a().m326a();
        String strA = diVarM326a == null ? "" : diVarM326a.a();
        if (!TextUtils.isEmpty(strA) && m329b()) {
            if (m330c()) {
                SharedPreferences sharedPreferences = this.f384a.getSharedPreferences("mipush_extra", 0);
                if (bm.a(strB).equals(sharedPreferences.getString(d(), null))) {
                    long j = sharedPreferences.getLong(c(), 0L);
                    int iA = com.xiaomi.push.service.aq.a(this.f384a).a(hk.DCJobUploadRepeatedInterval.a(), 604800);
                    if ((System.currentTimeMillis() - j) / 1000 < this.f19388a) {
                        return;
                    }
                    if ((System.currentTimeMillis() - j) / 1000 < iA) {
                        strB = "same_" + j;
                    }
                }
            }
            hn hnVar = new hn();
            hnVar.a(strB);
            hnVar.a(System.currentTimeMillis());
            hnVar.a(mo328a());
            a(this.f384a, hnVar, strA);
        }
    }
}
