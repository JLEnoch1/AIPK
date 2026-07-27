package com.bytedance.sdk.component.tl.xt.xt.xt;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.tl.j.ae;
import com.bytedance.sdk.component.tl.j.g;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.tl.xt.cw.cw;
import com.bytedance.sdk.component.tl.xt.j.j.r;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private up cw;
    private String j;
    private g r;
    private Context xt;

    public j(String str) {
        this.j = str;
        ae aeVarCw = com.bytedance.sdk.component.tl.xt.j.cw(str);
        this.cw = aeVarCw.cw();
        this.r = aeVarCw.r();
    }

    private g cw() {
        if (this.r == null) {
            this.r = com.bytedance.sdk.component.tl.xt.j.cw(this.j).r();
        }
        return this.r;
    }

    public static void j(up upVar) {
        if (upVar == null) {
            return;
        }
        try {
            ContentResolver contentResolverXt = xt(upVar);
            if (contentResolverXt != null) {
                contentResolverXt.getType(Uri.parse(cw(upVar) + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    private up xt() {
        if (this.cw == null) {
            this.cw = com.bytedance.sdk.component.tl.xt.j.cw(this.j).cw();
        }
        return this.cw;
    }

    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getType(Uri uri) {
        int i;
        JSONObject jSONObject;
        xt();
        g gVarCw = cw();
        if (gVarCw == null) {
            cw.r("getType center is null", xt());
            return null;
        }
        String str = uri.getPath().split(HXBridgeUtil.SPLIT_MARK)[2];
        str.hashCode();
        switch (str) {
            case "trackAdFailed":
                com.bytedance.sdk.component.tl.xt.m.j.j(xt()).j(uri.getQueryParameter("did"));
                return null;
            case "adLogStart":
                xt();
                gVarCw.j();
                return null;
            case "adLogStop":
                xt();
                return null;
            case "adLogDispatch":
                xt();
                com.bytedance.sdk.component.tl.j.xt xtVarR = com.bytedance.sdk.component.tl.xt.r.j.j.r(com.bytedance.sdk.component.tl.xt.j.j.cw.xt(uri.getQueryParameter(NotificationCompat.CATEGORY_EVENT)));
                if (xtVarR != null) {
                    gVarCw.j(xtVarR);
                }
                return null;
            case "trackAdUrl":
                try {
                    String queryParameter = uri.getQueryParameter("did");
                    boolean zBooleanValue = Boolean.valueOf(uri.getQueryParameter("replace")).booleanValue();
                    String queryParameter2 = uri.getQueryParameter("track");
                    try {
                        jSONObject = new JSONObject(com.bytedance.sdk.component.tl.xt.j.j.cw.xt(uri.getQueryParameter("extraMate")));
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    String[] strArrSplit = com.bytedance.sdk.component.tl.xt.j.j.cw.xt(queryParameter2).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strArrSplit) {
                            String strXt = com.bytedance.sdk.component.tl.xt.j.j.cw.xt(str2);
                            if (!TextUtils.isEmpty(strXt)) {
                                arrayList.add(strXt);
                            }
                        }
                        com.bytedance.sdk.component.tl.xt.m.j.j(xt()).j(queryParameter, arrayList, zBooleanValue, null, jSONObject);
                    }
                    break;
                } catch (Throwable unused2) {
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

    private static String cw(up upVar) {
        String strJ = r.j(upVar);
        StringBuilder sb = new StringBuilder();
        sb.append(strJ);
        sb.append(HXBridgeUtil.SPLIT_MARK);
        sb.append("csj_mediation".equals(upVar.up()) ? "gromore_ad_log_event" : "ad_log_event");
        sb.append(HXBridgeUtil.SPLIT_MARK);
        return sb.toString();
    }

    public static void j(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (xtVar == null) {
            return;
        }
        try {
            ContentResolver contentResolverXt = xt(upVar);
            if (contentResolverXt != null) {
                contentResolverXt.getType(Uri.parse(cw(upVar) + "adLogDispatch?event=" + com.bytedance.sdk.component.tl.xt.j.j.cw.j(xtVar.m())));
            }
        } catch (Throwable th) {
            cw.cw("dispatch event Throwable:" + th.toString(), upVar);
        }
    }

    private static ContentResolver xt(up upVar) {
        try {
            if (upVar.getContext() != null) {
                return upVar.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(String str, List<String> list, boolean z, up upVar, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.bytedance.sdk.component.tl.xt.j.j.cw.j(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            String strJ = com.bytedance.sdk.component.tl.xt.j.j.cw.j(sb.toString());
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(strJ) + "&replace=" + String.valueOf(z) + "&extraMate=" + com.bytedance.sdk.component.tl.xt.j.j.cw.j(jSONObject.toString());
            ContentResolver contentResolverXt = xt(upVar);
            if (contentResolverXt != null) {
                contentResolverXt.getType(Uri.parse(cw(upVar) + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(String str, up upVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverXt = xt(upVar);
            if (contentResolverXt != null) {
                contentResolverXt.getType(Uri.parse(cw(upVar) + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }

    public void j(Context context) {
        this.xt = context;
    }

    public String j() {
        return "csj_mediation".equals(this.j) ? "gromore_ad_log_event" : "ad_log_event";
    }
}
