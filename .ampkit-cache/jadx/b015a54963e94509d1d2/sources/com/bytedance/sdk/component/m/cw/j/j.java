package com.bytedance.sdk.component.m.cw.j;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.sdk.component.m.xt, Cloneable {
    private static volatile com.bytedance.sdk.component.m.xt ae;
    private int cw;
    private long j;
    private File m;
    private boolean r;
    private boolean up;
    private int xt;

    public j(int i, long j, File file) {
        this(i, 0, j, i != 0, j != 0, file);
    }

    public static com.bytedance.sdk.component.m.xt g() {
        return ae;
    }

    private static long oq() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    @Override // com.bytedance.sdk.component.m.xt
    @ATSMethod(8)
    public boolean ae() {
        return this.cw > 0;
    }

    @Override // com.bytedance.sdk.component.m.xt
    @ATSMethod(3)
    public boolean cw() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.m.xt
    @ATSMethod(1)
    public long j() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.m.xt
    @ATSMethod(6)
    public boolean m() {
        return true;
    }

    @Override // com.bytedance.sdk.component.m.xt
    @ATSMethod(4)
    public boolean r() {
        return this.up;
    }

    @Override // com.bytedance.sdk.component.m.xt
    @ATSMethod(7)
    public int tl() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.m.xt
    @ATSMethod(5)
    public File up() {
        return this.m;
    }

    @Override // com.bytedance.sdk.component.m.xt
    @ATSMethod(2)
    public int xt() {
        return this.xt;
    }

    public j(int i, int i2, long j, boolean z, boolean z2, File file) {
        this.j = j;
        this.xt = i;
        this.cw = i2;
        this.r = z;
        this.up = z2;
        this.m = file;
    }

    public static void j(Context context, com.bytedance.sdk.component.m.xt xtVar) {
        if (xtVar != null) {
            ae = xtVar;
        } else {
            ae = j(new File(com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context), "image"));
        }
    }

    public static com.bytedance.sdk.component.m.xt j(File file) {
        int iMin;
        long jMin;
        file.mkdirs();
        if (ae == null) {
            iMin = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, BmLocated.ALIGN_RIGHT_BOTTOM);
            jMin = Math.min(oq() / 16, 31457280L);
        } else {
            iMin = Math.min(ae.xt() / 2, BmLocated.ALIGN_RIGHT_BOTTOM);
            jMin = Math.min(ae.j() / 2, 31457280L);
        }
        return new j(Math.max(iMin, 5242880), Math.max(jMin, 10485760L), file);
    }
}
