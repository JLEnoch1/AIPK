package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public interface bp {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8639b = a.f8640a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f8640a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final bp f8641b = C0399a.f8642a;

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bp$a$a, reason: collision with other inner class name */
        static final class C0399a implements bp {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0399a f8642a = new C0399a();

            C0399a() {
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.bp
            public final void a(b bVar) {
                pn1.f(bVar, "it");
            }
        }

        private a() {
        }
    }

    public enum b {
        PARSING_HEAP_DUMP,
        EXTRACTING_METADATA,
        FINDING_RETAINED_OBJECTS,
        FINDING_PATHS_TO_RETAINED_OBJECTS,
        FINDING_DOMINATORS,
        INSPECTING_OBJECTS,
        COMPUTING_NATIVE_RETAINED_SIZE,
        COMPUTING_RETAINED_SIZE,
        BUILDING_LEAK_TRACES,
        REPORTING_HEAP_ANALYSIS
    }

    void a(b bVar);
}
