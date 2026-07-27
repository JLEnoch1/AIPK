package com.mob.mgs.impl;

import android.text.TextUtils;
import com.mob.tools.network.NetCommunicator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f13697a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile String f13699c;
    private volatile boolean e;
    private volatile String f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f13698b = false;
    private byte[] d = new byte[0];

    private f() {
    }

    public void b() {
        if (this.f13698b) {
            e.a().a("MgsGlobal already initialized");
        } else {
            new h() { // from class: com.mob.mgs.impl.f.1
                @Override // com.mob.tools.utils.j
                protected void a() throws Throwable {
                    e.a().a("MgsGlobal init: start");
                    f.this.f();
                    f.this.f13698b = true;
                    e.a().a("MgsGlobal init: done");
                }
            }.start();
        }
    }

    public String c() {
        if (TextUtils.isEmpty(this.f13699c)) {
            e.a().b("WARNING: getDuidQuick got null!");
        }
        return this.f13699c;
    }

    public boolean d() {
        return this.e;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        HashMap<String, Object> mapB;
        if (TextUtils.isEmpty(this.f13699c)) {
            synchronized (this.d) {
                if (TextUtils.isEmpty(this.f13699c) && (mapB = com.mob.commons.e.b(null)) != null) {
                    this.f13699c = (String) mapB.get(NetCommunicator.KEY_DUID);
                    this.e = ((Boolean) mapB.get(NetCommunicator.KEY_IS_MODIFIED)).booleanValue();
                    this.f = (String) mapB.get(NetCommunicator.KEY_DUID_PREVIOUS);
                    e.a().a("MC Global -> duid: " + this.f13699c + ", duidPre: " + this.f + ", isModified: " + this.e);
                }
            }
        }
        return this.f13699c;
    }

    public static f a() {
        if (f13697a == null) {
            synchronized (f.class) {
                if (f13697a == null) {
                    f13697a = new f();
                }
            }
        }
        return f13697a;
    }
}
