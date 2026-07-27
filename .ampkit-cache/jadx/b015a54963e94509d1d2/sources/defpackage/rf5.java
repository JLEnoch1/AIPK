package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import java.io.File;
import org.json.JSONObject;
import xyz.adscope.common.v2.CommonConstants;

/* JADX INFO: loaded from: classes5.dex */
public class rf5 {
    public static ea5 a(Context context, String str, JSONObject jSONObject, cw cwVar) {
        if (cwVar == null || context == null || jSONObject == null) {
            return null;
        }
        String strQv = cwVar.qv();
        if (TextUtils.isEmpty(strQv) || TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(strQv);
        j jVarJ = j.j(cwVar);
        if (str.equals("v1")) {
            return new fe5(context, jVarJ, cwVar.ws());
        }
        if (str.equals(CommonConstants.COMMON_PACKAGE_VERSION)) {
            return new ef5(context, jVarJ, file.getAbsolutePath());
        }
        if (str.equals("v3")) {
            return new nj5(context, jVarJ, file.getAbsolutePath());
        }
        if (str.equals("o1")) {
            return new uq4(context, jVarJ, file.getAbsolutePath());
        }
        if (str.equals("o2")) {
            return new kh5(context, jVarJ, file.getAbsolutePath());
        }
        if (str.equals("o3")) {
            String strWs = cwVar.ws("file_content_uri");
            if (TextUtils.isEmpty(strWs)) {
                return null;
            }
            return new h65(context, jVarJ, file.getAbsolutePath(), strWs, cwVar.tl());
        }
        if (str.equals("custom")) {
            return new hz4(context, jVarJ, file.getAbsolutePath(), jSONObject);
        }
        if (!str.equals("vbi")) {
            return null;
        }
        return new za5(context, jVarJ, wy4.n(cwVar.ae(), ae.xt(context).vl(cwVar.ae()), context, a.L().P(), new File(cwVar.qv() + File.separator + cwVar.tl())).toString());
    }

    public static boolean b(Context context, String str, JSONObject jSONObject, j jVar) {
        if (context != null && str != null) {
            String strL = wy4.L();
            if (!TextUtils.isEmpty(strL) && !TextUtils.isEmpty(str)) {
                ea5 fe5Var = (oi5.p() && str.equals("v1")) ? new fe5(context, jVar, strL) : (oi5.p() && str.equals(CommonConstants.COMMON_PACKAGE_VERSION)) ? new ef5(context, jVar, strL) : (oi5.p() && str.equals("v3")) ? new nj5(context, jVar, strL) : (oi5.r() && str.equals("o1")) ? new uq4(context, jVar, strL) : (oi5.r() && str.equals("o2")) ? new kh5(context, jVar, strL) : (oi5.r() && str.equals("o3")) ? new h65(context, jVar, strL, strL, strL) : (oi5.p() && str.equals("custom")) ? new hz4(context, jVar, strL, jSONObject) : (oi5.p() && str.equals("vbi")) ? new za5(context, jVar, strL) : null;
                if (fe5Var != null && fe5Var.a()) {
                    return true;
                }
            }
        }
        return false;
    }
}
