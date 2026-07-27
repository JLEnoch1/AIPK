package com.netease.nimlib.o.b;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.n.b.i;
import com.netease.nimlib.n.e;
import com.netease.nimlib.sdk.util.NIMUtil;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static String f15859a = ".nomedia";
    private static a d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f15860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15861c = null;

    private a() {
    }

    public static synchronized a a() {
        if (d == null) {
            d = new a();
        }
        return d;
    }

    private void b(String str) {
        File file = new File(str + HXBridgeUtil.SPLIT_MARK + f15859a);
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void e() {
        File file = new File(this.f15861c);
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        boolean zA = true;
        for (b bVar : b.values()) {
            zA &= a(this.f15861c + bVar.a());
        }
        if (zA) {
            b(this.f15861c);
        }
    }

    public long c() {
        return c(this.f15861c);
    }

    String d() {
        return this.f15861c;
    }

    private long c(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public void a(Context context, String str) throws Exception {
        this.f15860b = context;
        if (TextUtils.isEmpty(str)) {
            try {
                if (context.getCacheDir() != null) {
                    str = context.getCacheDir().getAbsolutePath() + "/nim/";
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (!file.exists()) {
                    if (file.getParentFile().exists()) {
                        file.mkdir();
                    } else {
                        file.mkdirs();
                    }
                }
                if (file.exists() && !file.isFile()) {
                    this.f15861c = str;
                    if (!str.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                        this.f15861c = str + HXBridgeUtil.SPLIT_MARK;
                    }
                }
            }
            if (TextUtils.isEmpty(this.f15861c)) {
                a(context);
            }
            e();
        } catch (Exception e) {
            e.a(i.kCreateDirectory, str, "NimExternalStorage#init failed,exception = " + e);
            throw e;
        }
    }

    String b(String str, b bVar) {
        return TextUtils.isEmpty(str) ? "" : a(str, bVar, false, true);
    }

    boolean b() {
        if (Environment.getExternalStorageDirectory() == null) {
            com.netease.nimlib.log.c.b.a.f("NimExternalStorage", "isSdkStorageReady Environment.getExternalStorageDirectory() == null");
            return true;
        }
        if (this.f15861c.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath())) {
            return Environment.getExternalStorageState().equals("mounted");
        }
        return true;
    }

    private void a(Context context) {
        this.f15861c = NIMUtil.getNimDefaultCacheDir(context);
    }

    private boolean a(String str) {
        File file = new File(str);
        boolean zExists = file.exists();
        return !zExists ? file.mkdirs() : zExists;
    }

    public String a(String str, b bVar) {
        return a(str, bVar, false, false);
    }

    private String a(String str, b bVar, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder(a(bVar));
        if (!z) {
            sb.append(str);
        }
        String string = sb.toString();
        File file = new File(string);
        return z2 ? (!file.exists() || (!(z && file.isDirectory()) && (z || file.isDirectory()))) ? "" : string : string;
    }

    public String a(b bVar) {
        return this.f15861c + bVar.a();
    }
}
