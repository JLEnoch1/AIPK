package com.xiaomi.push;

import com.xiaomi.push.db;
import com.xiaomi.push.db.c;
import java.io.File;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
class dc extends db.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19371a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ db f367a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    File f368a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f369a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Date f370a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19372b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    final /* synthetic */ Date f372b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    dc(db dbVar, int i, Date date, Date date2, String str, String str2, boolean z) {
        super();
        this.f367a = dbVar;
        this.f19371a = i;
        this.f370a = date;
        this.f372b = date2;
        this.f369a = str;
        this.f19372b = str2;
        this.f371a = z;
    }

    @Override // com.xiaomi.push.db.b, com.xiaomi.push.al.b
    public void b() {
        if (aa.d()) {
            try {
                File file = new File(this.f367a.f360a.getExternalFilesDir(null) + "/.logcache");
                file.mkdirs();
                if (file.isDirectory()) {
                    da daVar = new da();
                    daVar.a(this.f19371a);
                    this.f368a = daVar.a(this.f367a.f360a, this.f370a, this.f372b, file);
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.xiaomi.push.al.b
    /* JADX INFO: renamed from: c */
    public void mo322c() {
        File file = this.f368a;
        if (file != null && file.exists()) {
            this.f367a.f361a.add(this.f367a.new c(this.f369a, this.f19372b, this.f368a, this.f371a));
        }
        this.f367a.a(0L);
    }
}
