package com.netease.nimlib.j.d;

import android.text.TextUtils;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.e;
import com.netease.nimlib.i.l;
import com.netease.nimlib.net.a.b.a;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.migration.processor.IMsgExportProcessor;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a {
    private final String f;
    private IMsgExportProcessor g;
    private HashMap<String, Object> h;
    private String i;
    private a.c j;

    public b(IMsgExportProcessor iMsgExportProcessor, l lVar, HashMap<String, Object> map, String str, boolean z) {
        super(lVar, iMsgExportProcessor, "MigrationExportTask", z);
        this.f = "MigrationExportTask";
        this.g = iMsgExportProcessor;
        this.h = map;
        this.i = str;
    }

    private void b(int i) throws Exception {
        File file = new File(this.f15273b.getParentFile(), this.f15273b.getName() + "_temp");
        this.e.add(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
                    try {
                        this.f15274c = System.currentTimeMillis();
                        com.netease.nimlib.log.c.b.a.d("MigrationExportTask", "start process , file path =  " + file.getAbsolutePath() + " , total count = " + i + " , startTime = " + this.f15274c);
                        boolean z = false;
                        int i2 = 0;
                        int iA = 0;
                        int size = 0;
                        int i3 = 0;
                        while (!z) {
                            if (this.f15272a) {
                                bufferedWriter.close();
                                outputStreamWriter.close();
                                fileOutputStream.close();
                                return;
                            }
                            ArrayList<IMMessage> arrayListC = f.c(MsgDBHelper.queryMessageByPage(100, i2, true), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.j.d.b.1
                                @Override // com.netease.nimlib.o.f.b
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public IMMessage transform(IMMessageImpl iMMessageImpl) {
                                    return iMMessageImpl;
                                }
                            });
                            i2 += 100;
                            boolean z2 = arrayListC.size() < 100;
                            if (!com.netease.nimlib.o.b.a((Collection) arrayListC)) {
                                size += arrayListC.size();
                                ArrayList<IMMessage> arrayListA = a(arrayListC);
                                if (!com.netease.nimlib.o.b.a((Collection) arrayListA)) {
                                    ArrayList<IMMessage> arrayListFilterMsg = this.g.filterMsg(arrayListA);
                                    if (!com.netease.nimlib.o.b.a((Collection) arrayListFilterMsg)) {
                                        iA += a(arrayListFilterMsg, bufferedWriter);
                                        int i4 = (size * 100) / i;
                                        if (i4 - i3 > 5 || i4 >= 100) {
                                            int i5 = i4 < 100 ? i4 : 100;
                                            a(i5, 1, false);
                                            i3 = i5;
                                        }
                                    }
                                }
                            }
                            z = z2;
                        }
                        com.netease.nimlib.log.c.b.a.d("MigrationExportTask", "after write all msg to file , coast total time  =  " + (System.currentTimeMillis() - this.f15274c) + " , reallyCount = " + iA);
                        bufferedWriter.flush();
                        if (iA == 0) {
                            a(-105);
                            bufferedWriter.close();
                            outputStreamWriter.close();
                            fileOutputStream.close();
                            return;
                        }
                        a(iA, file, this.f15273b);
                        File fileB = b(this.f15273b);
                        if (fileB == null) {
                            bufferedWriter.close();
                            outputStreamWriter.close();
                            fileOutputStream.close();
                            return;
                        }
                        File fileC = c(fileB);
                        if (fileC == null) {
                            bufferedWriter.close();
                            outputStreamWriter.close();
                            fileOutputStream.close();
                        } else {
                            d(fileC);
                            bufferedWriter.close();
                            outputStreamWriter.close();
                            fileOutputStream.close();
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            a(th, "MigrationExportTaskprocess err", -101);
        }
    }

    private File c(File file) throws Exception {
        try {
            if (this.f15272a) {
                return null;
            }
            File fileEncrypt = this.g.encrypt(file);
            if (a(fileEncrypt)) {
                throw new IllegalStateException("encrypt file err , file not exist or len is 0 ");
            }
            com.netease.nimlib.log.c.b.a.d("MigrationExportTask", "after encrypt , coast total time  =  " + (System.currentTimeMillis() - this.f15274c) + ", encrypt len = " + fileEncrypt.length());
            this.e.add(fileEncrypt);
            return fileEncrypt;
        } catch (Exception e) {
            a(e, "custom zip file err", -103);
            throw e;
        }
    }

    private void d(File file) {
        if (this.f15272a) {
            return;
        }
        this.j = com.netease.nimlib.net.a.b.a.a().a(file.getAbsolutePath(), null, this.d, NimNosSceneKeyConstant.NIM_SYSTEM_NOS_SCENE, true, new com.netease.nimlib.net.a.b.c() { // from class: com.netease.nimlib.j.d.b.2
            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj) {
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, long j, long j2) {
                int i = (int) ((j * 100) / j2);
                if (i >= 95) {
                    i = 95;
                }
                b.this.a(i, 2, false);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, String str) {
                com.netease.nimlib.log.c.b.a.d("MigrationExportTask", "after upload file  , coast total time  =  " + (System.currentTimeMillis() - b.this.f15274c));
                b.this.a(str);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str) {
                b.this.a(-104);
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f15272a) {
            return;
        }
        int iCountAllMessage = MsgDBHelper.countAllMessage();
        if (iCountAllMessage <= 0) {
            a(-100);
            return;
        }
        try {
            b(iCountAllMessage);
        } catch (Exception e) {
            a(e, "process un know  err", -1);
        }
    }

    @Override // com.netease.nimlib.j.d.a
    public void a() {
        super.a();
        if (this.j != null) {
            com.netease.nimlib.net.a.b.a.a().c(this.j);
            this.j = null;
        }
    }

    private int a(ArrayList<IMMessage> arrayList, BufferedWriter bufferedWriter) throws IOException {
        try {
            Iterator<IMMessage> it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                String strA = com.netease.nimlib.j.a.a(it.next(), e.b());
                if (!TextUtils.isEmpty(strA)) {
                    bufferedWriter.write(strA);
                    bufferedWriter.newLine();
                    i++;
                }
            }
            return i;
        } catch (IOException e) {
            a(e, "write message to file err", -101);
            throw e;
        }
    }

    private void a(int i, File file, File file2) throws Exception {
        BufferedWriter bufferedWriter;
        String strB = new com.netease.nimlib.j.a.b(i).b();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
                            try {
                                bufferedWriter = new BufferedWriter(outputStreamWriter);
                            } finally {
                            }
                            try {
                                bufferedWriter.write(strB);
                                bufferedWriter.newLine();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line != null) {
                                        bufferedWriter.write(line);
                                        bufferedWriter.newLine();
                                    } else {
                                        bufferedWriter.flush();
                                        com.netease.nimlib.log.c.b.a.d("MigrationExportTask", "after append index info , coast total time  =  " + (System.currentTimeMillis() - this.f15274c) + " , index info = " + strB);
                                        bufferedWriter.close();
                                        outputStreamWriter.close();
                                        fileOutputStream.close();
                                        bufferedReader.close();
                                        inputStreamReader.close();
                                        fileInputStream.close();
                                        return;
                                    }
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            a(e, "append index info err ", -101);
            throw e;
        }
    }

    private File b(File file) throws Exception {
        try {
            if (this.f15272a) {
                return null;
            }
            File fileZip = this.g.zip(file);
            if (!a(fileZip)) {
                com.netease.nimlib.log.c.b.a.d("MigrationExportTask", "after zip , coast total time  =  " + (System.currentTimeMillis() - this.f15274c) + " , origin len = " + file.length() + " , zip len = " + fileZip.length());
                this.e.add(fileZip);
                return fileZip;
            }
            throw new IllegalStateException("zip file err ,  file not exist or len is 0 ");
        } catch (Exception e) {
            a(e, "custom zip file err", -102);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f15272a) {
            return;
        }
        i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.j.b.a(this.g.secretKey(), str, this.h, this.i)) { // from class: com.netease.nimlib.j.d.b.3
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                com.netease.nimlib.log.c.b.a.d("MigrationExportTask", "[final] after send request  , coast total time  =  " + (System.currentTimeMillis() - b.this.f15274c) + " , result = " + aVar.r());
                b.this.a(aVar.r());
            }
        });
    }

    private ArrayList<IMMessage> a(ArrayList<IMMessage> arrayList) {
        Iterator<IMMessage> it = arrayList.iterator();
        while (it.hasNext()) {
            IMMessageImpl iMMessageImpl = (IMMessageImpl) it.next();
            int value = iMMessageImpl.getMsgType().getValue();
            if (iMMessageImpl.getStatus() != MsgStatusEnum.success || (value != 0 && value != 1 && value != 2 && value != 3 && value != 6 && value != 100)) {
                it.remove();
            }
        }
        return arrayList;
    }
}
