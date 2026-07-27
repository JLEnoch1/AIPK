package com.mob.commons.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.mob.tools.MobLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class i extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f13349c;
    private BroadcastReceiver d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f13351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f13352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f13353c;

        public a(String str) {
            this.f13351a = str;
        }

        public void a(long j) {
            this.f13352b = j;
        }

        public void a(String str) {
            this.f13353c = str;
        }

        public boolean a() {
            return this.f13352b > System.currentTimeMillis();
        }
    }

    public i(Context context) {
        super(context);
        this.f13349c = new a(com.mob.commons.a.l.a("004Cel4eEejed"));
    }

    private void e() {
        try {
            if (this.d == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(com.mob.commons.a.l.a("044d4elegemegHg^ejheehemfgWh+fdegMg]emelUkgf6ejedemgefegdffhifheihihmhjfheiffgmeifeglgefhjehj"));
                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.mob.commons.b.i.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String stringExtra;
                        ArrayList<String> stringArrayListExtra;
                        if (context == null || intent == null) {
                            return;
                        }
                        try {
                            boolean zContains = false;
                            if (intent.getIntExtra(com.mob.commons.a.l.a("016Qel]kgfDffedfhelWj[ejfgfdhd=he@fk"), 0) == 2 && (stringArrayListExtra = intent.getStringArrayListExtra(com.mob.commons.a.l.a("017+el^kgf;ffedhm_ed_fi e7fkRgZgfejgjJj"))) != null) {
                                zContains = stringArrayListExtra.contains(context.getPackageName());
                            }
                            if (zContains && (stringExtra = intent.getStringExtra(com.mob.commons.a.l.a("0108el1kgfSffedgdfd1kg"))) != null && stringExtra.equals(com.mob.commons.a.l.a("004IelVeYejed"))) {
                                i.this.f13349c.a(0L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
                this.d = broadcastReceiver;
                if (Build.VERSION.SDK_INT < 33) {
                    this.f13342a.registerReceiver(broadcastReceiver, intentFilter, com.mob.commons.a.l.a("048d2elegemegHgIejheehemfgNh6fdeg+g2emel8kgf6ejedem(kgNekegejgjgjejelSfOemhihmhjfheiffgmeifeglgefhjehj"), null);
                } else {
                    this.f13342a.registerReceiver(broadcastReceiver, intentFilter, com.mob.commons.a.l.a("048dSelegemeg1gCejheehemfg.hYfdeg>gVemelMkgf=ejedemNkgEekegejgjgjejelLfQemhihmhjfheiffgmeifeglgefhjehj"), null, 4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.mob.commons.b.h
    public synchronized String d() {
        Context context = this.f13342a;
        if (context == null) {
            return null;
        }
        return a(context.getApplicationContext(), this.f13349c, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x007e A[EXC_TOP_SPLITTER, PHI: r9
      0x007e: PHI (r9v3 android.database.Cursor) = (r9v2 android.database.Cursor), (r9v6 android.database.Cursor) binds: [B:36:0x008b, B:30:0x007c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String a(Context context, a aVar, boolean z) {
        Cursor cursorQuery;
        String string;
        if (aVar == null) {
            return null;
        }
        if (!z && aVar.a()) {
            return aVar.f13353c;
        }
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse(com.mob.commons.a.l.a("036d9elHfjgfjlmmdAelegemeg>g_ejheehemfg%h;fdeg(g;emelMkgf<ejedgjedfiEm")), null, null, new String[]{aVar.f13351a}, null);
        } catch (Throwable th) {
            th = th;
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable unused) {
                }
            }
            return null;
        }
        try {
            cursorQuery.moveToFirst();
            int columnIndex = cursorQuery.getColumnIndex(com.mob.commons.a.l.a("005>eeHehTeh!g"));
            if (columnIndex >= 0) {
                string = cursorQuery.getString(columnIndex);
                aVar.a(string);
            } else {
                string = null;
            }
            if (!z) {
                int columnIndex2 = cursorQuery.getColumnIndex(com.mob.commons.a.l.a("007g(fjZkRejek*g ed"));
                if (columnIndex2 >= 0) {
                    aVar.a(cursorQuery.getLong(columnIndex2));
                }
                int columnIndex3 = cursorQuery.getColumnIndex(com.mob.commons.a.l.a("004dVeled(g"));
                if (columnIndex3 >= 0 && cursorQuery.getInt(columnIndex3) != 1000) {
                    e();
                }
            }
            try {
                cursorQuery.close();
            } catch (Throwable unused2) {
            }
            return string;
        } catch (Throwable th2) {
            th = th2;
            try {
                MobLog.getInstance().d(th);
                if (cursorQuery != null) {
                }
                return null;
            } catch (Throwable th3) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th3;
            }
        }
    }
}
