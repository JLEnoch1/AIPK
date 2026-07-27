package com.bytedance.pangle.up;

import android.app.Application;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.g;
import com.bytedance.sdk.openadsdk.api.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static File cw;
    private static File j;
    private static File xt;

    public static String ae(String str, int i) {
        return new File(j(str, "version-".concat(String.valueOf(i)), "apk", "temp")).getPath();
    }

    public static String cw() {
        Application appApplication = Zeus.getAppApplication();
        if (cw == null) {
            cw = new File(appApplication.getFilesDir(), ".pangle" + g.j);
        }
        return j(cw);
    }

    public static String g(String str, int i) {
        return j(str, "version-".concat(String.valueOf(i)), "secondary-dexes");
    }

    public static String j(File file) {
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public static String m(String str, int i) {
        return new File(j(str, "version-".concat(String.valueOf(i)), "apk")).getPath();
    }

    public static boolean oq(@NonNull String str, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(j());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("version-");
        sb.append(i);
        return new File(sb.toString()).exists();
    }

    public static File[] qv(String str, int i) {
        String strJ = j(str, "version-".concat(String.valueOf(i)), "dex");
        if (TextUtils.isEmpty(strJ)) {
            return null;
        }
        return new File(strJ).listFiles(new FileFilter() { // from class: com.bytedance.pangle.up.cw.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.isFile() && file.getName().endsWith(".dex");
            }
        });
    }

    public static String r() {
        Application appApplication = Zeus.getAppApplication();
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return null;
            }
            File externalFilesDir = appApplication.getExternalFilesDir(".pangle" + g.xt);
            if (externalFilesDir != null) {
                return j(externalFilesDir);
            }
            return null;
        } catch (Exception e) {
            m.j(e);
            return null;
        }
    }

    public static String tl(String str, int i) {
        return com.bytedance.pangle.util.g.ws() ? j(str, "version-".concat(String.valueOf(i)), "apk", "temp", "oat", com.bytedance.pangle.m.xt.j()) : j(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }

    private static void up() {
        if (j == null) {
            File file = new File(Zeus.getAppApplication().getFilesDir(), MediationConstant.ADN_PANGLE + g.cw);
            j = file;
            j(file);
        }
    }

    public static String vl(String str, int i) {
        return new File(j(str, "version-".concat(String.valueOf(i)), "config"), "config.json").getPath();
    }

    public static String xt() {
        Application appApplication = Zeus.getAppApplication();
        if (xt == null) {
            File downloadDir = GlobalParam.getInstance().getDownloadDir();
            if (downloadDir == null) {
                downloadDir = new File(appApplication.getFilesDir(), ".pangle" + g.xt);
            }
            xt = downloadDir;
        }
        return j(xt);
    }

    private static String j(String... strArr) {
        up();
        File file = j;
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    file = new File(file, str);
                }
            }
        }
        return j(file);
    }

    public static String up(String str, int i) {
        return new File(j(str, "version-".concat(String.valueOf(i)), "apk", "temp"), "base-1.apk").getPath();
    }

    public static String cw(String str, int i) {
        return com.bytedance.pangle.util.g.ws() ? j(str, "version-".concat(String.valueOf(i)), "apk", "oat", com.bytedance.pangle.m.xt.j()) : j(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }

    public static String r(String str, int i) {
        return j(str, "version-".concat(String.valueOf(i)), "lib");
    }

    public static String xt(String str, int i) {
        return new File(j(str, "version-".concat(String.valueOf(i)), "apk"), "base-1.apk").getPath();
    }

    public static String j() {
        up();
        return j.getPath();
    }

    public static String j(String str, int i) {
        up();
        File file = j;
        String[] strArr = {str, "version-".concat(String.valueOf(i))};
        for (int i2 = 0; i2 < 2; i2++) {
            String str2 = strArr[i2];
            if (!TextUtils.isEmpty(str2)) {
                file = new File(file, str2);
            }
        }
        if (file != null) {
            return file.getPath();
        }
        return null;
    }

    public static String j(String str) {
        return j(str);
    }

    public static String j(String str, int i, String str2) {
        return new File(j(str, "version-".concat(String.valueOf(i)), "dex"), str2).getPath();
    }
}
