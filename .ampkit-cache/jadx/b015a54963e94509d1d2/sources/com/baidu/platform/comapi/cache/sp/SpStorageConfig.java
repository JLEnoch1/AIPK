package com.baidu.platform.comapi.cache.sp;

/* JADX INFO: loaded from: classes2.dex */
public class SpStorageConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5798b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5800b;

        public Builder() {
            this(null);
        }

        public SpStorageConfig build() {
            return new SpStorageConfig(this.f5799a, this.f5800b);
        }

        public Builder setCacheModel(boolean z) {
            this.f5800b = z;
            return this;
        }

        public Builder setStorageName(String str) {
            this.f5799a = str;
            return this;
        }

        public Builder(SpStorageConfig spStorageConfig) {
            if (spStorageConfig != null) {
                this.f5799a = spStorageConfig.f5797a;
                this.f5800b = spStorageConfig.f5798b;
            }
        }
    }

    private SpStorageConfig(String str, boolean z) {
        this.f5797a = str;
        this.f5798b = z;
    }

    public String a() {
        return this.f5797a;
    }

    public boolean b() {
        return this.f5798b;
    }
}
