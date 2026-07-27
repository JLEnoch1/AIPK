package com.bytedance.sdk.openadsdk.core.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.wq.j.r;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class m implements r.j {
    private static List<r.j> cw;
    private static volatile m j;
    private static WeakReference<Context> xt;

    static {
        List<r.j> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        cw = listSynchronizedList;
        listSynchronizedList.add(new cw());
        cw.add(new com.bytedance.sdk.openadsdk.core.multipro.j.xt());
        cw.add(new com.bytedance.sdk.openadsdk.core.multipro.cw.j());
        cw.add(new j(new com.bytedance.sdk.component.tl.xt.xt.xt.j("csj")));
        Iterator<r.j> it = cw.iterator();
        while (it.hasNext()) {
            it.next().init();
        }
    }

    private m() {
    }

    private Context getContext() {
        WeakReference<Context> weakReference = xt;
        return (weakReference == null || weakReference.get() == null) ? v.getContext() : xt.get();
    }

    public static m j(Context context) {
        if (context != null) {
            xt = new WeakReference<>(context.getApplicationContext());
        }
        if (j == null) {
            synchronized (m.class) {
                if (j == null) {
                    j = new m();
                }
            }
        }
        return j;
    }

    private boolean xt(Uri uri) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public int delete(Uri uri, String str, String[] strArr) {
        try {
            r.j jVarJ = j(uri);
            if (jVarJ != null) {
                return jVarJ.delete(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public String getTableName() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public String getType(Uri uri) {
        try {
            r.j jVarJ = j(uri);
            if (jVarJ != null) {
                return jVarJ.getType(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public void init() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public void injectContext(Context context) {
        Iterator<r.j> it = cw.iterator();
        while (it.hasNext()) {
            it.next().injectContext(context);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public Uri insert(Uri uri, ContentValues contentValues) {
        try {
            r.j jVarJ = j(uri);
            if (jVarJ != null) {
                return jVarJ.insert(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            r.j jVarJ = j(uri);
            if (jVarJ != null) {
                return jVarJ.query(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.r.j
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            r.j jVarJ = j(uri);
            if (jVarJ != null) {
                return jVarJ.update(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    private r.j j(Uri uri) {
        if (uri == null || !xt(uri)) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split(HXBridgeUtil.SPLIT_MARK);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (r.j jVar : cw) {
            if (str.equals(jVar.getTableName())) {
                return jVar;
            }
        }
        return null;
    }
}
