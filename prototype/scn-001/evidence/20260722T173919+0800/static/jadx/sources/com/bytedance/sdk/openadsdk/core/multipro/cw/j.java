package com.bytedance.sdk.openadsdk.core.multipro.cw;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import anetwork.channel.util.RequestConstant;
import com.bytedance.sdk.openadsdk.core.multipro.up;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.wq.j.r;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes3.dex */
public class j implements r.j {
    private Context j;

    public static boolean cw(String str) {
        if (v.getContext() == null) {
            return false;
        }
        try {
            ContentResolver contentResolverUp = up();
            if (contentResolverUp != null) {
                return RequestConstant.TRUE.equals(contentResolverUp.getType(Uri.parse(m() + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private Context getContext() {
        Context context = this.j;
        return context == null ? v.getContext() : context;
    }

    public static boolean j(String str) {
        return j(str, "checkFrequency");
    }

    private static String m() {
        return up.xt + "/t_frequent/";
    }

    public static String r() {
        return r("maxAggRit");
    }

    private static ContentResolver up() {
        try {
            if (v.getContext() != null) {
                return v.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean xt(String str) {
        return j(str, "checkAggFrequency");
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public String getTableName() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public String getType(Uri uri) {
        String str = uri.getPath().split(HXBridgeUtil.SPLIT_MARK)[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ws.up.j().j(uri.getQueryParameter("rit")) ? RequestConstant.TRUE : RequestConstant.FALSE;
        }
        if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ws.up.j().r() ? RequestConstant.TRUE : RequestConstant.FALSE;
        }
        if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ws.up.j().up();
        }
        if ("checkAggFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ws.j.j().j(uri.getQueryParameter("rit")) ? RequestConstant.TRUE : RequestConstant.FALSE;
        }
        if ("isAggSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ws.j.j().r() ? RequestConstant.TRUE : RequestConstant.FALSE;
        }
        if ("maxAggRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ws.j.j().up();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public void init() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public void injectContext(Context context) {
        this.j = context;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public static boolean j(String str, String str2) {
        if (v.getContext() == null) {
            return false;
        }
        try {
            ContentResolver contentResolverUp = up();
            if (contentResolverUp != null) {
                return RequestConstant.TRUE.equals(contentResolverUp.getType(Uri.parse(m() + str2 + "?rit=" + String.valueOf(str))));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String r(String str) {
        if (v.getContext() == null) {
            return null;
        }
        try {
            ContentResolver contentResolverUp = up();
            if (contentResolverUp != null) {
                return contentResolverUp.getType(Uri.parse(m() + str));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean xt() {
        return cw("isAggSilent");
    }

    public static String cw() {
        return r("maxRit");
    }

    public static boolean j() {
        return cw("isSilent");
    }
}
