package com.alibaba.sdk.android.man.crashreporter.d;

import android.content.Context;
import com.alibaba.sdk.android.man.crashreporter.e.e;
import com.alibaba.sdk.android.man.crashreporter.e.f;
import com.alibaba.sdk.android.man.crashreporter.e.i;
import com.alibaba.sdk.android.man.crashreporter.global.BaseDataContent;
import com.alibaba.sdk.android.man.crashreporter.global.CrashReportDataForSave;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {
    private final String TOMBSTONE_PATH = "tombstone";
    private final String MOTU_PATH = "motu";
    private final String t = ".stacktrace";
    private final String u = "-waitsend";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3386a = null;

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public BaseDataContent a() {
        return null;
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public void a(BaseDataContent baseDataContent) {
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public String[] a(int i) {
        Context context = this.f3386a;
        if (context == null) {
            com.alibaba.sdk.android.man.crashreporter.b.a.h("Trying to load crash report but context is null.");
            return null;
        }
        if (i == 0 || i == 2) {
            return com.alibaba.sdk.android.man.crashreporter.d.a.a.a(context, "tombstone");
        }
        if (i == 1) {
            return com.alibaba.sdk.android.man.crashreporter.d.a.a.a(this.f3386a, String.format("%s/%s", context.getDir("tombstone", 0).getAbsolutePath(), "motu"), ".stacktrace");
        }
        return null;
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public CrashReportDataForSave b(String str) throws Throwable {
        String str2;
        FileInputStream fileInputStream;
        Context context = this.f3386a;
        FileInputStream fileInputStream2 = null;
        if (context == null) {
            com.alibaba.sdk.android.man.crashreporter.b.a.h("Trying to load crash report but context is null.");
            return null;
        }
        try {
            try {
                str2 = context.getDir("tombstone", 0).getPath() + HXBridgeUtil.SPLIT_MARK + str;
                try {
                    fileInputStream = new FileInputStream(new File(str2));
                    try {
                        try {
                            Object objA = com.alibaba.sdk.android.man.crashreporter.d.a.a.a(fileInputStream);
                            if (!(objA instanceof CrashReportDataForSave)) {
                                f.a(fileInputStream);
                                return null;
                            }
                            CrashReportDataForSave crashReportDataForSave = (CrashReportDataForSave) objA;
                            f.a(fileInputStream);
                            return crashReportDataForSave;
                        } catch (Exception unused) {
                            com.alibaba.sdk.android.man.crashreporter.b.a.h(String.format("Trying to load crash report but file:%s not found.", str2));
                            if (str2 != null) {
                                e.i(str2);
                            }
                            if (fileInputStream != null) {
                                f.a(fileInputStream);
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                    }
                } catch (Exception unused2) {
                    fileInputStream = null;
                }
                th = th;
                fileInputStream2 = fileInputStream;
            } catch (Exception unused3) {
                str2 = null;
                fileInputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (fileInputStream2 != null) {
            f.a(fileInputStream2);
        }
        throw th;
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public void b(boolean z) {
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public boolean c(Context context) {
        try {
            this.f3386a = context;
            return true;
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("init storer err", e);
            return false;
        }
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public String h() {
        return "";
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public String i() {
        File dir = this.f3386a.getDir("tombstone", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        if (dir.canWrite()) {
            return dir.getPath();
        }
        return null;
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public String j() {
        return ".stacktrace";
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public boolean a(CrashReportDataForSave crashReportDataForSave, int i) {
        String str = crashReportDataForSave.path;
        if (str == null && i == 1) {
            return true;
        }
        if (i.a((CharSequence) str)) {
            return false;
        }
        String str2 = crashReportDataForSave.path;
        File file = new File(str2);
        if (!file.exists()) {
            file = new File(str2 + "-waitsend");
            if (file.exists() && file.isFile()) {
                crashReportDataForSave.path = str2 + "-waitsend";
                com.alibaba.sdk.android.man.crashreporter.b.a.e("file exists!");
                return true;
            }
        }
        if (file.exists() && file.isFile()) {
            String str3 = str2 + "-waitsend";
            if (file.renameTo(new File(str3))) {
                crashReportDataForSave.path = str3;
                com.alibaba.sdk.android.man.crashreporter.b.a.e("file exists!");
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public void b(CrashReportDataForSave crashReportDataForSave) throws Throwable {
        if (this.f3386a == null) {
            com.alibaba.sdk.android.man.crashreporter.b.a.h("Trying to load crash report but context is null.");
            return;
        }
        try {
            File fileA = a(crashReportDataForSave.fileName);
            if (fileA != null) {
                com.alibaba.sdk.android.man.crashreporter.b.a.b("save crash file: ", fileA.getAbsolutePath());
                com.alibaba.sdk.android.man.crashreporter.d.a.a.a(crashReportDataForSave, fileA);
                com.alibaba.sdk.android.man.crashreporter.b.a.e("save crash file succ ");
            } else {
                com.alibaba.sdk.android.man.crashreporter.b.a.h("store crash report file failure!");
            }
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("crash data save error.", e);
        }
    }

    private File a(String str) {
        File dir = this.f3386a.getDir("tombstone", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        if (!dir.canWrite()) {
            return null;
        }
        try {
            return new File(str.contains(".stacktrace") ? String.format("%s/%s", dir.getPath(), str) : String.format("%s/%s%s", dir.getPath(), str, ".stacktrace"));
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("data build error.", e);
            return null;
        }
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    public String a(long j) {
        return String.format("%s_%s", Integer.toString(i.a(i.a(com.alibaba.sdk.android.man.crashreporter.e.a.a(this.f3386a), ""))), Long.valueOf(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    @Override // com.alibaba.sdk.android.man.crashreporter.d.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CrashReportDataForSave a(String str, int i) throws Throwable {
        FileInputStream fileInputStream;
        CrashReportDataForSave crashReportDataForSave;
        FileInputStream fileInputStream2 = null;
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (file.exists() && file.isFile() && file.canRead() && file.canWrite()) {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            Object objA = com.alibaba.sdk.android.man.crashreporter.d.a.a.a(fileInputStream);
                            if (!(objA instanceof CrashReportDataForSave)) {
                                f.a(fileInputStream);
                                return null;
                            }
                            crashReportDataForSave = (CrashReportDataForSave) objA;
                            f.a(fileInputStream);
                        } catch (FileNotFoundException unused) {
                            com.alibaba.sdk.android.man.crashreporter.b.a.h(String.format("Trying to load deduplication crash report but file not found.", new Object[0]));
                            if (fileInputStream != null) {
                                f.a(fileInputStream);
                            }
                            crashReportDataForSave = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            f.a(fileInputStream2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException unused2) {
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream2 != null) {
                    }
                    throw th;
                }
                if (crashReportDataForSave != null) {
                    try {
                        crashReportDataForSave.times = Integer.valueOf(i);
                        com.alibaba.sdk.android.man.crashreporter.d.a.a.a(crashReportDataForSave, file);
                        com.alibaba.sdk.android.man.crashreporter.b.a.e("save deduplication file succ ");
                        return crashReportDataForSave;
                    } catch (Exception e) {
                        com.alibaba.sdk.android.man.crashreporter.b.a.d("deduplicationFile build error.", e);
                    }
                }
            }
            return null;
        }
        com.alibaba.sdk.android.man.crashreporter.b.a.h("load file failure");
        return null;
    }
}
