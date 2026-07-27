package com.efs.sdk.net.a.a;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.NetManager;
import com.efs.sdk.net.a.a.f;
import com.huawei.hms.utils.FileUtil;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f8886a = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f8887c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f8888b = new b();

    private g() {
    }

    public static g b() {
        if (f8887c == null) {
            f8887c = new g();
        }
        return f8887c;
    }

    @Override // com.efs.sdk.net.a.a.f
    public final void a(f.b bVar) {
        String str;
        Log.d("NetTrace-Interceptor", "request will be sent");
        b bVar2 = this.f8888b;
        try {
            String strA = bVar.a();
            bVar2.f8878a.put(bVar.a(), Long.valueOf(System.currentTimeMillis()));
            Log.i("NetTrace-Interceptor", "save request");
            com.efs.sdk.net.a.c cVarA = com.efs.sdk.net.a.a.a().a(strA);
            String strB = bVar.b();
            if (!TextUtils.isEmpty(strB)) {
                cVarA.d = strB;
            }
            cVarA.e = bVar.c();
            HashMap map = new HashMap();
            int iE = bVar.e();
            for (int i = 0; i < iE; i++) {
                map.put(bVar.a(i), bVar.b(i));
            }
            if (NetManager.getNetConfigManager().getNetRequestHeaderCollectState()) {
                cVarA.f = map;
            }
            cVarA.g = b.a(bVar);
            if (NetManager.getNetConfigManager().getNetRequestBodyCollectState()) {
                String str2 = cVarA.e;
                if ((str2 == null || !str2.equalsIgnoreCase("get")) && (str = cVarA.e) != null && str.equalsIgnoreCase("post") && cVarA.g < FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) {
                    if (map.containsKey("Content-Type") || map.containsKey("content-type")) {
                        String str3 = (String) map.get("Content-Type");
                        if (TextUtils.isEmpty(str3)) {
                            str3 = (String) map.get("content-type");
                        }
                        if (str3 != null) {
                            if (str3.contains("application/json") || str3.contains(Headers.VALUE_APPLICATION_URLENCODED)) {
                                cVarA.h = new String(bVar.d());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.efs.sdk.net.a.a.f
    public final void a(f.d dVar) {
        Log.d("NetTrace-Interceptor", "response headers received");
        b bVar = this.f8888b;
        Log.i("NetTrace-Interceptor", "save response");
        String strA = dVar.a();
        if (bVar.f8878a != null) {
            com.efs.sdk.net.a.c cVarA = com.efs.sdk.net.a.a.a().a(strA);
            cVarA.i = dVar.b();
            try {
                if (NetManager.getNetConfigManager().getNetResponseHeaderCollectState()) {
                    HashMap map = new HashMap();
                    int iE = dVar.e();
                    for (int i = 0; i < iE; i++) {
                        map.put(dVar.a(i), dVar.b(i));
                    }
                    cVarA.l = map;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.efs.sdk.net.a.a.f
    public final InputStream a(String str, String str2, String str3, InputStream inputStream) {
        Log.d("NetTrace-Interceptor", "interpret response stream");
        return b.a(str, str2, str3, inputStream);
    }

    @Override // com.efs.sdk.net.a.a.f
    public final void a() {
        Log.d("NetTrace-Interceptor", "data sent");
    }
}
