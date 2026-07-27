package com.bykv.vk.component.ttvideo.log;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.utils.EngineThreadPool;
import com.bykv.vk.component.ttvideo.utils.Error;
import com.bykv.vk.component.ttvideo.utils.TTVideoEngineLog;
import com.bytedance.sdk.openadsdk.api.plugin.xt;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bykv.vk.component.ttvideo.log.a f8034a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f8036c;
    private String e;
    private String f;
    private Context j;
    private int g = 0;
    public int h = 0;
    private int i = 0;
    private long k = -2147483648L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f8035b = new f();
    private boolean d = true;

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f8037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f8038b = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f8039c;

        /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.log.d$a$a, reason: collision with other inner class name */
        class RunnableC0181a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ JSONObject f8040a;

            RunnableC0181a(a aVar, JSONObject jSONObject) {
                this.f8040a = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.instance.a(false, this.f8040a);
            }
        }

        public a(f fVar, d dVar, c cVar) {
            this.f8037a = fVar;
            this.f8039c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTVideoEngineLog.i("VideoEventLoggerV2", "AyncGetLogDataRunnable enter");
            f fVar = this.f8037a;
            if (fVar == null) {
                TTVideoEngineLog.e("VideoEventLoggerV2", "rEvent is null, return.");
                return;
            }
            JSONObject jSONObjectA = fVar.a(this.f8039c);
            Handler handler = this.f8038b;
            if (handler == null || handler.getLooper() == null) {
                TTVideoEngineLog.i("VideoEventLoggerV2", "report in child thread");
                e.instance.a(false, jSONObjectA);
            } else {
                TTVideoEngineLog.i("VideoEventLoggerV2", "report in main looper");
                this.f8038b.post(new RunnableC0181a(this, jSONObjectA));
            }
        }
    }

    public d(Context context, com.bykv.vk.component.ttvideo.log.a aVar) {
        this.f8034a = aVar;
        this.f8036c = new c(aVar, context);
        this.j = context;
    }

    private void b() {
        this.i = 0;
        this.d = true;
        this.h = 0;
        this.k = -2147483648L;
    }

    private void c() {
        String strDecode;
        StringBuilder sb;
        if (!TextUtils.isEmpty(this.e)) {
            strDecode = this.e;
        } else if (TextUtils.isEmpty(this.f)) {
            return;
        } else {
            strDecode = this.f;
        }
        try {
            strDecode = URLDecoder.decode(strDecode, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e = e;
            sb = new StringBuilder("exception:");
            sb.append(e.toString());
            TTVideoEngineLog.e("VideoEventLoggerV2", sb.toString());
        } catch (IllegalArgumentException e2) {
            e = e2;
            sb = new StringBuilder("exception:");
            sb.append(e.toString());
            TTVideoEngineLog.e("VideoEventLoggerV2", sb.toString());
        }
        int iIndexOf = strDecode.indexOf("&l=");
        if (iIndexOf > 0) {
            int iIndexOf2 = strDecode.indexOf("&", iIndexOf + 1);
            int i = iIndexOf + 3;
            this.f8035b.o = iIndexOf2 > 0 ? strDecode.substring(i, iIndexOf2) : strDecode.substring(i);
        }
    }

    private void d() {
        if (this.f8035b == null) {
            return;
        }
        TTVideoEngineLog.i("VideoEventLoggerV2", "sendEvent pt_new:" + this.f8035b.f8045b + ", mEvent:" + this.f8035b + ", eventBase:" + this.f8036c);
        if (this.f8035b.f8045b > 0 || this.k > 0) {
            int i = this.g;
            if (i > 0) {
                this.f8036c.h = i;
            }
            SharedPreferences sharedPreferencesXt = xt.xt(this.j, "VideoEventLogger", 0);
            this.f8035b.p = sharedPreferencesXt.getString("playersessionid", "");
            SharedPreferences.Editor editorEdit = sharedPreferencesXt.edit();
            editorEdit.putString("playersessionid", this.f8036c.f);
            editorEdit.apply();
            f fVar = this.f8035b;
            fVar.n = this.f8036c.f;
            fVar.h = this.h;
            String str = this.e;
            if (str != null) {
                fVar.k = str;
            }
            String str2 = this.f;
            if (str2 != null) {
                fVar.l = str2;
            }
            fVar.f8046c = fVar.f8045b;
            fVar.f8044a = this.k;
            if (fVar.e <= 0 && fVar.d > 0) {
                fVar.e = System.currentTimeMillis();
            }
            if (TextUtils.isEmpty(this.f8035b.o)) {
                c();
            }
            EngineThreadPool.a().execute(new a(this.f8035b, this, this.f8036c));
            b();
        }
    }

    private void f(int i) {
        d();
        this.f8035b = new f();
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void a() {
        if (this.i != 4) {
            this.i = 2;
            this.d = false;
            f fVar = this.f8035b;
            if (fVar.d <= 0) {
                fVar.d = System.currentTimeMillis();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    @Override // com.bykv.vk.component.ttvideo.log.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r9) {
        /*
            r8 = this;
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 5
            if (r9 == r2) goto L1c
            int r2 = r8.i
            r3 = 4
            r4 = 0
            if (r2 != r3) goto Lf
            r3 = 0
            goto L10
        Lf:
            r3 = 1
        L10:
            r5 = 3
            if (r2 != r5) goto L14
            goto L15
        L14:
            r4 = r3
        L15:
            if (r4 == 0) goto L1c
            com.bykv.vk.component.ttvideo.log.c r2 = r8.f8036c
            r2.a()
        L1c:
            boolean r2 = r8.d
            if (r2 == 0) goto L2d
            com.bykv.vk.component.ttvideo.log.f r2 = r8.f8035b
            long r3 = r2.d
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 > 0) goto L2d
            r2.f = r0
            goto L31
        L2d:
            com.bykv.vk.component.ttvideo.log.f r2 = r8.f8035b
            r2.e = r0
        L31:
            r8.f(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.component.ttvideo.log.d.a(int):void");
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void a(long j, String str) {
        this.i = 1;
        this.f8036c.a(str);
        if (this.k <= 0) {
            this.k = j;
        }
        this.d = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    @Override // com.bykv.vk.component.ttvideo.log.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bykv.vk.component.ttvideo.utils.Error r11, int r12) {
        /*
            r10 = this;
            long r0 = java.lang.System.currentTimeMillis()
            int r12 = r10.i
            r2 = 0
            r3 = 1
            r4 = 4
            if (r12 != r4) goto Ld
            r5 = 0
            goto Le
        Ld:
            r5 = 1
        Le:
            r6 = 3
            if (r12 != r6) goto L12
            goto L13
        L12:
            r2 = r5
        L13:
            r12 = 5
            r10.i = r12
            boolean r12 = r10.d
            if (r12 == 0) goto L27
            com.bykv.vk.component.ttvideo.log.f r12 = r10.f8035b
            long r5 = r12.d
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 > 0) goto L27
            r12.f = r0
            goto L44
        L27:
            java.lang.String r12 = r11.f8050c
            java.lang.String r5 = "kTTVideoErrorDomainVideoOwnPlayer"
            boolean r12 = r12.equals(r5)
            if (r12 != 0) goto L3b
            java.lang.String r12 = r11.f8050c
            java.lang.String r5 = "kTTVideoErrorDomainVideoOSPlayer"
            boolean r12 = r12.equals(r5)
            if (r12 == 0) goto L40
        L3b:
            int r12 = r10.h
            int r12 = r12 + r3
            r10.h = r12
        L40:
            com.bykv.vk.component.ttvideo.log.f r12 = r10.f8035b
            r12.e = r0
        L44:
            if (r2 == 0) goto L4b
            com.bykv.vk.component.ttvideo.log.c r12 = r10.f8036c
            r12.a()
        L4b:
            com.bykv.vk.component.ttvideo.log.f r12 = r10.f8035b
            int r0 = r11.getType()
            r12.i = r0
            com.bykv.vk.component.ttvideo.log.f r12 = r10.f8035b
            int r11 = r11.f8048a
            r12.j = r11
            r10.f(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.component.ttvideo.log.d.a(com.bykv.vk.component.ttvideo.utils.Error, int):void");
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void a(Error error, int i, int i2) {
        if (error.f8050c.equals(Error.VideoOwnPlayer) || error.f8050c.equals(Error.VideoOSPlayer)) {
            this.h++;
        }
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void a(String str) {
        if (this.f8036c == null || str == null || str.isEmpty()) {
            return;
        }
        this.f8036c.b(str);
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void a(String str, String str2) {
        this.e = str;
        c cVar = this.f8036c;
        if (cVar != null) {
            cVar.g = str;
        }
        this.f = str2;
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void b(int i) {
        this.f8035b.m = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    @Override // com.bykv.vk.component.ttvideo.log.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(int r10) {
        /*
            r9 = this;
            int r0 = r9.i
            if (r0 != 0) goto L5
            return
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            int r2 = r9.i
            r3 = 4
            r4 = 0
            if (r2 != r3) goto L11
            r3 = 0
            goto L12
        L11:
            r3 = 1
        L12:
            r5 = 3
            if (r2 != r5) goto L16
            r3 = 0
        L16:
            r9.i = r4
            boolean r2 = r9.d
            if (r2 == 0) goto L35
            com.bykv.vk.component.ttvideo.log.f r2 = r9.f8035b
            long r4 = r2.f8045b
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L35
            long r4 = r2.d
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 > 0) goto L35
            long r4 = r2.f
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 > 0) goto L39
            r2.f = r0
            goto L39
        L35:
            com.bykv.vk.component.ttvideo.log.f r2 = r9.f8035b
            r2.e = r0
        L39:
            if (r3 == 0) goto L40
            com.bykv.vk.component.ttvideo.log.c r0 = r9.f8036c
            r0.a()
        L40:
            r9.f(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.component.ttvideo.log.d.c(int):void");
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void d(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i == 10) {
            f fVar = this.f8035b;
            if (fVar.f8045b <= 0) {
                fVar.f8045b = jCurrentTimeMillis;
            }
        }
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void e(int i) {
        this.g = i;
        this.f8036c.h = i;
    }

    @Override // com.bykv.vk.component.ttvideo.log.b
    public void reset() {
        this.d = true;
        this.e = null;
        this.f = null;
        this.g = 0;
        this.h = 0;
        this.f8036c = new c(this.f8034a, this.j);
    }
}
