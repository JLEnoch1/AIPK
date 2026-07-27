package com.mob.commons.b;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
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
    */
    public String a(int i) {
        Cursor cursorQuery;
        String strB = b(i);
        if (strB == null) {
            return null;
        }
        try {
            cursorQuery = this.f13342a.getContentResolver().query(Uri.parse(strB), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(com.mob.commons.l.a("005$ff)fiBfi]h")));
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused) {
                        }
                        try {
                            c(i);
                        } catch (Throwable unused2) {
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        MobLog.getInstance().d(th);
                        if (cursorQuery != null) {
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        try {
            c(i);
        } catch (Throwable unused4) {
        }
        return null;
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
