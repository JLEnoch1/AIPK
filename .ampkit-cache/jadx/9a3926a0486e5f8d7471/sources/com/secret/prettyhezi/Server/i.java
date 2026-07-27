package com.secret.prettyhezi.Server;

import android.os.AsyncTask;
import android.util.Log;
import c.abc;
import java.io.Serializable;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import okhttp3.CacheControl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static OkHttpClient f7304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static HashMap f7305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static long f7306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static long f7307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String[] f7308e = {"https://45.61.200.158:10053", "https://45.61.244.69:10053", "https://z555b.com:20053", "https://g333d.com:20053"};

    public static class a implements Serializable {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f7309n;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String[] f7310r;
    }

    public static class b implements Serializable {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f7312v = "1.3";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f7311k = abc.c(6);
    }

    public static class c implements Serializable {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public a[] f7313s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f7314t;
    }

    public static class d extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.secret.prettyhezi.e f7315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7316b;

        public d(com.secret.prettyhezi.e eVar) {
            this.f7315a = eVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            this.f7316b = i.c() ? 200 : 0;
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r22) {
            com.secret.prettyhezi.e eVar = this.f7315a;
            if (eVar != null) {
                eVar.a(this.f7316b);
            }
        }
    }

    public static OkHttpClient a() {
        if (f7304a == null) {
            f7304a = com.secret.prettyhezi.j.l(2000, 3000, false);
        }
        return f7304a;
    }

    public static void b(com.secret.prettyhezi.e eVar) {
        f7307d = System.currentTimeMillis();
        new d(eVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public static boolean c() {
        for (int i6 = 0; i6 < f7308e.length; i6++) {
            if (f(f7308e[i6] + "/query?v=1.3")) {
                if (i6 == 0) {
                    return true;
                }
                String[] strArr = f7308e;
                String str = strArr[0];
                strArr[0] = strArr[i6];
                strArr[i6] = str;
                return true;
            }
        }
        return false;
    }

    public static List d(String str) {
        if (f7305b == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f7306c < jCurrentTimeMillis && f7307d + 2000 < jCurrentTimeMillis) {
            b(null);
        }
        return (List) f7305b.get(str);
    }

    static void e(c cVar) {
        HashMap map = new HashMap();
        int i6 = 0;
        while (true) {
            a[] aVarArr = cVar.f7313s;
            if (i6 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i6];
            ArrayList arrayList = new ArrayList();
            int i7 = 0;
            while (true) {
                String[] strArr = aVar.f7310r;
                if (i7 >= strArr.length) {
                    break;
                }
                String[] strArrSplit = strArr[i7].split("\\.");
                byte[] bArr = new byte[strArrSplit.length];
                for (int i8 = 0; i8 < strArrSplit.length; i8++) {
                    bArr[i8] = (byte) Integer.parseInt(strArrSplit[i8]);
                }
                try {
                    arrayList.add(InetAddress.getByAddress(bArr));
                } catch (Exception e6) {
                    Log.e("OnIpAddress", e6.getMessage());
                }
                i7++;
            }
            if (!arrayList.isEmpty()) {
                map.put(aVar.f7309n, arrayList);
            }
            i6++;
        }
        if (map.isEmpty()) {
            return;
        }
        f7305b = map;
        f7306c = (cVar.f7314t * 1000) + System.currentTimeMillis();
    }

    public static boolean f(String str) {
        try {
            Response responseExecute = a().newCall(com.secret.prettyhezi.j.v(new Request.Builder().url(str).cacheControl(CacheControl.FORCE_NETWORK).post(RequestBody.create(com.secret.prettyhezi.j.f8646d, e.c(com.secret.prettyhezi.f.e(new b()), 5)))).build()).execute();
            if (responseExecute.code() != 200) {
                responseExecute.close();
                return false;
            }
            e((c) com.secret.prettyhezi.f.d(e.a(responseExecute.body().bytes(), 5), c.class));
            responseExecute.close();
            return true;
        } catch (Exception e6) {
            e6.printStackTrace();
            return false;
        }
    }
}
