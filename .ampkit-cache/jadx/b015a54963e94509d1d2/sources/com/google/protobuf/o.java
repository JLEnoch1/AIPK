package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f11746b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile o f11747c;
    static final o d = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, GeneratedMessageLite.e<?, ?>> f11748a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f11749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11750b;

        a(Object obj, int i) {
            this.f11749a = obj;
            this.f11750b = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11749a == aVar.f11749a && this.f11750b == aVar.f11750b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f11749a) * 65535) + this.f11750b;
        }
    }

    o() {
        this.f11748a = new HashMap();
    }

    public static o b() {
        o oVarA = f11747c;
        if (oVarA == null) {
            synchronized (o.class) {
                oVarA = f11747c;
                if (oVarA == null) {
                    oVarA = f11746b ? n.a() : d;
                    f11747c = oVarA;
                }
            }
        }
        return oVarA;
    }

    public <ContainingType extends k0> GeneratedMessageLite.e<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (GeneratedMessageLite.e) this.f11748a.get(new a(containingtype, i));
    }

    o(boolean z) {
        this.f11748a = Collections.emptyMap();
    }
}
