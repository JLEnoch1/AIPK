package com.secret.prettyhezi.Server;

import android.os.AsyncTask;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.OuiCrGxF;
import com.secret.prettyhezi.Server.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7329a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g.b f7332d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f7330b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7333e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.secret.prettyhezi.e f7334f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7335g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7336h = 0;

    private class b extends AsyncTask {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
        
            r3 = ((com.secret.prettyhezi.Server.g.b) r18.f7337a.f7330b.get(0)).delay;
            r6 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        
            if (r13 >= r18.f7337a.f7330b.size()) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
        
            r1 = ((com.secret.prettyhezi.Server.g.b) r18.f7337a.f7330b.get(r13)).delay;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
        
            if (r1 <= 0) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x009f, code lost:
        
            if (r3 == (-1)) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
        
            if (r1 >= r3) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a5, code lost:
        
            r3 = r1;
            r6 = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00a7, code lost:
        
            r13 = r13 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00aa, code lost:
        
            r1 = r18.f7337a;
            r1.f7332d = (com.secret.prettyhezi.Server.g.b) r1.f7330b.get(r6);
            r18.f7337a.f7333e = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
        
            return java.lang.Long.valueOf(r3);
         */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Long doInBackground(Void... voidArr) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j6 = 99999999;
            int i6 = 10000;
            int i7 = 0;
            while (true) {
                int i8 = 1;
                if (i7 >= x.this.f7330b.size()) {
                    break;
                }
                g.b bVar = (g.b) x.this.f7330b.get(i7);
                long j7 = bVar.disableTime;
                int i9 = i7;
                if (j7 > 0) {
                    if (j7 < jCurrentTimeMillis) {
                        bVar.disableTime = 0L;
                    } else {
                        bVar.delay = 10000L;
                        bVar.detected = true;
                        i7 = i9 + 1;
                    }
                }
                x xVar = x.this;
                if (xVar.f7331c && bVar.sort < i6 && j6 < 10000) {
                    break;
                }
                i6 = bVar.sort;
                long jH = x.h(bVar.api_url, xVar.f7329a);
                bVar.delay = jH;
                bVar.detected = true;
                if (jH != -1 && jH < j6) {
                    if (jH < 2000) {
                        x xVar2 = x.this;
                        xVar2.f7332d = bVar;
                        xVar2.f7333e = jH;
                        return Long.valueOf(jH);
                    }
                    j6 = jH;
                }
                i7 = i9 + 1;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Long l6) {
            x xVar = x.this;
            long j6 = xVar.f7333e;
            xVar.f7335g = false;
            if (xVar.f7329a == 1) {
                v.n(OuiCrGxF.i1(xVar.f7332d.api_url));
            }
            x xVar2 = x.this;
            com.secret.prettyhezi.e eVar = xVar2.f7334f;
            if (eVar != null) {
                eVar.a(xVar2.f7333e <= 0 ? -1 : 0);
            }
        }
    }

    private class c extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g.b f7338a;

        c(g.b bVar) {
            this.f7338a = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long doInBackground(Void... voidArr) {
            return Long.valueOf(x.h(this.f7338a.api_url, x.this.f7329a));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Long l6) {
            long jLongValue = l6.longValue();
            x.this.j(this.f7338a, jLongValue);
            x xVar = x.this;
            xVar.f7336h--;
            if (jLongValue != -1) {
                long j6 = xVar.f7333e;
                if (j6 == -1 || jLongValue < j6) {
                    xVar.f7332d = this.f7338a;
                    xVar.f7333e = jLongValue;
                    x.i(this.f7338a.api_url + " min:" + x.this.f7333e, x.this.f7329a);
                }
            }
            x xVar2 = x.this;
            if (xVar2.f7336h == 0) {
                long j7 = xVar2.f7333e;
            }
        }
    }

    public x(int i6) {
        this.f7331c = false;
        this.f7332d = null;
        this.f7329a = i6;
        if (MainApplication.f6868r.k() != null) {
            for (g.b bVar : MainApplication.f6868r.k().apiserves) {
                if (bVar.type == i6) {
                    this.f7330b.add(bVar);
                    if (bVar.sort != 0) {
                        this.f7331c = true;
                    }
                }
            }
        }
        if (!this.f7331c && this.f7330b.size() > 1) {
            for (int i7 = 0; i7 < 5; i7++) {
                int iRandom = ((int) (Math.random() * 100.0d)) % this.f7330b.size();
                int iRandom2 = ((int) (Math.random() * 100.0d)) % this.f7330b.size();
                if (iRandom != iRandom2) {
                    Collections.swap(this.f7330b, iRandom, iRandom2);
                }
            }
        }
        if (this.f7330b.size() == 1) {
            this.f7332d = (g.b) this.f7330b.get(0);
        }
    }

    public static long h(String str, int i6) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i6 == 1 ? "/echo/json" : "/echo.js");
        String string = sb.toString();
        if (!string.startsWith("http")) {
            string = "http://" + string;
        }
        long jA = com.secret.prettyhezi.j.a(string);
        i(string + " " + jA, i6);
        return jA;
    }

    public static void i(String str, int i6) {
    }

    public String a() {
        g.b bVar = this.f7332d;
        if (bVar == null && !this.f7330b.isEmpty()) {
            bVar = (g.b) this.f7330b.get(0);
        }
        if (bVar != null) {
            return bVar.api_url;
        }
        return null;
    }

    public String b(int i6) {
        g.b bVar = this.f7332d;
        int i7 = 0;
        if (bVar == null && !this.f7330b.isEmpty()) {
            bVar = (g.b) this.f7330b.get(0);
        }
        if (bVar == null) {
            return null;
        }
        if (i6 >= 0 && bVar.cdns != null) {
            while (true) {
                g.c[] cVarArr = bVar.cdns;
                if (i7 >= cVarArr.length) {
                    break;
                }
                g.c cVar = cVarArr[i7];
                if (i6 == cVar.type) {
                    return cVar.api_url;
                }
                i7++;
            }
        }
        return bVar.api_url;
    }

    public void c(com.secret.prettyhezi.e eVar) {
        this.f7334f = eVar;
    }

    public void d() {
        e(true);
    }

    public void e(boolean z5) {
        boolean z6;
        if (this.f7335g) {
            return;
        }
        if (this.f7330b.size() < 2) {
            if (this.f7334f != null) {
                this.f7332d = (g.b) this.f7330b.get(0);
                this.f7334f.a(0);
                return;
            }
            return;
        }
        if (!z5) {
            Iterator it = this.f7330b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z6 = false;
                    break;
                }
                g.b bVar = (g.b) it.next();
                long j6 = bVar.disableTime;
                if (j6 > 0 && j6 < System.currentTimeMillis()) {
                    bVar.disableTime = 0L;
                    z6 = true;
                    break;
                }
            }
            if (!z6 && (!this.f7331c || this.f7332d.equals(((g.b) this.f7330b.get(0)).api_url))) {
                return;
            }
        }
        this.f7335g = true;
        g();
        new b().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void f() {
        g();
        this.f7336h = this.f7330b.size();
        Iterator it = this.f7330b.iterator();
        while (it.hasNext()) {
            new c((g.b) it.next()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public void g() {
        this.f7333e = -1L;
        for (g.b bVar : this.f7330b) {
            bVar.detected = false;
            bVar.delay = -1L;
        }
    }

    void j(g.b bVar, long j6) {
        bVar.delay = j6;
        bVar.detected = true;
    }
}
