package com.bytedance.sdk.openadsdk.core.multipro.j;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.ae;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.wq.j.r;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements r.j {
    private Context j;

    private Context getContext() {
        Context context = this.j;
        return context == null ? v.getContext() : context;
    }

    private boolean j(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public int delete(Uri uri, String str, String[] strArr) {
        String[] strArrSplit;
        if (!j(uri) && (strArrSplit = uri.getPath().split(HXBridgeUtil.SPLIT_MARK)) != null && strArrSplit.length >= 4) {
            String str2 = strArrSplit[2];
            String str3 = strArrSplit[3];
            if ("ttopensdk.db".equals(str2)) {
                return ae.j(getContext()).j().delete(str3, str, strArr);
            }
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public String getTableName() {
        return "t_db";
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public String getType(Uri uri) {
        String[] strArrSplit;
        if (!j(uri) && (strArrSplit = uri.getPath().split(HXBridgeUtil.SPLIT_MARK)) != null && strArrSplit.length >= 5) {
            String str = strArrSplit[2];
            String str2 = strArrSplit[4];
            if ("ttopensdk.db".equals(str)) {
                if ("execSQL".equals(str2)) {
                    String queryParameter = uri.getQueryParameter("sql");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        ae.j(getContext()).j().j(Uri.decode(queryParameter));
                    }
                } else if ("transactionBegin".equals(str2)) {
                    ae.j(getContext()).j().cw();
                } else if ("transactionSetSuccess".equals(str2)) {
                    ae.j(getContext()).j().r();
                } else if ("transactionEnd".equals(str2)) {
                    ae.j(getContext()).j().up();
                }
            }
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
    public Uri insert(Uri uri, ContentValues contentValues) throws Exception {
        String[] strArrSplit;
        if (!j(uri) && (strArrSplit = uri.getPath().split(HXBridgeUtil.SPLIT_MARK)) != null && strArrSplit.length >= 4) {
            String str = strArrSplit[2];
            String str2 = strArrSplit[3];
            if ("ttopensdk.db".equals(str)) {
                ae.j(getContext()).j().insert(str2, null, contentValues);
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String[] strArrSplit;
        if (!j(uri) && (strArrSplit = uri.getPath().split(HXBridgeUtil.SPLIT_MARK)) != null && strArrSplit.length >= 4) {
            String str3 = strArrSplit[2];
            String str4 = strArrSplit[3];
            if ("ttopensdk.db".equals(str3)) {
                return ae.j(getContext()).j().query(str4, strArr, str, strArr2, null, null, str2);
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String[] strArrSplit;
        if (!j(uri) && (strArrSplit = uri.getPath().split(HXBridgeUtil.SPLIT_MARK)) != null && strArrSplit.length >= 4) {
            String str2 = strArrSplit[2];
            String str3 = strArrSplit[3];
            if ("ttopensdk.db".equals(str2)) {
                return ae.j(getContext()).j().update(str3, contentValues, str, strArr);
            }
        }
        return 0;
    }
}
