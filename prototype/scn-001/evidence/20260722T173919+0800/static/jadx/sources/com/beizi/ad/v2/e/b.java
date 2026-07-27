package com.beizi.ad.v2.e;

import android.text.TextUtils;
import com.beizi.ad.internal.h;
import com.beizi.ad.internal.h.r;
import com.beizi.ad.internal.h.x;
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
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private boolean a(int i) {
        return i == 200;
    }

    private byte[] b(com.beizi.ad.model.b bVar) {
        String strA = a(bVar);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return strA.getBytes();
    }

    public void a(com.beizi.ad.model.b bVar, a aVar) {
        if (bVar == null || aVar == null) {
            return;
        }
        try {
            String strL = h.a().l();
            m.d("lance", "getRequestBaseUrl:" + strL);
            HttpURLConnection httpURLConnectionA = a(new URL(strL));
            byte[] bArrB = b(bVar);
            if (bArrB == null) {
                aVar.a(4);
                return;
            }
            a(httpURLConnectionA, bArrB);
            httpURLConnectionA.connect();
            if (!a(httpURLConnectionA.getResponseCode())) {
                aVar.a(2);
                return;
            }
            InputStream inputStream = httpURLConnectionA.getInputStream();
            String strA = c.l.a(inputStream);
            inputStream.close();
            if (TextUtils.isEmpty(strA)) {
                aVar.a(3);
            } else {
                aVar.a(strA);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String a(com.beizi.ad.model.b bVar) {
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
        a.b.C0146a c0146aC = new a.b.C0146a().a(aVarA.z()).a(f.i.SRC_APP).a(f.g.REQ_AD).a(q.c()).b(hVarA.d()).a(aVarA2).a(aVar.a()).c(aVarA.y()).d(aVarA.C()).b(aVarA.A()).c(aVarA.B());
        a.C0144a.C0145a c0145a = new a.C0144a.C0145a();
        if (bVar != null) {
            c0145a.a(bVar.a());
            c0145a.c(bVar.c());
            if (bVar.b()) {
                c0145a.a(1);
            } else {
                c0145a.a(0);
            }
            c0145a.a(bVar.d());
        }
        c0146aC.a(c0145a.a());
        a.b bVarA = c0146aC.a();
        String strA = com.beizi.ad.lance.a.a.a(l.a(), bVarA.toString());
        m.d("lance", "sdkRequest:" + bVarA.toString());
        return strA;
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

    public String a(String str, boolean z) {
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
        a.b.C0146a c0146aC = new a.b.C0146a().a(aVarA.z()).a(f.i.SRC_APP).a(f.g.REQ_AD).a(q.c()).a(aVarA2).a(aVar.a()).c(aVarA.y()).d(aVarA.C()).b(aVarA.A()).c(aVarA.B());
        c0146aC.a(new a.C0144a.C0145a().c(str).a(z ? 1 : 0).a());
        a.b bVarA = c0146aC.a();
        String strA = com.beizi.ad.lance.a.a.a(l.a(), bVarA.toString());
        m.d("lance", "sdkRequest:" + bVarA.toString());
        return strA;
    }
}
