package com.bytedance.adsdk.lottie.cw;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.lottie.vl;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class tl {
    private final ae j;
    private final m xt;

    public tl(ae aeVar, m mVar) {
        this.j = aeVar;
        this.xt = mVar;
    }

    @WorkerThread
    private vl<com.bytedance.adsdk.lottie.m> cw(Context context, String str, String str2) {
        com.bytedance.adsdk.lottie.up.up.j("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                r rVarJ = this.xt.j(str);
                if (!rVarJ.j()) {
                    vl<com.bytedance.adsdk.lottie.m> vlVar = new vl<>(new IllegalArgumentException(rVarJ.r()));
                    try {
                        rVarJ.close();
                    } catch (IOException e) {
                        com.bytedance.adsdk.lottie.up.up.j("LottieFetchResult close failed ", e);
                    }
                    return vlVar;
                }
                vl<com.bytedance.adsdk.lottie.m> vlVarJ = j(context, str, rVarJ.xt(), rVarJ.cw(), str2);
                StringBuilder sb = new StringBuilder("Completed fetch from network. Success: ");
                sb.append(vlVarJ.j() != null);
                com.bytedance.adsdk.lottie.up.up.j(sb.toString());
                try {
                    rVarJ.close();
                } catch (IOException e2) {
                    com.bytedance.adsdk.lottie.up.up.j("LottieFetchResult close failed ", e2);
                }
                return vlVarJ;
            } catch (Exception e3) {
                vl<com.bytedance.adsdk.lottie.m> vlVar2 = new vl<>(e3);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        com.bytedance.adsdk.lottie.up.up.j("LottieFetchResult close failed ", e4);
                    }
                }
                return vlVar2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    com.bytedance.adsdk.lottie.up.up.j("LottieFetchResult close failed ", e5);
                }
            }
            throw th;
        }
    }

    @WorkerThread
    private com.bytedance.adsdk.lottie.m xt(Context context, String str, String str2) {
        ae aeVar;
        Pair<cw, InputStream> pairJ;
        if (str2 == null || (aeVar = this.j) == null || (pairJ = aeVar.j(str)) == null) {
            return null;
        }
        cw cwVar = (cw) pairJ.first;
        InputStream inputStream = (InputStream) pairJ.second;
        vl<com.bytedance.adsdk.lottie.m> vlVarJ = cwVar == cw.ZIP ? com.bytedance.adsdk.lottie.ae.j(context, new ZipInputStream(inputStream), str2) : com.bytedance.adsdk.lottie.ae.xt(inputStream, str2);
        if (vlVarJ.j() != null) {
            return vlVarJ.j();
        }
        return null;
    }

    @WorkerThread
    public vl<com.bytedance.adsdk.lottie.m> j(Context context, String str, String str2) {
        com.bytedance.adsdk.lottie.m mVarXt = xt(context, str, str2);
        if (mVarXt != null) {
            return new vl<>(mVarXt);
        }
        com.bytedance.adsdk.lottie.up.up.j("Animation for " + str + " not found in cache. Fetching from network.");
        return cw(context, str, str2);
    }

    private vl<com.bytedance.adsdk.lottie.m> j(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        vl<com.bytedance.adsdk.lottie.m> vlVarJ;
        cw cwVar;
        ae aeVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (!str2.contains("application/zip") && !str2.contains("application/x-zip") && !str2.contains("application/x-zip-compressed") && !str.split("\\?")[0].endsWith(".lottie")) {
            com.bytedance.adsdk.lottie.up.up.j("Received json response.");
            cwVar = cw.JSON;
            vlVarJ = j(str, inputStream, str3);
        } else {
            com.bytedance.adsdk.lottie.up.up.j("Handling zip response.");
            cw cwVar2 = cw.ZIP;
            vlVarJ = j(context, str, inputStream, str3);
            cwVar = cwVar2;
        }
        if (str3 != null && vlVarJ.j() != null && (aeVar = this.j) != null) {
            aeVar.j(str, cwVar);
        }
        return vlVarJ;
    }

    private vl<com.bytedance.adsdk.lottie.m> j(Context context, String str, InputStream inputStream, String str2) throws IOException {
        ae aeVar;
        if (str2 != null && (aeVar = this.j) != null) {
            return com.bytedance.adsdk.lottie.ae.j(context, new ZipInputStream(new FileInputStream(aeVar.j(str, inputStream, cw.ZIP))), str);
        }
        return com.bytedance.adsdk.lottie.ae.j(context, new ZipInputStream(inputStream), (String) null);
    }

    private vl<com.bytedance.adsdk.lottie.m> j(String str, InputStream inputStream, String str2) throws IOException {
        ae aeVar;
        if (str2 != null && (aeVar = this.j) != null) {
            return com.bytedance.adsdk.lottie.ae.xt(new FileInputStream(aeVar.j(str, inputStream, cw.JSON).getAbsolutePath()), str);
        }
        return com.bytedance.adsdk.lottie.ae.xt(inputStream, (String) null);
    }
}
