package com.baidu.mapapi;

/* JADX INFO: loaded from: classes.dex */
public class CommonInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4559c;
    private String d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4560a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4561b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4562c = "";
        private String d = "";

        public Builder androidId(String str) {
            this.f4561b = str;
            return this;
        }

        public CommonInfo build() {
            return new CommonInfo(this.f4561b, this.f4560a, this.f4562c, this.d);
        }

        public Builder channel(String str) {
            this.f4562c = str;
            return this;
        }

        public Builder oaid(String str) {
            this.f4560a = str;
            return this;
        }

        public Builder shareDeviceId(String str) {
            this.d = str;
            return this;
        }
    }

    public String getAndroidID() {
        return this.f4558b;
    }

    public String getChannel() {
        return this.f4559c;
    }

    public String getOAID() {
        return this.f4557a;
    }

    public String getShareDeviceId() {
        return this.d;
    }

    public void updateShareDeviceId(String str) {
        this.d = str;
    }

    private CommonInfo(String str, String str2, String str3, String str4) {
        this.f4558b = str;
        this.f4557a = str2;
        this.f4559c = str3;
        this.d = str4;
    }
}
