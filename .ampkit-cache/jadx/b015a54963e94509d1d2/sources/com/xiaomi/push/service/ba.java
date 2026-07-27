package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.co;
import com.xiaomi.push.cr;
import com.xiaomi.push.cs;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.ew;
import com.xiaomi.push.fl;
import com.xiaomi.push.gn;
import com.xiaomi.push.gx;
import com.xiaomi.push.gz;
import com.xiaomi.push.service.bi;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class ba extends bi.a implements cs.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f19774a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f1065a;

    static class a implements cs.b {
        a() {
        }

        @Override // com.xiaomi.push.cs.b
        public String a(String str) throws IOException {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("sdkver", String.valueOf(43));
            builderBuildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            builderBuildUpon.appendQueryParameter("os", gn.a(Build.MODEL + Constants.COLON_SEPARATOR + Build.VERSION.INCREMENTAL));
            builderBuildUpon.appendQueryParameter("mi", String.valueOf(com.xiaomi.push.t.a()));
            String string = builderBuildUpon.toString();
            com.xiaomi.channel.commonutils.logger.b.c("fetch bucket from : " + string);
            URL url = new URL(string);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = com.xiaomi.push.bg.a(com.xiaomi.push.t.m774a(), url);
                gz.a(url.getHost() + Constants.COLON_SEPARATOR + port, (int) (System.currentTimeMillis() - jCurrentTimeMillis), null);
                return strA;
            } catch (IOException e) {
                gz.a(url.getHost() + Constants.COLON_SEPARATOR + port, -1, e);
                throw e;
            }
        }
    }

    static class b extends cs {
        protected b(Context context, cr crVar, cs.b bVar, String str) {
            super(context, crVar, bVar, str);
        }

        @Override // com.xiaomi.push.cs
        protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
            try {
                if (gx.m501a().m506a()) {
                    str2 = bi.m750a();
                }
                return super.a(arrayList, str, str2, z);
            } catch (IOException e) {
                gz.a(0, ew.GSLB_ERR.a(), 1, null, com.xiaomi.push.bg.c(cs.f19353a) ? 1 : 0);
                throw e;
            }
        }
    }

    ba(XMPushService xMPushService) {
        this.f1065a = xMPushService;
    }

    public static void a(XMPushService xMPushService) {
        ba baVar = new ba(xMPushService);
        bi.a().a(baVar);
        synchronized (cs.class) {
            cs.a(baVar);
            cs.a(xMPushService, null, new a(), "0", "push", "2.2");
        }
    }

    @Override // com.xiaomi.push.cs.a
    public cs a(Context context, cr crVar, cs.b bVar, String str) {
        return new b(context, crVar, bVar, str);
    }

    @Override // com.xiaomi.push.service.bi.a
    public void a(dt.a aVar) {
    }

    @Override // com.xiaomi.push.service.bi.a
    public void a(du.b bVar) {
        co coVarB;
        boolean z;
        if (bVar.m353b() && bVar.m352a() && System.currentTimeMillis() - this.f19774a > 3600000) {
            com.xiaomi.channel.commonutils.logger.b.m148a("fetch bucket :" + bVar.m352a());
            this.f19774a = System.currentTimeMillis();
            cs csVarA = cs.a();
            csVarA.m310a();
            csVarA.m313b();
            fl flVarM699a = this.f1065a.m699a();
            if (flVarM699a == null || (coVarB = csVarA.b(flVarM699a.m456a().c())) == null) {
                return;
            }
            ArrayList<String> arrayListM298a = coVarB.m298a();
            Iterator<String> it = arrayListM298a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                } else if (it.next().equals(flVarM699a.mo457a())) {
                    z = false;
                    break;
                }
            }
            if (!z || arrayListM298a.isEmpty()) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("bucket changed, force reconnect");
            this.f1065a.a(0, (Exception) null);
            this.f1065a.a(false);
        }
    }
}
