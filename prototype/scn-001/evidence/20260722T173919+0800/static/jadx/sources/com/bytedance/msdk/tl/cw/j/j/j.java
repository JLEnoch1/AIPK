package com.bytedance.msdk.tl.cw.j.j;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.wq.j.r;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private final com.bytedance.sdk.openadsdk.core.multipro.j j = new com.bytedance.sdk.openadsdk.core.multipro.j(new com.bytedance.sdk.component.tl.xt.xt.xt.j("csj_mediation"));
    private r.j xt;

    private r.j j(Uri uri) {
        if (uri == null) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split(HXBridgeUtil.SPLIT_MARK);
        if (strArrSplit.length < 2) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "uri is error2");
            return null;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "uri is error3");
            return null;
        }
        if (this.xt == null) {
            cw cwVar = new cw();
            this.xt = cwVar;
            cwVar.init();
        }
        if (str.equals(this.xt.getTableName())) {
            return this.xt;
        }
        if (str.equals(this.j.getTableName())) {
            return this.j;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "uri is error4");
        return null;
    }

    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        r.j jVarJ = j(uri);
        if (jVarJ != null) {
            return jVarJ.delete(uri, str, strArr);
        }
        return 0;
    }

    @Nullable
    public String getType(@NonNull Uri uri) {
        r.j jVarJ = j(uri);
        if (jVarJ != null) {
            return jVarJ.getType(uri);
        }
        return null;
    }

    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        r.j jVarJ = j(uri);
        if (jVarJ != null) {
            return jVarJ.insert(uri, contentValues);
        }
        return null;
    }

    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        r.j jVarJ = j(uri);
        if (jVarJ != null) {
            return jVarJ.query(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        r.j jVarJ = j(uri);
        if (jVarJ != null) {
            return jVarJ.update(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
