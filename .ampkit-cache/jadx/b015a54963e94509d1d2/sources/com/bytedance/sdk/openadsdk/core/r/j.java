package com.bytedance.sdk.openadsdk.core.r;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static AtomicBoolean j;

    public static boolean ae() {
        return com.bytedance.sdk.openadsdk.core.cw.cw.j().g();
    }

    public static boolean cw() {
        boolean z = h.j;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean j() {
        boolean z;
        try {
            AtomicBoolean atomicBoolean = j;
            if (atomicBoolean != null) {
                return atomicBoolean.get();
            }
            File file = new File(com.bytedance.sdk.openadsdk.api.plugin.xt.j(v.getContext()).getParent(), "/pangle_p/com.byted.pangle");
            file.getAbsolutePath();
            if (file.exists()) {
                final StringBuilder sb = new StringBuilder("^version-(\\d+)$");
                file.listFiles();
                File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.core.r.j.1
                    @Override // java.io.FileFilter
                    public boolean accept(File file2) {
                        if (file2 == null) {
                            return false;
                        }
                        try {
                            int i = h.xt;
                            Matcher matcher = Pattern.compile(sb.toString()).matcher(file2.getName());
                            String strGroup = matcher.find() ? matcher.group() : "";
                            return (TextUtils.isEmpty(strGroup) ? 0 : Integer.parseInt(strGroup.substring(8))) > i;
                        } catch (Exception e) {
                            vl.j(e);
                            return file2.getName().matches(sb.toString());
                        }
                    }
                });
                z = (fileArrListFiles == null || fileArrListFiles.length == 0) ? false : true;
            }
            j(z);
            return z;
        } catch (Throwable th) {
            vl.j(th);
            return false;
        }
    }

    public static boolean m() {
        return up() && oq.i().la();
    }

    public static int r() {
        return h.j ? 1 : 0;
    }

    public static boolean tl() {
        return !oq.i().vl() && oq.i().ae();
    }

    public static boolean up() {
        return h.j;
    }

    public static boolean xt() {
        return up() && !com.bytedance.sdk.openadsdk.core.cw.cw.j().tl() && j();
    }

    public static void j(boolean z) {
        if (j == null) {
            j = new AtomicBoolean();
        }
        j.set(z);
        oq.i().av();
    }
}
