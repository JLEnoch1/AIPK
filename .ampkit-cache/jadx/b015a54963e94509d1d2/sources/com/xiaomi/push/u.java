package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f19852a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f1129a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private RandomAccessFile f1130a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f1131a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private FileLock f1132a;

    private u(Context context) {
        this.f1129a = context;
    }

    public static u a(Context context, File file) throws IOException {
        com.xiaomi.channel.commonutils.logger.b.c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        Set<String> set = f19852a;
        if (!set.add(str)) {
            throw new IOException("abtain lock failure");
        }
        u uVar = new u(context);
        uVar.f1131a = str;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            uVar.f1130a = randomAccessFile;
            uVar.f1132a = randomAccessFile.getChannel().lock();
            com.xiaomi.channel.commonutils.logger.b.c("Locked: " + str + " :" + uVar.f1132a);
            if (uVar.f1132a == null) {
                RandomAccessFile randomAccessFile2 = uVar.f1130a;
                if (randomAccessFile2 != null) {
                    y.a(randomAccessFile2);
                }
                set.remove(uVar.f1131a);
            }
            return uVar;
        } catch (Throwable th) {
            if (uVar.f1132a == null) {
                RandomAccessFile randomAccessFile3 = uVar.f1130a;
                if (randomAccessFile3 != null) {
                    y.a(randomAccessFile3);
                }
                f19852a.remove(uVar.f1131a);
            }
            throw th;
        }
    }

    public void a() {
        com.xiaomi.channel.commonutils.logger.b.c("unLock: " + this.f1132a);
        FileLock fileLock = this.f1132a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f1132a.release();
            } catch (IOException unused) {
            }
            this.f1132a = null;
        }
        RandomAccessFile randomAccessFile = this.f1130a;
        if (randomAccessFile != null) {
            y.a(randomAccessFile);
        }
        f19852a.remove(this.f1131a);
    }
}
