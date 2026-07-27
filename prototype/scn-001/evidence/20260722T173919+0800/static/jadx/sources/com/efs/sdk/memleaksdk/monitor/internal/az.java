package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8550a = new a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bv f8551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ax f8552c;
    private final cj d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        public final az a(an anVar, ax axVar, bs bsVar, Set<? extends bc> set) {
            pn1.f(anVar, "hprofSourceProvider");
            pn1.f(axVar, "hprofHeader");
            pn1.f(set, "indexedGcRootTags");
            return new az(anVar, axVar, cj.e.a(bz.f8666a.a(anVar, axVar), axVar, bsVar, set), (byte) 0);
        }
    }

    private az(bv bvVar, ax axVar, cj cjVar) {
        this.f8551b = bvVar;
        this.f8552c = axVar;
        this.d = cjVar;
    }

    public final am a() {
        return new ay(this.f8552c, bt.f8652a.a(this.f8551b, this.f8552c), this.d);
    }

    public /* synthetic */ az(bv bvVar, ax axVar, cj cjVar, byte b2) {
        this(bvVar, axVar, cjVar);
    }
}
