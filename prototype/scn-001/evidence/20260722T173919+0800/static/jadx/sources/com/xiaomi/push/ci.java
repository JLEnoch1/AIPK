package com.xiaomi.push;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.push.cg;

/* JADX INFO: loaded from: classes5.dex */
class ci implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19343a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ cg.a f330a;

    ci(cg.a aVar, Context context) {
        this.f330a = aVar;
        this.f19343a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                sQLiteDatabaseA = this.f330a.a();
                if (sQLiteDatabaseA != null && sQLiteDatabaseA.isOpen()) {
                    sQLiteDatabaseA.beginTransaction();
                    this.f330a.a(this.f19343a, sQLiteDatabaseA);
                    sQLiteDatabaseA.setTransactionSuccessful();
                }
                if (sQLiteDatabaseA != null) {
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Exception e) {
                        e = e;
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                    }
                }
                ce ceVar = this.f330a.f321a;
                if (ceVar != null) {
                    ceVar.close();
                }
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
                if (sQLiteDatabaseA != null) {
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Exception e3) {
                        e = e3;
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                    }
                }
                ce ceVar2 = this.f330a.f321a;
                if (ceVar2 != null) {
                    ceVar2.close();
                }
            }
            this.f330a.a(this.f19343a);
        } catch (Throwable th) {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Exception e4) {
                    com.xiaomi.channel.commonutils.logger.b.a(e4);
                    this.f330a.a(this.f19343a);
                    throw th;
                }
            }
            ce ceVar3 = this.f330a.f321a;
            if (ceVar3 != null) {
                ceVar3.close();
            }
            this.f330a.a(this.f19343a);
            throw th;
        }
    }
}
