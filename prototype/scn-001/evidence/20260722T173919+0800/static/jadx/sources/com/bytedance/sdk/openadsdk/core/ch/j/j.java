package com.bytedance.sdk.openadsdk.core.ch.j;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.bytedance.sdk.component.g.xt.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.ch.xt;
import com.bytedance.sdk.openadsdk.core.cw.r;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.v.up;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.bt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements xt {
    private static volatile j j;
    private static final FileFilter xt = new FileFilter() { // from class: com.bytedance.sdk.openadsdk.core.ch.j.j.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith(bt.w)) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };

    public static int cw() {
        int iIntValue = -1;
        for (int i = 0; i < r(); i++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i2 = 0;
                        while (Character.isDigit(bArr[i2]) && i2 < 128) {
                            i2++;
                        }
                        Integer numValueOf = Integer.valueOf(Integer.parseInt(new String(bArr, 0, i2)));
                        if (numValueOf.intValue() > iIntValue) {
                            iIntValue = numValueOf.intValue();
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                    fileInputStream.close();
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (iIntValue == -1) {
            FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
            try {
                int iJ = j("cpu MHz", fileInputStream2) * 1000;
                if (iJ > iIntValue) {
                    iIntValue = iJ;
                }
                fileInputStream2.close();
            } catch (Throwable th2) {
                fileInputStream2.close();
                throw th2;
            }
        }
        return iIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int g() {
        /*
            r5 = this;
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.v.getContext()
            int r0 = xt(r0)
            int r1 = oq()
            r2 = 2
            if (r0 == 0) goto L23
            r3 = 1
            if (r0 == r3) goto L23
            if (r1 != 0) goto L15
            goto L23
        L15:
            if (r0 != r2) goto L19
            if (r1 > 0) goto L1f
        L19:
            if (r0 <= r2) goto L21
            if (r1 <= r3) goto L1f
            r2 = 0
            goto L23
        L1f:
            r2 = 1
            goto L23
        L21:
            r2 = -1000(0xfffffffffffffc18, float:NaN)
        L23:
            java.lang.String r3 = "ram_level"
            java.lang.String r4 = java.lang.String.valueOf(r0)
            r5.j(r3, r4)
            java.lang.String r3 = "cpu_level"
            java.lang.String r4 = java.lang.String.valueOf(r1)
            r5.j(r3, r4)
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "update_time"
            r5.j(r4, r3)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r4 = "ram"
            r3.put(r4, r0)     // Catch: org.json.JSONException -> L57
            java.lang.String r0 = "cpu"
            r3.put(r0, r1)     // Catch: org.json.JSONException -> L57
            java.lang.String r0 = "level"
            r3.put(r0, r2)     // Catch: org.json.JSONException -> L57
            goto L5b
        L57:
            r0 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r0)
        L5b:
            com.bytedance.sdk.openadsdk.core.kt.ws r0 = com.bytedance.sdk.openadsdk.core.kt.ws.j()
            r0.cw(r3)
            r5.j(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ch.j.j.g():int");
    }

    @TargetApi(16)
    public static long j(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    private static int oq() {
        int iCw = cw() / 1000;
        if (iCw <= 1600) {
            return 0;
        }
        if (iCw <= 2000) {
            return 1;
        }
        return iCw <= 2500 ? 2 : 3;
    }

    public static int r() {
        try {
            int iXt = xt("/sys/devices/system/cpu/possible");
            if (iXt == -1) {
                iXt = xt("/sys/devices/system/cpu/present");
            }
            return iXt == -1 ? new File("/sys/devices/system/cpu/").listFiles(xt).length : iXt;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    private void tl() {
        try {
            cw cwVarCw = up.j().xt().cw();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("os", "android");
            jSONObject.put("device_model", Build.MODEL);
            cwVarCw.j(Uri.parse(uf.tl("/api/ad/union/sdk/device_score")).buildUpon().appendQueryParameter("is_bidding", "1").appendQueryParameter("extra", com.bytedance.sdk.component.utils.j.xt(jSONObject.toString())).toString());
            com.bytedance.sdk.component.g.xt xtVarJ = cwVarCw.j();
            if (xtVarJ == null || !xtVarJ.tl()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(xtVarJ.r());
            if (jSONObject2.optInt("code") != 200) {
                j("bytebench_value", "-1.0");
                return;
            }
            double dOptDouble = jSONObject2.optDouble("score");
            j("bytebench_update_time", String.valueOf(System.currentTimeMillis()));
            j("bytebench_value", String.valueOf(dOptDouble));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("score", dOptDouble);
            ws.j().r(jSONObject3);
        } catch (Exception e) {
            vl.j(e);
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("score", -1);
                ws.j().r(jSONObject4);
            } catch (JSONException e2) {
                vl.j(e2);
            }
        }
    }

    public static j xt() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    public boolean ae() {
        String strJ = j("bytebench_update_time");
        return strJ.isEmpty() || System.currentTimeMillis() - Long.parseLong(strJ) >= 15552000000L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public String j() {
        return "DeviceRate";
    }

    public boolean m() {
        String strJ = j("update_time");
        return strJ.isEmpty() || System.currentTimeMillis() - Long.parseLong(strJ) >= 15552000000L;
    }

    public void up() {
        if (v.xt().sh() && m()) {
            g();
        }
        if (v.xt().cb() && ae()) {
            tl();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0034, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int j(java.lang.String r6, java.io.FileInputStream r7) {
        /*
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]
            int r7 = r7.read(r0)     // Catch: java.lang.NumberFormatException -> L37 java.io.IOException -> L39
            r1 = 0
        L9:
            if (r1 >= r7) goto L3d
            r2 = r0[r1]     // Catch: java.lang.NumberFormatException -> L37 java.io.IOException -> L39
            r3 = 10
            if (r2 == r3) goto L13
            if (r1 != 0) goto L34
        L13:
            if (r2 != r3) goto L17
            int r1 = r1 + 1
        L17:
            r2 = r1
        L18:
            if (r2 >= r7) goto L34
            int r3 = r2 - r1
            r4 = r0[r2]     // Catch: java.lang.NumberFormatException -> L37 java.io.IOException -> L39
            char r5 = r6.charAt(r3)     // Catch: java.lang.NumberFormatException -> L37 java.io.IOException -> L39
            if (r4 != r5) goto L34
            int r4 = r6.length()     // Catch: java.lang.NumberFormatException -> L37 java.io.IOException -> L39
            int r4 = r4 + (-1)
            if (r3 != r4) goto L31
            int r6 = j(r0, r2)     // Catch: java.lang.NumberFormatException -> L37 java.io.IOException -> L39
            return r6
        L31:
            int r2 = r2 + 1
            goto L18
        L34:
            int r1 = r1 + 1
            goto L9
        L37:
            r6 = move-exception
            goto L3a
        L39:
            r6 = move-exception
        L3a:
            com.bytedance.sdk.component.utils.vl.j(r6)
        L3d:
            r6 = -1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ch.j.j.j(java.lang.String, java.io.FileInputStream):int");
    }

    private static int xt(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                int iCw = cw(line);
                fileInputStream.close();
                return iCw;
            } finally {
            }
        } catch (IOException unused) {
            return -1;
        }
    }

    private static int j(byte[] bArr, int i) {
        byte b2;
        while (i < bArr.length && (b2 = bArr[i]) != 10) {
            if (Character.isDigit(b2)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    private static int xt(Context context) {
        long j2 = j(context) / 1048576;
        if (j2 <= 2000) {
            return 0;
        }
        if (j2 <= SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL) {
            return 1;
        }
        if (j2 <= 4000) {
            return 2;
        }
        return j2 <= 6000 ? 3 : 4;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public String j(String str) {
        return com.bytedance.sdk.openadsdk.ats.cw.xt(j()).xt(str, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public void j(String str, String str2) {
        com.bytedance.sdk.openadsdk.ats.cw.xt(j()).j(str, str2);
    }

    private static int cw(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    private void j(int i) {
        j("device_level", String.valueOf(i));
        r.j().tl(i);
    }
}
