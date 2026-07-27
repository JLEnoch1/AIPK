package xyz.adscope.amps.adapter.bz.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;

/* JADX INFO: loaded from: classes6.dex */
public class BZBase64Util {
    public static Bitmap base64ToBitmap(String str) {
        try {
            byte[] bArrDecode = Base64.decode(str.toString().trim(), 2);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
