package com.baidu.bmfmap.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import io.flutter.view.FlutterMain;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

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
    */
    public String getCustomStyleFilePath(String str) throws Throwable {
        String absolutePath;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        InputStream inputStream = null;
        if (this.mContext == null) {
            return null;
        }
        try {
        } catch (IOException e) {
            Log.e("TAG", "Close stream failed", e);
        }
        if (str.isEmpty()) {
            return null;
        }
        try {
            InputStream inputStreamOpen = this.mContext.getAssets().open(str);
            try {
                try {
                    bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    absolutePath = this.mContext.getCacheDir().getAbsolutePath();
                    try {
                        String strSubstring = str.substring(0, str.lastIndexOf(HXBridgeUtil.SPLIT_MARK));
                        File file = new File(absolutePath + HXBridgeUtil.SPLIT_MARK + str);
                        if (file.exists()) {
                            file.delete();
                        }
                        File file2 = new File(absolutePath + HXBridgeUtil.SPLIT_MARK + strSubstring);
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        file.createNewFile();
                        fileOutputStream = new FileOutputStream(file);
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
            } catch (IOException e3) {
                e = e3;
                absolutePath = null;
                fileOutputStream = null;
            }
            try {
                fileOutputStream.write(bArr);
                inputStreamOpen.close();
                fileOutputStream.close();
            } catch (IOException e4) {
                e = e4;
                inputStream = inputStreamOpen;
                try {
                    Log.e("TAG", "Copy file failed", e);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            Log.e("TAG", "Close stream failed", e5);
                            throw th;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            absolutePath = null;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        return absolutePath + HXBridgeUtil.SPLIT_MARK + str;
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
