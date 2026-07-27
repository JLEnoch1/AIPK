package com.baidu.location.indoor.mapversion.b;

import android.content.Context;
import android.location.Location;
import com.baidu.location.h.i;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.litepal_n.crud.LitePalSupport;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.net.URL;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f4536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f4537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4538c;
    private String e;
    private b f;
    private boolean d = false;
    private String g = "gcj02";
    private boolean h = false;
    private d k = null;
    private HashMap<String, d> i = new HashMap<>();
    private HashMap<String, double[][]> j = new HashMap<>();

    /* JADX INFO: renamed from: com.baidu.location.indoor.mapversion.b.a$a, reason: collision with other inner class name */
    public static class C0080a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f4541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f4542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f4543c;
        public double d;
        public double e;
        public double f;
        public double g;
        public double h;

        public C0080a(String str) {
            a(str);
        }

        public void a(String str) {
            String[] strArrSplit = str.trim().split("\\|");
            this.f4541a = Double.valueOf(strArrSplit[0]).doubleValue();
            this.f4542b = Double.valueOf(strArrSplit[1]).doubleValue();
            this.f4543c = Double.valueOf(strArrSplit[2]).doubleValue();
            this.d = Double.valueOf(strArrSplit[3]).doubleValue();
            this.e = Double.valueOf(strArrSplit[4]).doubleValue();
            this.f = Double.valueOf(strArrSplit[5]).doubleValue();
            this.g = Double.valueOf(strArrSplit[6]).doubleValue();
            this.h = Double.valueOf(strArrSplit[7]).doubleValue();
        }
    }

    private class b extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4546c;

        public b(String str, String str2) {
            this.f4545b = str;
            this.f4546c = str2;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x012d A[Catch: Exception -> 0x0137, TRY_LEAVE, TryCatch #0 {Exception -> 0x0137, blocks: (B:3:0x0001, B:5:0x0012, B:8:0x001b, B:11:0x0068, B:13:0x007e, B:14:0x009e, B:16:0x00a4, B:17:0x00a8, B:19:0x00b8, B:29:0x0125, B:31:0x012d, B:20:0x00d1, B:23:0x00db, B:26:0x010a, B:7:0x0018), top: B:37:0x0001 }] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String str;
            boolean zD;
            try {
                File file = new File(a.this.e);
                if (!file.exists() || !file.isDirectory()) {
                    file.mkdirs();
                }
                HttpsURLConnection.setDefaultSSLSocketFactory(i.k());
                URL url = new URL(com.baidu.location.h.d.f);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setHostnameVerifier(new e(url));
                httpsURLConnection.addRequestProperty("Accept-encoding", "gzip");
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                StringBuilder sb = new StringBuilder();
                sb.append("bldg=");
                sb.append(this.f4545b);
                sb.append("&md5=");
                String str2 = this.f4546c;
                if (str2 == null) {
                    str2 = "null";
                }
                sb.append(str2);
                outputStream.write(sb.toString().getBytes());
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    String headerField = httpsURLConnection.getHeaderField("Hash");
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    File file2 = new File(file, a.this.a(this.f4545b, headerField));
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i < 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (a.a(file2).equalsIgnoreCase(headerField)) {
                        a.this.b(this.f4545b, this.f4546c);
                        a.this.f4538c = this.f4545b;
                        zD = a.this.d();
                        str = "OK";
                        if (a.this.f4537b != null) {
                            a.this.f4537b.a(zD, str);
                        }
                    } else {
                        str = "Download failed";
                        file2.delete();
                        zD = false;
                        if (a.this.f4537b != null) {
                        }
                    }
                } else if (responseCode == 304) {
                    a.this.f4538c = this.f4545b;
                    zD = a.this.d();
                    str = "No roadnet update for " + this.f4545b + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f4546c;
                    if (a.this.f4537b != null) {
                    }
                } else {
                    if (responseCode == 204) {
                        str = "Not found bldg " + this.f4545b;
                        a.this.h = true;
                    } else {
                        str = null;
                    }
                    zD = false;
                    if (a.this.f4537b != null) {
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            a.this.d = false;
        }
    }

    public interface c {
        void a(boolean z, String str);
    }

    public static class d implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4548b;
        public C0080a d;
        public C0080a f;
        public short[][] h;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4549c = "0|3";
        public C0080a e;
        public C0080a g = this.e;
        private String i = "gcj02";

        public d(String str) {
            this.f4547a = str;
        }

        public double a(double d) {
            C0080a c0080a = this.g;
            return (d + c0080a.d) * c0080a.f4543c;
        }

        public C0080a a() {
            return this.g;
        }

        public void a(String str) {
            C0080a c0080a;
            if (str != null) {
                String lowerCase = str.toLowerCase();
                this.i = lowerCase;
                if (lowerCase.startsWith("wgs84")) {
                    c0080a = this.d;
                } else if (this.i.startsWith("bd09")) {
                    c0080a = this.f;
                } else if (!this.i.startsWith("gcj02")) {
                    return;
                } else {
                    c0080a = this.e;
                }
                this.g = c0080a;
            }
        }

        public double b(double d) {
            C0080a c0080a = this.g;
            return (d + c0080a.f) * c0080a.e;
        }

        public void b(String str) {
            String[] strArrSplit = str.split("\\t");
            this.f4548b = strArrSplit[1];
            this.d = new C0080a(strArrSplit[2]);
            this.f = new C0080a(strArrSplit[3]);
            C0080a c0080a = new C0080a(strArrSplit[4]);
            this.e = c0080a;
            this.g = c0080a;
            this.h = (short[][]) Array.newInstance((Class<?>) Short.TYPE, (int) c0080a.g, (int) c0080a.h);
            for (int i = 0; i < this.g.g; i++) {
                int i2 = 0;
                while (true) {
                    if (i2 < this.g.h) {
                        this.h[i][i2] = (short) (strArrSplit[5].charAt((((int) r5) * i) + i2) - '0');
                        i2++;
                    }
                }
            }
            if (strArrSplit.length >= 7) {
                this.f4549c = strArrSplit[6];
            }
        }

        public double c(double d) {
            C0080a c0080a = this.g;
            return (d / c0080a.f4543c) - c0080a.d;
        }

        public double d(double d) {
            C0080a c0080a = this.g;
            return (d / c0080a.e) - c0080a.f;
        }
    }

    private static class e implements HostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private URL f4550a;

        public e(URL url) {
            this.f4550a = url;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f4550a.getHost().equals(str);
        }
    }

    private a(Context context) {
        this.e = "rn";
        this.e = new File(context.getCacheDir(), this.e).getAbsolutePath();
    }

    public static a a() {
        return f4536a;
    }

    public static a a(Context context) {
        if (f4536a == null) {
            f4536a = new a(context);
        }
        return f4536a;
    }

    public static String a(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            messageDigest.update(map);
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            fileInputStream.close();
            for (int length = 32 - string.length(); length > 0; length--) {
                string = "0" + string;
            }
            return string;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2) {
        return d(str) + HXBridgeUtil.UNDERLINE_STR + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2) {
        try {
            File file = new File(this.e + HXBridgeUtil.SPLIT_MARK + a(str, str2));
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        String str = this.f4538c;
        if (str == null) {
            return false;
        }
        File fileF = f(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!com.baidu.location.indoor.mapversion.b.c.a(fileF, byteArrayOutputStream)) {
            return false;
        }
        this.i.clear();
        this.j.clear();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.split("\\t")[1].split(HXBridgeUtil.UNDERLINE_STR)[0].equals(MapBundleKey.MapObjKey.OBJ_GEO)) {
                    j(line);
                } else {
                    d dVar = new d(this.f4538c);
                    dVar.b(line);
                    dVar.a(this.g);
                    this.i.put(dVar.f4548b.toLowerCase(), dVar);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            return true;
        }
        bufferedReader.close();
        return true;
    }

    private String e(final String str) {
        File file = new File(this.e);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.baidu.location.indoor.mapversion.b.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(a.this.d(str));
                    sb.append(HXBridgeUtil.UNDERLINE_STR);
                    return str2.startsWith(sb.toString());
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length == 1) {
                String[] strArrSplit = fileArrListFiles[0].getName().split(HXBridgeUtil.UNDERLINE_STR);
                if (strArrSplit.length < 2) {
                    return null;
                }
                return strArrSplit[1];
            }
            for (int i = 0; fileArrListFiles != null && i < fileArrListFiles.length; i++) {
                fileArrListFiles[i].delete();
            }
        }
        return null;
    }

    private File f(String str) {
        return new File(this.e + HXBridgeUtil.SPLIT_MARK + a(str, e(str)));
    }

    private boolean g(String str) {
        File fileF = f(str);
        return fileF.exists() && fileF.length() > 0;
    }

    private boolean h(String str) {
        return System.currentTimeMillis() - f(str).lastModified() > 1296000000;
    }

    private ArrayList<Double> i(String str) {
        double dDoubleValue;
        ArrayList<Double> arrayList = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            if (str.charAt(i) == ',') {
                int i2 = i + 1;
                i += 2;
                dDoubleValue = Integer.valueOf(str.substring(i2, i)).intValue();
            } else if (str.charAt(i) == '.') {
                int i3 = i + 1;
                i += 4;
                dDoubleValue = Double.valueOf(str.substring(i3, i)).doubleValue();
            } else {
                int i4 = i + 2;
                double dIntValue = Integer.valueOf(str.substring(i, i4)).intValue();
                i = i4;
                dDoubleValue = dIntValue;
            }
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    private void j(String str) {
        String[] strArrSplit = str.split("\\t");
        String lowerCase = strArrSplit[1].split(HXBridgeUtil.UNDERLINE_STR)[1].toLowerCase();
        try {
            if (this.i.containsKey(lowerCase)) {
                ArrayList<Double> arrayListI = i(strArrSplit[5]);
                int length = this.i.get(lowerCase).h.length;
                int length2 = this.i.get(lowerCase).h[0].length;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    for (int i3 = 0; i3 < length2; i3++) {
                        if (this.i.get(lowerCase).h[i2][i3] <= 0 || this.i.get(lowerCase).h[i2][i3] == 9) {
                            dArr[i2][i3] = 0.0d;
                        } else {
                            dArr[i2][i3] = arrayListI.get(i).doubleValue();
                            i++;
                        }
                    }
                }
                this.j.put(lowerCase.toLowerCase(), dArr);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void k(String str) {
        if (this.d) {
            return;
        }
        this.d = true;
        b bVar = new b(str, e(str));
        this.f = bVar;
        bVar.start();
    }

    public void a(double d2, double d3) {
        if (this.k == null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            Location.distanceBetween(d3, d2, d3, d2 + 0.01d, fArr);
            double d4 = ((double) fArr[0]) / 0.01d;
            Location.distanceBetween(d3, d2, d3 + 0.01d, d2, fArr2);
            double d5 = ((double) fArr2[0]) / 0.01d;
            d dVar = new d("outdoor");
            this.k = dVar;
            dVar.f4548b = "out";
            dVar.g = new C0080a("0|1.0|" + d4 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + (-d2) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + d5 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + (-d3) + "|0|0");
        }
    }

    public void a(String str) {
        this.g = str;
    }

    public void a(String str, c cVar) {
        String str2 = this.f4538c;
        if ((str2 == null || !str.equals(str2)) && !this.h) {
            this.f4537b = cVar;
            if (!g(str) || h(str)) {
                k(str);
                return;
            }
            this.f4538c = str;
            d();
            c cVar2 = this.f4537b;
            if (cVar2 != null) {
                cVar2.a(true, "OK");
            }
        }
    }

    public d b(String str) {
        return this.i.get(str.toLowerCase());
    }

    public void b() {
        this.i.clear();
        this.j.clear();
        this.f4538c = null;
        this.d = false;
    }

    public d c() {
        return this.k;
    }

    public double[][] c(String str) {
        return this.j.get(str.toLowerCase());
    }
}
