package com.bytedance.sdk.openadsdk.ats.j;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.bytedance.sdk.component.r.up;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes3.dex */
public class j implements up {
    @SuppressLint({"[ByDesign12.1]UsingRuntimeExec"})
    private String up(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        Process processExec;
        try {
            processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        vl.cw("SystemPropAdb", "Exception while closing InputStream", e);
                    }
                    try {
                        processExec.destroy();
                    } catch (Throwable unused) {
                    }
                    return line;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        vl.cw("SystemPropAdb", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                vl.cw("SystemPropAdb", "Exception while closing InputStream", e2);
                            }
                        }
                        if (processExec == null) {
                            return "";
                        }
                        try {
                            processExec.destroy();
                            return "";
                        } catch (Throwable unused2) {
                            return "";
                        }
                    } finally {
                    }
                }
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            processExec = null;
        }
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(3)
    public long cw(String str) {
        String strUp = up(str);
        if (TextUtils.isEmpty(strUp)) {
            return 0L;
        }
        try {
            return Long.parseLong(strUp);
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(1)
    public String j(String str) {
        return up(str);
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(5)
    public void j(String str, String str2) {
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(4)
    public boolean r(String str) {
        String strUp = up(str);
        if (TextUtils.isEmpty(strUp)) {
            return false;
        }
        try {
            return Boolean.parseBoolean(strUp);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(2)
    public int xt(String str) {
        String strUp = up(str);
        if (TextUtils.isEmpty(strUp)) {
            return 0;
        }
        try {
            return Integer.parseInt(strUp);
        } catch (Exception unused) {
            return 0;
        }
    }
}
