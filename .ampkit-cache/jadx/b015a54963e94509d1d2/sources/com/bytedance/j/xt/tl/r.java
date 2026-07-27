package com.bytedance.j.xt.tl;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static com.bytedance.j.xt.cw.cw cw(String str) {
        try {
            JSONObject jSONObject = new JSONObject(xt(str));
            com.bytedance.j.xt.cw.cw cwVar = new com.bytedance.j.xt.cw.cw();
            cwVar.j(jSONObject.optString("url"));
            cwVar.j(jSONObject.optJSONObject(AgooConstants.MESSAGE_BODY));
            cwVar.xt(jSONObject.optString("dump_file"));
            cwVar.j(jSONObject.optBoolean("encrypt", false));
            return cwVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(@NonNull File file, @NonNull String str, boolean z) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file, z);
            try {
                fileOutputStream2.write(str.getBytes());
                fileOutputStream2.flush();
                m.j(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                m.j(fileOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String xt(String str) throws IOException {
        return j(str, null);
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.delete();
    }

    public static boolean j(File file) {
        return file.exists() && file.delete();
    }

    public static String j(String str, String str2) throws Throwable {
        BufferedReader bufferedReader = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        sb.append(line);
                        if (str2 != null) {
                            sb.append(str2);
                        }
                    } else {
                        m.j(bufferedReader2);
                        return sb.toString();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    m.j(bufferedReader);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String j(File file, String str, String str2, JSONObject jSONObject, boolean z) {
        return j(file, str, str2, jSONObject, null, z);
    }

    public static String j(File file, String str, String str2, JSONObject jSONObject, String str3, boolean z) throws Throwable {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", str2);
            jSONObject2.put(AgooConstants.MESSAGE_BODY, jSONObject);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject2.put("dump_file", str3);
            jSONObject2.put("encrypt", z);
            j(file2, jSONObject2.toString(), false);
        } catch (IOException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
        return file2.getAbsolutePath();
    }

    public static void j(Context context, String str, String str2) throws Throwable {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            sb.append(" ");
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            sb.append(" ");
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
            sb.append("\n");
            j(tl.xt(context), sb.toString(), true);
        } catch (IOException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }
}
