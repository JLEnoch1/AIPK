package com.alibaba.sdk.android.man.crashreporter.d;

import android.content.Context;
import com.alibaba.sdk.android.man.crashreporter.e.f;
import com.alibaba.sdk.android.man.crashreporter.global.BaseDataContent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3384a;
    private com.alibaba.sdk.android.man.crashreporter.c environment;
    private final String TOMBSTONE_PATH = "tombstone";
    private final String FILENAME = com.alibaba.sdk.android.man.crashreporter.handler.c.a.MODULE;
    private final String t = ".base";

    public a(Context context, com.alibaba.sdk.android.man.crashreporter.c cVar) {
        this.f3384a = context;
        this.environment = cVar;
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.b, com.alibaba.sdk.android.man.crashreporter.d.c
    public void a(BaseDataContent baseDataContent) throws Throwable {
        if (baseDataContent == null) {
            com.alibaba.sdk.android.man.crashreporter.b.a.g("base data object is null!");
            return;
        }
        File dir = this.f3384a.getDir("tombstone", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        if (dir.canWrite()) {
            try {
                com.alibaba.sdk.android.man.crashreporter.d.a.a.a(baseDataContent, new File(String.format("%s/%s%s", dir, com.alibaba.sdk.android.man.crashreporter.handler.c.a.MODULE, ".base")));
                com.alibaba.sdk.android.man.crashreporter.b.a.e("base data succ");
            } catch (Exception e) {
                com.alibaba.sdk.android.man.crashreporter.b.a.d("base data write error.", e);
            }
        }
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.b, com.alibaba.sdk.android.man.crashreporter.d.c
    public void b(boolean z) throws Throwable {
        BaseDataContent baseDataContentA;
        if (!z || (baseDataContentA = a()) == null) {
            return;
        }
        baseDataContentA.hashCode = null;
        baseDataContentA.path = null;
        baseDataContentA.times = 0;
        a(baseDataContentA);
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.b, com.alibaba.sdk.android.man.crashreporter.d.c
    public String h() throws Throwable {
        try {
            BaseDataContent baseDataContentA = a();
            if (baseDataContentA != null) {
                String str = baseDataContentA.userNick;
                if (str != null) {
                    return str;
                }
            }
            return "";
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("get local user nick err!", e);
            return "";
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0072: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:34:0x0072 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    @Override // com.alibaba.sdk.android.man.crashreporter.d.b, com.alibaba.sdk.android.man.crashreporter.d.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BaseDataContent a() throws Throwable {
        FileInputStream fileInputStream;
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            try {
                File file = new File(String.format("%s/%s%s", this.f3384a.getDir("tombstone", 0).getPath(), com.alibaba.sdk.android.man.crashreporter.handler.c.a.MODULE, ".base"));
                if (file.exists() && file.isFile()) {
                    fileInputStream = new FileInputStream(file);
                    try {
                        Object objA = com.alibaba.sdk.android.man.crashreporter.d.a.a.a(fileInputStream);
                        if (objA != null && (objA instanceof BaseDataContent)) {
                            BaseDataContent baseDataContent = (BaseDataContent) objA;
                            f.a(fileInputStream);
                            return baseDataContent;
                        }
                    } catch (FileNotFoundException unused) {
                        com.alibaba.sdk.android.man.crashreporter.b.a.h(String.format("Trying to load crash report but base data not found.", new Object[0]));
                        if (fileInputStream != null) {
                            f.a(fileInputStream);
                        }
                        return null;
                    } catch (Exception e) {
                        e = e;
                        com.alibaba.sdk.android.man.crashreporter.b.a.d("read base data file error.", e);
                        if (fileInputStream != null) {
                        }
                        return null;
                    }
                } else {
                    fileInputStream = null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    f.a(inputStream2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            fileInputStream = null;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
            }
            throw th;
        }
        if (fileInputStream != null) {
            f.a(fileInputStream);
        }
        return null;
    }
}
