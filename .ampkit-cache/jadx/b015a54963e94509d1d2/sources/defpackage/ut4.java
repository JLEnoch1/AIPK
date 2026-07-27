package defpackage;

import android.graphics.Bitmap;
import com.hisign.live.vl.sdk.THIDLiveDetectLibrary;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class ut4 {
    public static String a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        return simpleDateFormat.format(new Date());
    }

    public static byte[] b(Bitmap bitmap, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        rx2 rx2Var = new rx2();
        zl1 zl1Var = new zl1(0);
        THIDLiveDetectLibrary.INSTANCE.put_software_comment(byteArray, byteArray.length, str, str.length(), rx2Var, zl1Var);
        byte[] byteArray2 = rx2Var.getValue().getByteArray(0L, zl1Var.getValue());
        Native.free(Pointer.nativeValue(rx2Var.getValue()));
        Pointer.nativeValue(rx2Var.getValue(), 0L);
        return byteArray2;
    }

    public static byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int length = bArr.length;
        Memory memory = new Memory(length + 16);
        zl1 zl1Var = new zl1(0);
        int iLiveEncrypt = THIDLiveDetectLibrary.INSTANCE.liveEncrypt(bArr, length, bArr2, bArr3, memory, zl1Var);
        if (iLiveEncrypt != 0 || zl1Var.getValue() <= 0) {
            throw new Exception(xo4.a("encrypt fail: ", iLiveEncrypt));
        }
        byte[] byteArray = memory.getByteArray(0L, zl1Var.getValue());
        Native.free(Pointer.nativeValue(memory));
        Pointer.nativeValue(memory, 0L);
        return byteArray;
    }
}
