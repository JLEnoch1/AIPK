package com.mob.commons.b;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.text.TextUtils;
import com.mob.commons.C0759r;
import com.mob.commons.b.h;
import com.mob.tools.MobLog;

/* JADX INFO: loaded from: classes4.dex */
public class p extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f13357c;
    private String d;

    private static class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p f13359b;

        public a(p pVar, int i) {
            super(null);
            this.f13358a = i;
            this.f13359b = pVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            p pVar = this.f13359b;
            if (pVar != null) {
                pVar.a(z, this.f13358a);
            }
        }
    }

    public p(Context context) {
        super(context);
        this.f13357c = null;
        this.d = "100215079";
        if (!TextUtils.isEmpty(C0759r.j)) {
            this.d = C0759r.j;
        }
        MobLog.getInstance().d("oamt vivo appid: " + this.d, new Object[0]);
    }

    private void c(int i) {
        if (i == 0 && this.f13357c == null) {
            this.f13357c = new a(this, 0);
            this.f13342a.getContentResolver().registerContentObserver(Uri.parse(b(0)), true, this.f13357c);
        }
    }

    @Override // com.mob.commons.b.h
    protected h.b b() {
        h.b bVar = new h.b();
        bVar.f13348a = a(0);
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x003b A[EXC_TOP_SPLITTER, PHI: r0
      0x003b: PHI (r0v3 android.database.Cursor) = (r0v2 android.database.Cursor), (r0v5 android.database.Cursor) binds: [B:22:0x004b, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(int r9) {
        /*
            r8 = this;
            java.lang.String r0 = r8.b(r9)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            android.net.Uri r3 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L42
            android.content.Context r0 = r8.f13342a     // Catch: java.lang.Throwable -> L42
            android.content.ContentResolver r2 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L42
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L39
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L39
            java.lang.String r2 = "005$ff)fiBfi]h"
            java.lang.String r2 = com.mob.commons.l.a(r2)     // Catch: java.lang.Throwable -> L37
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L37
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L37
            r0.close()     // Catch: java.lang.Throwable -> L33
        L33:
            r8.c(r9)     // Catch: java.lang.Throwable -> L36
        L36:
            return r1
        L37:
            r2 = move-exception
            goto L44
        L39:
            if (r0 == 0) goto L3e
        L3b:
            r0.close()     // Catch: java.lang.Throwable -> L3e
        L3e:
            r8.c(r9)     // Catch: java.lang.Throwable -> L4e
            goto L4e
        L42:
            r2 = move-exception
            r0 = r1
        L44:
            com.mob.tools.log.NLog r3 = com.mob.tools.MobLog.getInstance()     // Catch: java.lang.Throwable -> L4f
            r3.d(r2)     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L3e
            goto L3b
        L4e:
            return r1
        L4f:
            r1 = move-exception
            if (r0 == 0) goto L55
            r0.close()     // Catch: java.lang.Throwable -> L55
        L55:
            r8.c(r9)     // Catch: java.lang.Throwable -> L58
        L58:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.b.p.a(int):java.lang.String");
    }

    private String b(int i) {
        if (i == 0) {
            return com.mob.commons.l.a("051eBfm,gkhgkmnneIfmfhfnfffkfffmfnfffhhkfnggfeinflfmfffkfe:h^fl2n3ggfe=hgk)fkghfk@h!flggfe4n1ijhfgghn");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, int i) {
        try {
            String strA = a(i);
            if (i == 0) {
                a(strA);
            }
        } catch (Throwable unused) {
        }
    }
}
