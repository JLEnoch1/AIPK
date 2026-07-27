package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
public final class al extends bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8457a = new a(0);
    private static final long serialVersionUID = 524928276700576863L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<bg> f8458c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al(List<bg> list) {
        super((byte) 0);
        pn1.f(list, "leakTraces");
        this.f8458c = list;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bf
    public String a() {
        return ((bg) CollectionsKt___CollectionsKt.M(c())).c();
    }

    public String b() {
        bg bgVar = (bg) CollectionsKt___CollectionsKt.M(c());
        bk bkVar = (bk) SequencesKt___SequencesKt.p(bgVar.b());
        if (bkVar != null) {
            String str = bkVar.f8624a.a() + "." + bkVar.c();
            if (str != null) {
                return str;
            }
        }
        return bgVar.f8606c.f8614b;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bf
    public List<bg> c() {
        return this.f8458c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof al) && pn1.a(c(), ((al) obj).c());
        }
        return true;
    }

    public int hashCode() {
        List<bg> listC = c();
        if (listC != null) {
            return listC.hashCode();
        }
        return 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bf
    public String toString() {
        return super.toString();
    }
}
