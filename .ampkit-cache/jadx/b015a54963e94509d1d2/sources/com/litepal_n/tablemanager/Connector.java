package com.litepal_n.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import android.os.Environment;
import android.text.TextUtils;
import com.bouncycastle.math.a;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.litepal_n.LitePalApplication;
import com.litepal_n.parser.LitePalAttr;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class Connector {
    private static LitePalOpenHelper mLitePalHelper;

    private static LitePalOpenHelper buildConnection() {
        LitePalAttr litePalAttr = LitePalAttr.getInstance();
        litePalAttr.checkSelfValid();
        if (mLitePalHelper == null) {
            String dbName = litePalAttr.getDbName();
            if ("external".equalsIgnoreCase(litePalAttr.getStorage())) {
                dbName = LitePalApplication.getContext().getExternalFilesDir("") + "/databases/" + dbName;
            } else if (!UMModuleRegister.INNER.equalsIgnoreCase(litePalAttr.getStorage()) && !TextUtils.isEmpty(litePalAttr.getStorage())) {
                String strReplace = (Environment.getExternalStorageDirectory().getPath() + HXBridgeUtil.SPLIT_MARK + litePalAttr.getStorage()).replace("//", HXBridgeUtil.SPLIT_MARK);
                File file = new File(strReplace);
                if (!file.exists()) {
                    file.mkdirs();
                }
                dbName = a.a(strReplace, HXBridgeUtil.SPLIT_MARK, dbName);
            }
            mLitePalHelper = new LitePalOpenHelper(dbName, litePalAttr.getVersion());
        }
        return mLitePalHelper;
    }

    public static void clearLitePalOpenHelperInstance() {
        LitePalOpenHelper litePalOpenHelper = mLitePalHelper;
        if (litePalOpenHelper != null) {
            litePalOpenHelper.getWritableDatabase().close();
            mLitePalHelper = null;
        }
    }

    public static SQLiteDatabase getDatabase() {
        return getWritableDatabase();
    }

    public static synchronized SQLiteDatabase getWritableDatabase() {
        return buildConnection().getWritableDatabase();
    }
}
