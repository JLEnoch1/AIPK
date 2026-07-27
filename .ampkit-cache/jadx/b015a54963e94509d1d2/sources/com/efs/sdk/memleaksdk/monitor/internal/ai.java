package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: loaded from: classes3.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ai f8378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ai f8379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ai f8380c;

    static class a extends ai {
        private a() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.ai
        public float a(long j) {
            return j;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.ai
        public float b(long j) {
            return (j / 1024.0f) / 1024.0f;
        }

        /* synthetic */ a(byte b2) {
            this();
        }
    }

    static class b extends ai {
        private b() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.ai
        public float a(long j) {
            return j * 1024.0f;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.ai
        public float b(long j) {
            return j / 1024.0f;
        }

        /* synthetic */ b(byte b2) {
            this();
        }
    }

    static class c extends ai {
        private c() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.ai
        public float a(long j) {
            return j * 1024.0f * 1024.0f;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.ai
        public float b(long j) {
            return j;
        }

        /* synthetic */ c(byte b2) {
            this();
        }
    }

    static {
        byte b2 = 0;
        f8378a = new a(b2);
        f8379b = new b(b2);
        f8380c = new c(b2);
    }

    private ai() {
    }

    /* synthetic */ ai(byte b2) {
        this();
    }

    public float a(int i) {
        return a(i);
    }

    public float a(long j) {
        return 0.0f;
    }

    public float b(long j) {
        return 0.0f;
    }
}
