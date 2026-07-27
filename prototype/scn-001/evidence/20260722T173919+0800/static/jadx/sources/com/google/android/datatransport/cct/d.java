package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.cct.internal.i;
import com.google.android.datatransport.cct.internal.j;
import com.google.android.datatransport.cct.internal.k;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.firebase.encoders.EncodingException;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import defpackage.j04;
import defpackage.mo0;
import defpackage.mz1;
import defpackage.o70;
import defpackage.ox;
import defpackage.pp0;
import defpackage.qj;
import defpackage.qo0;
import defpackage.tz1;
import defpackage.u83;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class d implements j04 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o70 f9195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f9196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f9197c;
    final URL d;
    private final ox e;
    private final ox f;
    private final int g;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final URL f9198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i f9199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        final String f9200c;

        a(URL url, i iVar, @Nullable String str) {
            this.f9198a = url;
            this.f9199b = iVar;
            this.f9200c = str;
        }

        a a(URL url) {
            return new a(url, this.f9199b, this.f9200c);
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f9201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        final URL f9202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f9203c;

        b(int i, @Nullable URL url, long j) {
            this.f9201a = i;
            this.f9202b = url;
            this.f9203c = j;
        }
    }

    d(Context context, ox oxVar, ox oxVar2, int i) {
        this.f9195a = i.b();
        this.f9197c = context;
        this.f9196b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = m(com.google.android.datatransport.cct.a.f9190c);
        this.e = oxVar2;
        this.f = oxVar;
        this.g = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b d(a aVar) throws IOException {
        tz1.a("CctTransportBackend", "Making request to: %s", aVar.f9198a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f9198a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "2.3.3"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f9200c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f9195a.a(aVar.f9199b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    tz1.e("CctTransportBackend", "Status Code: " + responseCode);
                    tz1.e("CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    tz1.e("CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamL = l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, mz1.b(new BufferedReader(new InputStreamReader(inputStreamL))).c());
                            if (inputStreamL != null) {
                                inputStreamL.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th) {
                            if (inputStreamL != null) {
                                try {
                                    inputStreamL.close();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th4;
            }
        } catch (EncodingException e) {
            e = e;
            tz1.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            tz1.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            tz1.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            tz1.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static int e(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
        }
        if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int f(NetworkInfo networkInfo) {
        return networkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : networkInfo.getType();
    }

    private static int g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            tz1.c("CctTransportBackend", "Unable to find version code for package", e);
            return -1;
        }
    }

    private i h(qj qjVar) {
        j.a aVarJ;
        HashMap map = new HashMap();
        for (pp0 pp0Var : qjVar.b()) {
            String strJ = pp0Var.j();
            if (map.containsKey(strJ)) {
                ((List) map.get(strJ)).add(pp0Var);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(pp0Var);
                map.put(strJ, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            pp0 pp0Var2 = (pp0) ((List) entry.getValue()).get(0);
            k.a aVarB = k.a().f(QosTier.DEFAULT).g(this.f.getTime()).h(this.e.getTime()).b(ClientInfo.a().c(ClientInfo.ClientType.ANDROID_FIREBASE).b(com.google.android.datatransport.cct.internal.a.a().m(Integer.valueOf(pp0Var2.g("sdk-version"))).j(pp0Var2.b(Constants.KEY_MODEL)).f(pp0Var2.b("hardware")).d(pp0Var2.b(ConstantHelper.LOG_DE)).l(pp0Var2.b("product")).k(pp0Var2.b("os-uild")).h(pp0Var2.b("manufacturer")).e(pp0Var2.b("fingerprint")).c(pp0Var2.b(bt.O)).g(pp0Var2.b("locale")).i(pp0Var2.b("mcc_mnc")).b(pp0Var2.b("application_build")).a()).a());
            try {
                aVarB.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarB.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (pp0 pp0Var3 : (List) entry.getValue()) {
                mo0 mo0VarE = pp0Var3.e();
                qo0 qo0VarB = mo0VarE.b();
                if (qo0VarB.equals(qo0.b("proto"))) {
                    aVarJ = j.j(mo0VarE.a());
                } else if (qo0VarB.equals(qo0.b(BodyData.TYPE_JSON))) {
                    aVarJ = j.i(new String(mo0VarE.a(), Charset.forName("UTF-8")));
                } else {
                    tz1.f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", qo0VarB);
                }
                aVarJ.c(pp0Var3.f()).d(pp0Var3.k()).h(pp0Var3.h("tz-offset")).e(NetworkConnectionInfo.a().c(NetworkConnectionInfo.NetworkType.forNumber(pp0Var3.g("net-type"))).b(NetworkConnectionInfo.MobileSubtype.forNumber(pp0Var3.g("mobile-subtype"))).a());
                if (pp0Var3.d() != null) {
                    aVarJ.b(pp0Var3.d());
                }
                arrayList3.add(aVarJ.a());
            }
            aVarB.c(arrayList3);
            arrayList2.add(aVarB.a());
        }
        return i.a(arrayList2);
    }

    private static TelephonyManager i(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    @VisibleForTesting
    static long j() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    static /* synthetic */ a k(a aVar, b bVar) {
        URL url = bVar.f9202b;
        if (url == null) {
            return null;
        }
        tz1.a("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f9202b);
    }

    private static InputStream l(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    @Override // defpackage.j04
    public pp0 a(pp0 pp0Var) {
        NetworkInfo activeNetworkInfo = this.f9196b.getActiveNetworkInfo();
        return pp0Var.l().a("sdk-version", Build.VERSION.SDK_INT).c(Constants.KEY_MODEL, Build.MODEL).c("hardware", Build.HARDWARE).c(ConstantHelper.LOG_DE, Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", j()).a("net-type", f(activeNetworkInfo)).a("mobile-subtype", e(activeNetworkInfo)).c(bt.O, Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c("mcc_mnc", i(this.f9197c).getSimOperator()).c("application_build", Integer.toString(g(this.f9197c))).d();
    }

    @Override // defpackage.j04
    public BackendResponse b(qj qjVar) {
        i iVarH = h(qjVar);
        URL urlM = this.d;
        if (qjVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a aVarC = com.google.android.datatransport.cct.a.c(qjVar.c());
                strD = aVarC.d() != null ? aVarC.d() : null;
                if (aVarC.e() != null) {
                    urlM = m(aVarC.e());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.a();
            }
        }
        try {
            b bVar = (b) u83.a(5, new a(urlM, iVarH, strD), com.google.android.datatransport.cct.b.a(this), c.b());
            int i = bVar.f9201a;
            if (i == 200) {
                return BackendResponse.d(bVar.f9203c);
            }
            if (i < 500 && i != 404) {
                return BackendResponse.a();
            }
            return BackendResponse.e();
        } catch (IOException e) {
            tz1.c("CctTransportBackend", "Could not make request to the backend", e);
            return BackendResponse.e();
        }
    }

    d(Context context, ox oxVar, ox oxVar2) {
        this(context, oxVar, oxVar2, 40000);
    }
}
