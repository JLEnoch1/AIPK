package com.netease.nimlib.j.d;

import android.text.TextUtils;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.i.l;
import com.netease.nimlib.net.a.a.e;
import com.netease.nimlib.net.a.a.f;
import com.netease.nimlib.net.a.a.g;
import com.netease.nimlib.sdk.migration.model.IHistoryRecord;
import com.netease.nimlib.sdk.migration.processor.IMsgImportProcessor;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class c extends a {
    private IMsgImportProcessor f;
    private e g;
    private com.netease.nimlib.j.a.a h;

    public c(l lVar, IMsgImportProcessor iMsgImportProcessor, boolean z) {
        super(lVar, iMsgImportProcessor, "MigrationImportTask", z);
        this.f = iMsgImportProcessor;
    }

    private void c() {
        this.f15274c = System.currentTimeMillis();
        com.netease.nimlib.log.c.b.a.d("MigrationImportTask", "start process , start time = " + this.f15274c);
        i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.j.b.b()) { // from class: com.netease.nimlib.j.d.c.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (aVar.n()) {
                    c.this.a((com.netease.nimlib.j.c.a) aVar);
                } else {
                    c.this.a(aVar.r());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.netease.nimlib.j.b.a().a(new Runnable() { // from class: com.netease.nimlib.j.d.c.3
            @Override // java.lang.Runnable
            public void run() {
                c.this.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        File fileUnzip;
        if (this.f15272a) {
            return;
        }
        try {
            fileUnzip = this.f.decrypt(this.f15273b, this.h.getSecretKey());
        } catch (Exception e) {
            a(e, "decrypt file err", -202);
            fileUnzip = null;
        }
        if (fileUnzip == null || a(fileUnzip)) {
            a(new IllegalStateException("decrypt err , file not exist or len is 0"), "decrypt file err", -202);
            return;
        }
        this.e.add(fileUnzip);
        com.netease.nimlib.log.c.b.a.d("MigrationImportTask", "after decrypt , total coast time = " + (System.currentTimeMillis() - this.f15274c) + ", origin file len = " + this.f15273b.length() + " , decrypt len =" + fileUnzip.length());
        try {
            fileUnzip = this.f.unzip(fileUnzip);
        } catch (Exception e2) {
            a(e2, "unzip file err", -203);
        }
        if (a(fileUnzip)) {
            a(new IllegalStateException("unzip err , file not exist or len is 0  "), "unzip file err", -203);
            return;
        }
        com.netease.nimlib.log.c.b.a.d("MigrationImportTask", "after unzip , total coast time = " + (System.currentTimeMillis() - this.f15274c) + " , unzip len =" + fileUnzip.length());
        this.e.add(fileUnzip);
        try {
            b(fileUnzip);
        } catch (Exception e3) {
            a(e3, "read file or save db err", -204);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f15272a) {
            return;
        }
        c();
    }

    private void b(File file) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    String line = bufferedReader.readLine();
                    com.netease.nimlib.log.c.b.a.d("MigrationImportTask", "after parse index , total coast time = " + (System.currentTimeMillis() - this.f15274c) + ", index info = " + line);
                    if (TextUtils.isEmpty(line)) {
                        a(-204);
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                        return;
                    }
                    com.netease.nimlib.j.a.b bVar = new com.netease.nimlib.j.a.b(line);
                    if (bVar.a()) {
                        a(-204);
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                        return;
                    }
                    int iC = bVar.c();
                    ArrayList<IMMessageImpl> arrayList = new ArrayList<>(100);
                    int iA = 0;
                    int i = 0;
                    int iA2 = 0;
                    while (true) {
                        String line2 = bufferedReader.readLine();
                        if (line2 == null) {
                            if (!arrayList.isEmpty()) {
                                iA += a(arrayList);
                                a(iC, i, iA2);
                            }
                            if (i == iC) {
                                a(200);
                            } else {
                                a(-205);
                            }
                            com.netease.nimlib.log.c.b.a.d("MigrationImportTask", "process file done , total coast time = " + (System.currentTimeMillis() - this.f15274c) + ", totalCount = " + iC + " , reallyCount = " + i + " ,  saveCount = " + iA);
                            bufferedReader.close();
                            inputStreamReader.close();
                            fileInputStream.close();
                            return;
                        }
                        if (this.f15272a) {
                            bufferedReader.close();
                            inputStreamReader.close();
                            fileInputStream.close();
                            return;
                        } else {
                            IMMessageImpl iMMessageImplA = com.netease.nimlib.j.a.a(line2, com.netease.nimlib.e.b());
                            if (iMMessageImplA != null) {
                                i++;
                                arrayList.add(iMMessageImplA);
                            }
                            if (arrayList.size() >= 100) {
                                iA += a(arrayList);
                                iA2 = a(iC, i, iA2);
                            }
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // com.netease.nimlib.j.d.a
    public void a() {
        super.a();
        if (this.g != null) {
            if (com.netease.nimlib.biz.b.b.a().b()) {
                com.netease.nimlib.biz.b.b.a().a(this.g);
            } else {
                g.a().b(this.g);
            }
            this.g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.j.c.a aVar) {
        if (this.f15272a) {
            return;
        }
        ArrayList<IHistoryRecord> arrayListA = aVar.a();
        if (com.netease.nimlib.o.b.a((Collection) arrayListA)) {
            a(-200);
            return;
        }
        this.h = (com.netease.nimlib.j.a.a) arrayListA.get(0);
        com.netease.nimlib.log.c.b.a.d("MigrationImportTask", "after request , total coast time = " + (System.currentTimeMillis() - this.f15274c));
        a(this.h.getUrl());
    }

    private void a(String str) {
        f fVar = new f() { // from class: com.netease.nimlib.j.d.c.2

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f15282a = 1;

            @Override // com.netease.nimlib.net.a.a.f
            public void onCancel(e eVar) {
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onExpire(e eVar, String str2) {
                onFail(eVar, str2);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onFail(e eVar, String str2) {
                c.this.a(-201);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onGetLength(e eVar, long j) {
                this.f15282a = j;
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onOK(e eVar) {
                com.netease.nimlib.log.c.b.a.d("MigrationImportTask", "after download file  , total coast time = " + (System.currentTimeMillis() - c.this.f15274c));
                c.this.d();
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onProgress(e eVar, long j) {
                int i = (int) ((j * 100) / this.f15282a);
                c cVar = c.this;
                if (i >= 100) {
                    i = 100;
                }
                cVar.a(i, 3, true);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onStart(e eVar) {
            }
        };
        if (this.f15273b.exists()) {
            this.f15273b.delete();
        }
        if (com.netease.nimlib.biz.b.b.a().b()) {
            this.g = com.netease.nimlib.biz.b.b.a().a(str, this.f15273b.getPath(), fVar);
        } else {
            this.g = new e(str, this.f15273b.getPath(), fVar);
            g.a().a(this.g);
        }
    }

    private int a(ArrayList<IMMessageImpl> arrayList) {
        Iterator<IMMessageImpl> it = arrayList.iterator();
        while (it.hasNext()) {
            if (MsgDBHelper.queryMessageIdByUuid(it.next().getUuid()) != 0) {
                it.remove();
            }
        }
        int size = arrayList.size();
        MsgDBHelper.saveMessages(arrayList);
        arrayList.clear();
        return size;
    }

    private int a(int i, int i2, int i3) {
        int i4 = (i2 * 100) / i;
        if (i4 - i3 > 5 || i4 >= 100) {
            i3 = i4 < 100 ? i4 : 100;
            a(i3, 4, false);
        }
        return i3;
    }
}
