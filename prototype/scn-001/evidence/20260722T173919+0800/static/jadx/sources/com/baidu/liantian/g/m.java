package com.baidu.liantian.g;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.baidu.mapapi.http.HttpClient;
import com.facebook.stetho.dumpapp.Framer;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.litepal_n.crud.LitePalSupport;
import com.taobao.accs.common.Constants;
import java.io.BufferedReader;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3958c;
    private static c d;
    private Context e;

    public static class a {
        public static byte[] a(String str, String str2, byte[] bArr) throws Exception {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), LitePalSupport.AES);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes()));
            return cipher.doFinal(bArr);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f3959a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, Framer.EXIT_FRAME_PREFIX, 121, 122, 48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        public static byte[] a(byte[] bArr) {
            byte b2;
            int i;
            int length = bArr.length;
            int i2 = (length / 4) * 3;
            if (i2 == 0) {
                return new byte[0];
            }
            byte[] bArr2 = new byte[i2];
            int i3 = 0;
            while (true) {
                byte b3 = bArr[length - 1];
                b2 = 10;
                if (b3 != 10 && b3 != 13 && b3 != 32 && b3 != 9) {
                    if (b3 != 61) {
                        break;
                    }
                    i3++;
                }
                length--;
            }
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (i4 < length) {
                byte b4 = bArr[i4];
                if (b4 != b2 && b4 != 13 && b4 != 32 && b4 != 9) {
                    if (b4 >= 65 && b4 <= 90) {
                        i = b4 - 65;
                    } else if (b4 >= 97 && b4 <= 122) {
                        i = b4 - 71;
                    } else if (b4 >= 48 && b4 <= 57) {
                        i = b4 + 4;
                    } else if (b4 == 43) {
                        i = 62;
                    } else {
                        if (b4 != 47) {
                            return null;
                        }
                        i = 63;
                    }
                    i5 = (i5 << 6) | ((byte) i);
                    if (i7 % 4 == 3) {
                        int i8 = i6 + 1;
                        bArr2[i6] = (byte) ((i5 & 16711680) >> 16);
                        int i9 = i8 + 1;
                        bArr2[i8] = (byte) ((i5 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
                        bArr2[i9] = (byte) (i5 & 255);
                        i6 = i9 + 1;
                    }
                    i7++;
                }
                i4++;
                b2 = 10;
            }
            if (i3 > 0) {
                int i10 = i5 << (i3 * 6);
                int i11 = i6 + 1;
                bArr2[i6] = (byte) ((i10 & 16711680) >> 16);
                if (i3 == 1) {
                    i6 = i11 + 1;
                    bArr2[i11] = (byte) ((i10 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
                } else {
                    i6 = i11;
                }
            }
            byte[] bArr3 = new byte[i6];
            System.arraycopy(bArr2, 0, bArr3, 0, i6);
            return bArr3;
        }
    }

    public static class d {
        public static String a(byte[] bArr) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
                messageDigest.reset();
                messageDigest.update(bArr);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (byte b2 : bArrDigest) {
                    String upperCase = Integer.toHexString(b2 & 255).toUpperCase();
                    if (upperCase.length() == 1) {
                        sb.append("0");
                    }
                    sb.append(upperCase);
                    sb.append("");
                }
                return sb.toString();
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static {
        String str = new String(b.a(new byte[]{77, 122, 65, 121, 77, 84, 73, Framer.EXIT_FRAME_PREFIX, 77, 68, 73, 61}));
        f3956a = str;
        String str2 = new String(b.a(new byte[]{90, 71, 108, 106, 100, 87, 82, 112, 89, 87, 73, 61}));
        f3957b = str2;
        f3958c = str + str2;
    }

    private m(Context context) {
        this.e = context;
    }

    private String a(String str) {
        try {
            return Settings.System.getString(this.e.getContentResolver(), str);
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    private static synchronized c b(Context context) {
        if (d == null) {
            d = new m(context).a();
        }
        return d;
    }

    private c c() {
        try {
            String strA = a(e.f("FLI7RPHK558lhmIMdK5V18TV2libLOeHJlQPRa8lKBaxRs4pujQo1mXKtiCUFVkg"));
            String strA2 = a(e.f("ARQJ8IArCy4jLSUJ6i4PbDdNue2ww1CwfUTDQn8F4ug="));
            String str = "";
            if (TextUtils.isEmpty(strA2)) {
                strA2 = c("");
            }
            if (TextUtils.isEmpty(strA)) {
                String string = Settings.Secure.getString(this.e.getContentResolver(), "android_id");
                if (!TextUtils.isEmpty(string)) {
                    str = string;
                }
                strA = a(d.a((e.f("q6R8gqLUgHDSsH6dbL27xN7Qr9sa0MxMqXTV66AWUUE=") + strA2 + str).getBytes()));
            }
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            c cVar = new c((byte) 0);
            cVar.f3960a = strA;
            cVar.f3961b = strA2;
            return cVar;
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    private static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str2 = f3958c;
            return new String(a.a(str2, str2, b.a(str.getBytes())));
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    private static String a(File file) {
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
        } catch (Throwable unused) {
            fileReader = null;
        }
        try {
            char[] cArr = new char[8192];
            CharArrayWriter charArrayWriter = new CharArrayWriter();
            while (true) {
                int i = fileReader.read(cArr);
                if (i <= 0) {
                    break;
                }
                charArrayWriter.write(cArr, 0, i);
            }
            String string = charArrayWriter.toString();
            try {
                fileReader.close();
            } catch (Throwable unused2) {
                e.a();
            }
            return string;
        } catch (Throwable unused3) {
            try {
                e.a();
                return null;
            } finally {
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (Throwable unused4) {
                        e.a();
                    }
                }
            }
        }
    }

    private static c b() {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), e.f("_99uIeWLLYgYWnfdVm4xmTNMy58crLVzIq1_1xd6OaXaqNsyUOaKaQPHeL9hMa2J") + HXBridgeUtil.SPLIT_MARK + e.f("idzo8hWEQF2c4tBTa5WOlQMU8UU8Wq-86X4X9ljayiU="));
            if (!file.exists()) {
                return null;
            }
            String strA = a(file);
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            try {
                String str = f3958c;
                return c.a(new String(a.a(str, str, b.a(strA.getBytes()))));
            } catch (Throwable unused) {
                e.a();
                return null;
            }
        } catch (Throwable unused2) {
            e.a();
            return null;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3961b;

        private c() {
        }

        /* synthetic */ c(byte b2) {
            this();
        }

        public static c a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("deviceid");
                String string2 = jSONObject.getString(Constants.KEY_IMEI);
                if (!TextUtils.isEmpty(string) && string2 != null) {
                    c cVar = new c();
                    cVar.f3960a = string;
                    cVar.f3961b = string2;
                    return cVar;
                }
                return null;
            } catch (Throwable unused) {
                e.a();
                return null;
            }
        }

        public final String a() {
            try {
                String str = this.f3961b;
                if (TextUtils.isEmpty(str)) {
                    str = "0";
                }
                return this.f3960a + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + new StringBuffer(str).reverse().toString();
            } catch (Throwable unused) {
                e.a();
                return null;
            }
        }
    }

    private static c b(String str) {
        byte b2 = 0;
        boolean z = Build.VERSION.SDK_INT < 23;
        if (z && TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = "";
        File file = new File(Environment.getExternalStorageDirectory(), e.f("u_lhldj5Nkwulw6YvIU2wr_ieZRcYQnQZ7zSlbUYnYY=") + HXBridgeUtil.SPLIT_MARK + e.f("u2fjUEpcZJL7IE6RlBqIRmFJW_FjZrNApjdMKDgt7FM="));
        if (!file.exists()) {
            file = new File(Environment.getExternalStorageDirectory(), e.f("_99uIeWLLYgYWnfdVm4xmTNMy58crLVzIq1_1xd6OaXaqNsyUOaKaQPHeL9hMa2J") + HXBridgeUtil.SPLIT_MARK + e.f("u2fjUEpcZJL7IE6RlBqIRmFJW_FjZrNApjdMKDgt7FM="));
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append(HttpClient.NEWLINE);
            }
            bufferedReader.close();
            String str3 = f3958c;
            String[] strArrSplit = new String(a.a(str3, str3, b.a(sb.toString().getBytes()))).split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (strArrSplit != null && strArrSplit.length == 2) {
                if (z && str.equals(strArrSplit[0])) {
                    str2 = strArrSplit[1];
                } else if (!z) {
                    if (TextUtils.isEmpty(str)) {
                        str = strArrSplit[1];
                    }
                    str2 = strArrSplit[1];
                }
            }
        } catch (Throwable unused) {
            e.a();
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        c cVar = new c(b2);
        cVar.f3960a = str2;
        cVar.f3961b = str;
        return cVar;
    }

    public static String a(Context context) {
        try {
            c cVarB = b(context);
            return cVarB != null ? cVarB.a() : "";
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    private c a() {
        try {
            File file = new File(this.e.getFilesDir(), e.f("K5j7Snuat7HHCaEg62XaRa41Ukv_4vtSH9Z4FqXi1Fs="));
            c cVarA = file.exists() ? c.a(d(a(file))) : null;
            if (cVarA != null) {
                return cVarA;
            }
            c cVarA2 = c.a(d(a(e.f("FLI7RPHK558lhmIMdK5V1-nh-gfSlVAFvUdffcjh8sgAXO2nb2l_YXWA6lX6geWt"))));
            if (cVarA2 != null) {
                return cVarA2;
            }
            boolean z = this.e.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == 0;
            if (z) {
                cVarA2 = b();
            }
            if (cVarA2 != null) {
                return cVarA2;
            }
            c cVarC = c();
            return (cVarC == null && z) ? b(c("")) : cVarC;
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    private static String c(String str) {
        return TextUtils.isEmpty("0") ? str : "0";
    }
}
