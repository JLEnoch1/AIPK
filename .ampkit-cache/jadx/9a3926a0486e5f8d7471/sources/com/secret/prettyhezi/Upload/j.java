package com.secret.prettyhezi.Upload;

import com.secret.prettyhezi.Server.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f7615a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f7616b = new a();

    public static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d0 f7618b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d0 f7617a = null;

        public void a(d0 d0Var) {
            if (this.f7617a != null && this.f7618b != null) {
                this.f7618b = null;
                this.f7617a = null;
            }
            if (this.f7617a == null) {
                this.f7617a = d0Var;
            } else if (this.f7618b == null) {
                this.f7618b = d0Var;
            }
        }

        public void b() {
            this.f7618b = null;
            this.f7617a = null;
        }
    }
}
