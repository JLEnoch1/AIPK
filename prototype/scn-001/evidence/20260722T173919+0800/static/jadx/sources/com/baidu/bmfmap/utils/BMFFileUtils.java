package com.baidu.bmfmap.utils;

import android.content.Context;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import io.flutter.view.FlutterMain;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class BMFFileUtils {
    private static BMFFileUtils mInstance;
    private Context mContext;

    private BMFFileUtils() {
    }

    public static BMFFileUtils getInstance() {
        if (mInstance == null) {
            synchronized (BMFFileUtils.class) {
                mInstance = new BMFFileUtils();
            }
        }
        return mInstance;
    }

    public void copyFilesAssets(String str, String str2) throws Throwable {
        Context context;
        String str3;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (context = this.mContext) == null) {
            return;
        }
        try {
            String[] list = context.getAssets().list(str);
            if (list.length <= 0) {
                getCustomStyleFilePath(str);
                return;
            }
            for (int i = 0; i < list.length; i++) {
                if (str == null || "".equals(str) || HXBridgeUtil.SPLIT_MARK.equals(str)) {
                    str3 = list[i];
                } else if (str.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                    str3 = str + list[i];
                } else {
                    str3 = str + File.separator + list[i];
                }
                copyFilesAssets(str3, str2 + File.separator + list[i]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3 A[Catch: IOException -> 0x00cf, TRY_LEAVE, TryCatch #7 {IOException -> 0x00cf, blocks: (B:47:0x00cb, B:51:0x00d3), top: B:60:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getCustomStyleFilePath(java.lang.String r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.bmfmap.utils.BMFFileUtils.getCustomStyleFilePath(java.lang.String):java.lang.String");
    }

    public String getDirPath(String str) throws Throwable {
        Context context;
        if (TextUtils.isEmpty(str) || (context = this.mContext) == null) {
            return null;
        }
        String absolutePath = context.getCacheDir().getAbsolutePath();
        String lookupKeyForAsset = FlutterMain.getLookupKeyForAsset(str);
        String str2 = absolutePath + File.separator + lookupKeyForAsset;
        copyFilesAssets(lookupKeyForAsset, str2);
        return str2;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }
}
