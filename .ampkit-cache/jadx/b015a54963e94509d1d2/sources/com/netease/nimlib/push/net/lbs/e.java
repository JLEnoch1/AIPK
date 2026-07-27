package com.netease.nimlib.push.net.lbs;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f16037a = new e();

    public static e a() {
        return f16037a;
    }

    private String c() {
        return com.netease.nimlib.a.f14195a + HXBridgeUtil.SPLIT_MARK + "rtc_turn.dat";
    }

    public String[] b() {
        BufferedReader bufferedReader;
        String line;
        File fileA;
        try {
            fileA = com.netease.nimlib.log.c.a.a.a(c());
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        if (fileA != null && fileA.exists()) {
            bufferedReader = new BufferedReader(new FileReader(fileA));
            try {
                line = bufferedReader.readLine();
            } catch (Throwable th2) {
                th = th2;
                try {
                    com.netease.nimlib.log.b.a("get turn address error", th);
                    a(bufferedReader);
                    line = null;
                } finally {
                    a(bufferedReader);
                }
            }
            com.netease.nimlib.log.c.b.a.c("ui", "get turn address:" + line);
            if (line == null || line.isEmpty()) {
                return null;
            }
            return line.split(";");
        }
        a((Closeable) null);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.netease.nimlib.push.net.lbs.e] */
    synchronized void a(String str) {
        File fileA;
        ?? r0 = 0;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                fileA = com.netease.nimlib.log.c.a.a.a(c());
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        if (fileA == null) {
            a(null);
            return;
        }
        BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(fileA, false));
        try {
            bufferedWriter2.write(str);
            bufferedWriter2.flush();
            String str2 = "core";
            com.netease.nimlib.log.c.b.a.c("core", "update turn address:" + str);
            a(bufferedWriter2);
            r0 = str2;
        } catch (Exception e2) {
            e = e2;
            bufferedWriter = bufferedWriter2;
            e.printStackTrace();
            a(bufferedWriter);
            r0 = bufferedWriter;
        } catch (Throwable th2) {
            th = th2;
            r0 = bufferedWriter2;
            a(r0);
            throw th;
        }
        e.printStackTrace();
        a(bufferedWriter);
        r0 = bufferedWriter;
    }

    private void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
