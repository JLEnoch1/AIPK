package com.beizi.ad.internal.f;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import com.beizi.ad.internal.e;
import com.beizi.ad.internal.h;
import com.beizi.ad.internal.h.f;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.h.r;
import com.beizi.ad.internal.h.x;
import com.beizi.ad.internal.k;
import com.beizi.ad.lance.a.l;
import com.beizi.ad.lance.a.m;
import com.beizi.ad.lance.a.q;
import com.beizi.ad.model.a;
import com.beizi.ad.model.c;
import com.beizi.ad.model.e;
import com.beizi.ad.model.f;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class a extends AsyncTask<Void, Integer, c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f6528b = new c(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f6529c = f.a("emulator");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SoftReference<com.beizi.ad.internal.f> f6530a;
    private final Set<String> d;
    private final Bundle e;
    private final Set<String> f;
    private Date g;
    private String h;
    private int i;
    private boolean j;
    private String k;
    private int l;
    private boolean m;

    /* JADX INFO: renamed from: com.beizi.ad.internal.f.a$a, reason: collision with other inner class name */
    public static final class C0131a {
        private Date d;
        private String e;
        private String h;
        private boolean j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashSet<String> f6531a = new HashSet<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f6532b = new Bundle();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HashSet<String> f6533c = new HashSet<>();
        private int f = -1;
        private boolean g = false;
        private int i = -1;

        public void a(String str) {
            this.f6533c.add(str);
        }

        public com.beizi.ad.b.a a() {
            return new com.beizi.ad.b.a(this.d, this.f, this.f6531a, false);
        }
    }

    protected a() {
        this.d = new HashSet();
        this.e = null;
        this.f = new HashSet();
    }

    private boolean b(int i) {
        return i == 200;
    }

    public void a(com.beizi.ad.internal.f fVar) {
        this.f6530a = new SoftReference<>(fVar);
        e eVarC = fVar.c();
        if (eVarC == null || eVarC.b() == null) {
            a(0);
            cancel(true);
        } else {
            if (d.a(eVarC.b().getApplicationContext()).b(eVarC.b())) {
                return;
            }
            a(2);
            cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    @TargetApi(11)
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onCancelled(c cVar) {
        super.onCancelled(cVar);
    }

    public a(C0131a c0131a) {
        this.g = c0131a.d;
        this.h = c0131a.e;
        this.i = c0131a.f;
        this.d = Collections.unmodifiableSet(c0131a.f6531a);
        this.e = c0131a.f6532b;
        this.f = Collections.unmodifiableSet(c0131a.f6533c);
        this.j = c0131a.g;
        this.k = c0131a.h;
        this.l = c0131a.i;
        this.m = c0131a.j;
    }

    private void a(int i) {
        com.beizi.ad.internal.f fVar = this.f6530a.get();
        if (fVar != null) {
            fVar.a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c doInBackground(Void... voidArr) {
        e eVarC;
        com.beizi.ad.internal.f fVar = this.f6530a.get();
        if (fVar == null || (eVarC = fVar.c()) == null) {
            return null;
        }
        try {
            boolean z = eVarC.i() == k.PREFETCH;
            h hVarA = h.a();
            com.beizi.ad.internal.h.a aVarA = com.beizi.ad.internal.h.a.a();
            e.a aVarA2 = new e.a.C0150a().a(aVarA.d()).j(aVarA.e()).l(aVarA.w()).m(aVarA.x()).n(aVarA.b()).b("").c(aVarA.r()).a(f.e.PLATFORM_ANDROID).a(aVarA.n()).d(aVarA.s()).e(aVarA.t()).f(aVarA.u()).g(aVarA.g()).h(aVarA.h()).i(aVarA.v()).k(aVarA.f()).o(aVarA.k()).a(aVarA.m()).p(aVarA.p()).q(aVarA.q()).r(aVarA.o()).s(aVarA.i()).t(aVarA.j()).u(aVarA.l()).v(aVarA.c()).a(h.a().o()).w(aVarA.D()).x(aVarA.E()).a();
            r rVarA = r.a();
            rVarA.d();
            e.c.a aVar = new e.c.a();
            aVar.a(rVarA.b());
            aVar.a(rVarA.c());
            if (!TextUtils.isEmpty(rVarA.f6641b) && !TextUtils.isEmpty(rVarA.f6642c)) {
                aVar.a(new e.b.a().b(rVarA.f6642c).a(rVarA.f6641b).c(rVarA.d).a(rVarA.e).a());
            }
            a.b.C0146a c0146aC = new a.b.C0146a().a(aVarA.z()).a(f.i.SRC_APP).c(aVarA.y()).a(z ? f.g.REQ_WIFI_PRELOAD : f.g.REQ_AD).a(q.c()).b(hVarA.d()).a(aVarA2).a(aVar.a()).d(aVarA.C()).b(aVarA.A()).c(aVarA.B());
            if (z) {
                for (String str : h.a().k()) {
                    if (!o.a(str)) {
                        c0146aC.a(new a.C0144a.C0145a().a(str).c(eVarC.a()).a());
                    }
                }
            } else {
                c0146aC.a(new a.C0144a.C0145a().a(eVarC.c()).c(eVarC.a()).b(eVarC.k()).a());
            }
            a.b bVarA = c0146aC.a();
            byte[] bytes = com.beizi.ad.lance.a.a.a(l.a(), bVarA.toString()).getBytes();
            m.d("lance", "sdkRequest:" + bVarA.toString());
            String strL = h.a().l();
            m.d("lance", "getRequestBaseUrl:" + strL);
            HttpURLConnection httpURLConnectionA = a(new URL(strL));
            a(httpURLConnectionA, bytes);
            httpURLConnectionA.connect();
            if (!b(httpURLConnectionA.getResponseCode())) {
                return f6528b;
            }
            httpURLConnectionA.getContentLength();
            InputStream inputStream = httpURLConnectionA.getInputStream();
            String strA = c.l.a(inputStream);
            inputStream.close();
            return new c(strA, httpURLConnectionA.getHeaderFields(), eVarC.i());
        } catch (IOException unused) {
            return f6528b;
        } catch (IllegalArgumentException unused2) {
            return f6528b;
        } catch (SecurityException unused3) {
            return f6528b;
        } catch (MalformedURLException unused4) {
            return f6528b;
        } catch (Exception e) {
            e.printStackTrace();
            return f6528b;
        }
    }

    private HttpURLConnection a(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("POST");
        return httpURLConnection;
    }

    private void a(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setRequestProperty("User-Agent", h.a().e);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        String strA = x.a();
        if (!TextUtils.isEmpty(strA)) {
            httpURLConnection.setRequestProperty("Cookie", strA);
        }
        httpURLConnection.setRequestProperty("Connect-Length", Integer.toString(bArr.length));
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.flush();
        outputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(c cVar) {
        if (cVar == null) {
            a(2);
            return;
        }
        if (cVar.i()) {
            a(2);
            return;
        }
        com.beizi.ad.internal.f fVar = this.f6530a.get();
        if (fVar != null) {
            fVar.a(cVar);
        }
    }
}
