package com.bytedance.sdk.component.tl.xt.xt.xt;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.tl.j.g;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.tl.xt.cw;
import com.bytedance.sdk.component.tl.xt.j.j.r;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static cw j;
    private up cw;
    private g r;
    private String xt;

    private static String cw(up upVar) {
        return r.j(upVar) + "/ad_log_event/";
    }

    private up j() {
        if (this.cw == null) {
            this.cw = com.bytedance.sdk.component.tl.xt.j.cw(this.xt).cw();
        }
        return this.cw;
    }

    private g xt() {
        if (this.r == null) {
            this.r = com.bytedance.sdk.component.tl.xt.j.cw(this.xt).r();
        }
        return this.r;
    }

    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getType(Uri uri) {
        int i;
        com.bytedance.sdk.component.tl.j.xt xtVarR;
        j();
        g gVarXt = xt();
        if (gVarXt == null) {
            return null;
        }
        String str = uri.getPath().split(HXBridgeUtil.SPLIT_MARK)[2];
        str.hashCode();
        switch (str) {
            case "trackAdFailed":
                com.bytedance.sdk.component.tl.xt.m.j.j(j()).j(uri.getQueryParameter("did"));
                return null;
            case "adLogStart":
                j();
                gVarXt.j();
                return null;
            case "adLogStop":
                j();
                return null;
            case "adLogDispatch":
                j();
                String queryParameter = uri.getQueryParameter(NotificationCompat.CATEGORY_EVENT);
                if (!TextUtils.isEmpty(queryParameter) && (xtVarR = com.bytedance.sdk.component.tl.xt.r.j.j.r(com.bytedance.sdk.component.tl.xt.j.j.cw.xt(queryParameter))) != null) {
                    xt().j(xtVarR);
                }
                return null;
            case "trackAdUrl":
                j();
                try {
                    String queryParameter2 = uri.getQueryParameter("did");
                    boolean zBooleanValue = Boolean.valueOf(uri.getQueryParameter("replace")).booleanValue();
                    String[] strArrSplit = com.bytedance.sdk.component.tl.xt.j.j.cw.xt(uri.getQueryParameter("track")).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strArrSplit) {
                            String strXt = com.bytedance.sdk.component.tl.xt.j.j.cw.xt(str2);
                            if (!TextUtils.isEmpty(strXt)) {
                                arrayList.add(strXt);
                            }
                        }
                        com.bytedance.sdk.component.tl.xt.m.j.j(j()).j(queryParameter2, arrayList, zBooleanValue, null, new JSONObject());
                    }
                    break;
                } catch (Throwable unused) {
                }
                return null;
            default:
                return null;
        }
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public static cw j(up upVar) {
        try {
            if (j == null) {
                j = upVar.r().qv();
            }
        } catch (Exception unused) {
        }
        return j;
    }

    public static void xt(up upVar) {
        if (upVar == null) {
            return;
        }
        try {
            cw cwVarJ = j(upVar);
            if (cwVarJ != null) {
                cwVarJ.getType(Uri.parse(cw(upVar) + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (xtVar == null || upVar == null) {
            return;
        }
        try {
            cw cwVarJ = j(upVar);
            if (cwVarJ != null) {
                cwVarJ.getType(Uri.parse(cw(upVar) + "adLogDispatch?event=" + com.bytedance.sdk.component.tl.xt.j.j.cw.j(xtVar.m())));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("dispatch event Throwable:" + th.toString(), upVar);
        }
    }

    public static void j(String str, List<String> list, boolean z, up upVar) {
        if (list == null || list.isEmpty() || upVar == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.bytedance.sdk.component.tl.xt.j.j.cw.j(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(com.bytedance.sdk.component.tl.xt.j.j.cw.j(sb.toString())) + "&replace=" + String.valueOf(z);
            cw cwVarJ = j(upVar);
            if (cwVarJ != null) {
                cwVarJ.getType(Uri.parse(cw(upVar) + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(String str, up upVar) {
        if (TextUtils.isEmpty(str) || upVar == null) {
            return;
        }
        try {
            cw cwVarJ = j(upVar);
            if (cwVarJ != null) {
                cwVarJ.getType(Uri.parse(cw(upVar) + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }
}
