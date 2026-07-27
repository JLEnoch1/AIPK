package com.baidu.idl.main.facesdk;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class FaceSec {
    public static final String TAG = "FaceSec";
    public byte[] value;

    private native String decrypt(String str);

    private native String encrypt(String str);

    private native int init(AssetManager assetManager);

    private native String sec(byte[] bArr);

    public String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return decrypt(str);
    }

    public String e(byte[] bArr) {
        return sec(bArr);
    }

    public int i(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            int iInit = init(context.getAssets());
            if (iInit == 0) {
                return iInit;
            }
            throw new RuntimeException("face sdk init sec error");
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return encrypt(str);
    }
}
