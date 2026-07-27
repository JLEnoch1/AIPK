package com.bytedance.sdk.openadsdk.core.rn;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class p {
    private String j;

    private p() {
        xt();
    }

    private void cw() {
        try {
            com.bytedance.sdk.openadsdk.core.component.splash.j.j.j().cw();
        } catch (Throwable unused) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j().xt();
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.p.tl.j();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.component.adexpress.j.xt.xt.xt();
            com.bytedance.sdk.openadsdk.core.ugeno.up.j.xt().m();
        } catch (Throwable unused4) {
        }
        try {
            Function<SparseArray<Object>, Object> functionGx = com.bytedance.sdk.openadsdk.core.oq.i().gx();
            if (functionGx != null) {
                functionGx.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Void.class).xt());
            }
        } catch (Throwable unused5) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.cw.cw.j().oq();
            com.bytedance.sdk.openadsdk.core.cw.r.j().v();
            com.bytedance.sdk.openadsdk.core.cw.up.j().av();
        } catch (Throwable unused6) {
        }
    }

    public static p j() {
        return new p();
    }

    private void xt() {
        File fileJ;
        Context context = com.bytedance.sdk.openadsdk.core.v.getContext();
        if (context == null) {
            return;
        }
        try {
            if ("mounted".equals(com.bytedance.sdk.openadsdk.l.cw.j()) && (fileJ = com.bytedance.sdk.openadsdk.api.plugin.xt.j(context, "TTCache")) != null) {
                fileJ.mkdirs();
                this.j = fileJ.getPath();
            }
            if (TextUtils.isEmpty(this.j)) {
                File file = new File(com.bytedance.sdk.openadsdk.api.plugin.xt.j(context), "TTCache");
                file.mkdirs();
                this.j = file.getPath();
            }
        } catch (Throwable unused) {
        }
    }

    public void j(Thread thread, Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            zContains = string != null ? string.contains(TTAdConstant.class.getPackage().getName()) : false;
            com.bytedance.sdk.openadsdk.core.ae.r.j().j(thread, th);
        } catch (Throwable unused) {
        }
        if (zContains) {
            xt(thread, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void xt(Thread thread, Throwable th) {
        FileOutputStream fileOutputStream;
        int i;
        boolean z;
        FileInputStream fileInputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        FileInputStream fileInputStream2 = null;
        fileInputStream = null;
        try {
            if (TextUtils.isEmpty(this.j)) {
                xt();
            }
            if (TextUtils.isEmpty(this.j)) {
                return;
            }
            File file = new File(this.j, "tt_crash_count.properties");
            if (file.exists() && file.isFile() && file.canRead()) {
                Properties properties = new Properties();
                FileInputStream fileInputStream3 = new FileInputStream(file);
                try {
                    properties.load(fileInputStream3);
                    String property = properties.getProperty("crash_count", "0");
                    String property2 = properties.getProperty("crash_last_time", "0");
                    int iIntValue = Integer.valueOf(property).intValue();
                    long jLongValue = Long.valueOf(property2).longValue();
                    int i2 = 0;
                    if (System.currentTimeMillis() - jLongValue < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                        i = iIntValue + 1;
                        z = false;
                    } else {
                        i = 1;
                        z = true;
                    }
                    boolean z2 = i >= 3;
                    if (!z2) {
                        i2 = i;
                    }
                    com.bytedance.sdk.component.utils.vl.r("TTCrashHandler", "==" + i2 + ", " + z2 + ", " + z);
                    if (z2) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    } else {
                        properties.setProperty("crash_count", String.valueOf(i2));
                        if (z) {
                            properties.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                        }
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            properties.store(fileOutputStream, "tt_crash_info");
                            fileOutputStream2 = fileOutputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            com.bytedance.sdk.component.utils.vl.cw("TTCrashHandler", "crash count error", th);
                            if (fileInputStream != null) {
                            }
                            if (fileOutputStream == null) {
                            }
                        }
                    }
                    if (z2) {
                        cw();
                    }
                    fileOutputStream = fileOutputStream2;
                    fileInputStream2 = fileInputStream3;
                    if (fileInputStream2 != null) {
                    }
                    if (fileOutputStream == null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                }
            } else {
                Properties properties2 = new Properties();
                properties2.setProperty("crash_count", "1");
                properties2.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                fileOutputStream = new FileOutputStream(file);
                try {
                    properties2.store(fileOutputStream, "tt_crash_info");
                    com.bytedance.sdk.component.utils.vl.r("TTCrashHandler", "==first");
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    if (fileOutputStream == null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        com.bytedance.sdk.component.utils.vl.cw("TTCrashHandler", "crash count error", th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (fileOutputStream == null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }
}
