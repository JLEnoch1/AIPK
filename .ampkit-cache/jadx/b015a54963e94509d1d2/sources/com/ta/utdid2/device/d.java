package com.ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.stetho.dumpapp.Framer;
import com.ta.a.c.f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f17890a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.ta.utdid2.b.a.a f156a;
    private String d = null;
    private Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Pattern f17891b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Object f155a = new Object();
    private static final String f = ".UTSystemConfig" + File.separator + "Global";
    private static int e = 0;
    private static String g = "";

    private d(Context context) {
        this.f156a = null;
        this.mContext = context;
        com.ta.a.a.a().a(context);
        this.f156a = new com.ta.utdid2.b.a.a(context, f, "Alvin2");
    }

    public static d a(Context context) {
        if (context != null && f17890a == null) {
            synchronized (f155a) {
                if (f17890a == null) {
                    f17890a = new d(context);
                }
            }
        }
        return f17890a;
    }

    private static String b(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, Framer.STDOUT_FRAME_PREFIX, -30, 9, -39, Framer.ENTER_FRAME_PREFIX, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93};
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(com.ta.a.c.e.b(bArr2), mac.getAlgorithm()));
        return com.ta.utdid2.a.a.a.encodeToString(mac.doFinal(bArr), 2);
    }

    private void c(String str) {
        if (m139c(str)) {
            e = 6;
            f.m136a("UTUtdid", "utdid type:", 6);
            this.f156a.a(str, e);
        }
    }

    private String p() {
        String strQ = q();
        if (m139c(strQ)) {
            if (TextUtils.isEmpty(strQ) || !strQ.endsWith("\n")) {
                this.d = strQ;
            } else {
                this.d = strQ.substring(0, strQ.length() - 1);
            }
            return this.d;
        }
        try {
            byte[] bArrA = a();
            if (bArrA == null) {
                return null;
            }
            String strEncodeToString = com.ta.utdid2.a.a.a.encodeToString(bArrA, 2);
            this.d = strEncodeToString;
            e = 6;
            c(strEncodeToString);
            return this.d;
        } catch (Exception e2) {
            f.a("", e2, new Object[0]);
            return null;
        }
    }

    private String q() {
        String strK = this.f156a.k();
        if (!m139c(strK)) {
            f.m136a("UTUtdid", "read utdid is null");
            Log.d("UTUtdid", "read utdid is null");
            return null;
        }
        int iA = this.f156a.a();
        if (iA == 0) {
            e = 1;
        } else {
            e = iA;
        }
        f.m136a("UTUtdid", "get utdid from sp. type", Integer.valueOf(e));
        return strK;
    }

    public static void setExtendFactor(String str) {
        g = str;
    }

    static void setType(int i) {
        e = i;
    }

    public synchronized String getValue() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        return p();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    static boolean m139c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = str.substring(0, str.length() - 1);
        }
        if (24 == str.length()) {
            return !f17891b.matcher(str).find();
        }
        return false;
    }

    private byte[] a() throws Exception {
        String str;
        f.m136a("UTUtdid", "generateUtdid");
        Log.d("UTUtdid", "generateUtdid");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bytes = com.ta.utdid2.a.a.b.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = com.ta.utdid2.a.a.b.getBytes(iNextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = g + com.ta.utdid2.a.a.c.b(this.mContext);
        } catch (Exception unused) {
            str = g + new Random().nextInt();
        }
        byteArrayOutputStream.write(com.ta.utdid2.a.a.b.getBytes(com.ta.utdid2.a.a.d.a(str)), 0, 4);
        byteArrayOutputStream.write(com.ta.utdid2.a.a.b.getBytes(com.ta.utdid2.a.a.d.a(b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }
}
