package com.bytedance.j.xt.ae;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private boolean cw;
    private String j;
    private boolean r;
    private byte[] up;
    private String xt;

    public static class j {
        private boolean cw;
        private String j;
        private boolean r;
        private byte[] up;
        private String xt;

        public j j(String str) {
            this.j = str;
            return this;
        }

        public j j(boolean z) {
            this.r = z;
            return this;
        }

        public j j(byte[] bArr) {
            this.up = bArr;
            return this;
        }

        public up j() {
            up upVar = new up();
            upVar.j = this.j;
            upVar.xt = this.xt;
            upVar.cw = this.cw;
            upVar.r = this.r;
            upVar.up = this.up;
            return upVar;
        }
    }

    public byte[] cw() {
        return this.up;
    }

    public boolean xt() {
        return this.r;
    }

    public String j() {
        return this.j;
    }
}
