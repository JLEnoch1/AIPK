package com.bytedance.j.xt.j;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.oq;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    static volatile boolean j = true;
    private final SharedPreferences ae;
    private r cw;
    private volatile boolean m = false;
    private final Context r;
    private volatile long up;
    private j xt;

    public cw(Context context) {
        if (context == null || !(context instanceof Application)) {
            throw new IllegalArgumentException("context must not be null or not application");
        }
        this.r = context;
        SharedPreferences sharedPreferencesXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context, "anr_monitor_table", 0);
        this.ae = sharedPreferencesXt;
        this.up = sharedPreferencesXt.getLong("trace_anr_happen_time", 0L);
    }

    public void j() {
        if (this.m) {
            return;
        }
        this.cw = new r(this);
        this.m = true;
    }

    boolean j(int i, String str, int i2) {
        JSONObject jSONObjectJ;
        JSONObject jSONObjectJ2;
        try {
            jSONObjectJ = up.j(j);
        } catch (Throwable th) {
            vl.j(th);
            jSONObjectJ = null;
        }
        String strJ = up.j(this.r, i2);
        if (TextUtils.isEmpty(strJ)) {
            return false;
        }
        try {
            com.bytedance.j.xt.m mVarR = tl.xt().r();
            if (mVarR != null) {
                if (mVarR.j()) {
                    if (i == 200 && (jSONObjectJ2 = j(str, Process.myPid(), this.r.getPackageName())) != null && jSONObjectJ2.length() > 0) {
                        jSONObjectJ = jSONObjectJ2;
                    }
                    if (jSONObjectJ != null && jSONObjectJ.length() > 0) {
                        try {
                            jSONObjectJ.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Process.myPid());
                            jSONObjectJ.put("package", this.r.getPackageName());
                            jSONObjectJ.put("is_remote_process", 0);
                            com.bytedance.j.xt.cw.j jVar = new com.bytedance.j.xt.cw.j(new JSONObject());
                            jVar.j("data", jSONObjectJ.toString());
                            jVar.j("is_anr", (Object) 1);
                            jVar.j("timestamp", Long.valueOf(System.currentTimeMillis()));
                            jVar.j("event_type", "anr");
                            jVar.j("anr_time", Long.valueOf(System.currentTimeMillis()));
                            jVar.j("crash_time", Long.valueOf(System.currentTimeMillis()));
                            jVar.j("anr_info", strJ);
                            com.bytedance.j.xt.up.j.up upVarJ = com.bytedance.j.xt.up.j.up.j();
                            com.bytedance.j.xt.cw cwVar = com.bytedance.j.xt.cw.ANR;
                            com.bytedance.j.xt.cw.j jVarJ = upVarJ.j(cwVar, jVar);
                            com.bytedance.j.xt.tl.r.j(this.r, cwVar.j(), (String) null);
                            com.bytedance.j.xt.ae.j.j().xt(jVarJ.j());
                            j(strJ);
                        } catch (Throwable th2) {
                            oq.xt(th2);
                        }
                    }
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void j(String str) {
        Iterator<Object> it = tl.xt().cw().iterator();
        while (it.hasNext()) {
            it.next();
            com.bytedance.j.xt.cw cwVar = com.bytedance.j.xt.cw.LAUNCH;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    public JSONObject j(String str, int i, String str2) throws Throwable {
        BufferedReader bufferedReader;
        int i2;
        ?? r3 = 0;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (file.exists()) {
            ?? CanRead = file.canRead();
            try {
                if (CanRead != 0) {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(file));
                        try {
                            Pattern patternCompile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                            Pattern patternCompile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                            Pattern patternCompile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                            Pattern patternCompile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                            boolean z = false;
                            Object[] objArrJ = j(bufferedReader, patternCompile);
                            if (objArrJ == null) {
                                com.bytedance.j.xt.tl.m.j(bufferedReader);
                                return null;
                            }
                            long j2 = Long.parseLong(objArrJ[1].toString().split("\\s")[2]);
                            long time = simpleDateFormat.parse(objArrJ[1].toString().split("\\s")[4] + " " + objArrJ[1].toString().split("\\s")[5]).getTime();
                            Object[] objArrJ2 = j(bufferedReader, patternCompile3);
                            if (objArrJ2 == null) {
                                com.bytedance.j.xt.tl.m.j(bufferedReader);
                                return null;
                            }
                            String str3 = objArrJ2[1].toString().split("\\s")[2];
                            if (j2 == i && str3.equalsIgnoreCase(str2)) {
                                if (this.up != 0 && Math.abs(this.up - time) < 20000) {
                                    com.bytedance.j.xt.tl.m.j(bufferedReader);
                                    return null;
                                }
                                this.up = time;
                                SharedPreferences sharedPreferences = this.ae;
                                if (sharedPreferences != null) {
                                    sharedPreferences.edit().putLong("trace_anr_happen_time", this.up).apply();
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("anrTime", time);
                                while (true) {
                                    Object[] objArrJ3 = j(bufferedReader, patternCompile2, patternCompile4);
                                    if (objArrJ3 != null && objArrJ3[0] == patternCompile4) {
                                        Matcher matcher = Pattern.compile("\".+\"").matcher(objArrJ3[1].toString());
                                        String strSubstring = matcher.find() ? matcher.group().substring(1, matcher.group().length() - 1) : "";
                                        Matcher matcher2 = Pattern.compile("tid=\\d+").matcher(objArrJ3[1].toString());
                                        if (matcher2.find()) {
                                            String strGroup = matcher2.group();
                                            i2 = Integer.parseInt(strGroup.substring(strGroup.indexOf(ContainerUtils.KEY_VALUE_DELIMITER) + 1));
                                        } else {
                                            i2 = -1;
                                        }
                                        String strJ = j(bufferedReader);
                                        if (i2 != -1 && !TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strJ) && strSubstring.equalsIgnoreCase("main")) {
                                            jSONObject.put("mainStackFromTrace", strJ);
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                if (!z) {
                                    com.bytedance.j.xt.tl.m.j(bufferedReader);
                                    return null;
                                }
                                jSONObject.put("thread_number", 1);
                                com.bytedance.j.xt.tl.m.j(bufferedReader);
                                return jSONObject;
                            }
                            com.bytedance.j.xt.tl.m.j(bufferedReader);
                            return null;
                        } catch (Exception e) {
                            e = e;
                            vl.j(e);
                            com.bytedance.j.xt.tl.m.j(bufferedReader);
                            return null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                        com.bytedance.j.xt.tl.m.j(r3);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r3 = CanRead;
            }
        }
        return null;
    }

    private Object[] j(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        if (bufferedReader != null && patternArr != null && patternArr.length > 0) {
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    for (Pattern pattern : patternArr) {
                        if (pattern.matcher(line).matches()) {
                            return new Object[]{pattern, line};
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    private String j(BufferedReader bufferedReader) throws IOException {
        if (bufferedReader == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || line.trim().length() <= 0) {
                break;
            }
            sb.append(line);
            sb.append("\n");
        }
        return sb.toString();
    }
}
