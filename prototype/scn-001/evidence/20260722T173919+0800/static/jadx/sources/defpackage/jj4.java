package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class jj4 implements sz1 {

    private static class a extends rz1 {
        private final Logger g;

        a(Logger logger) {
            this.g = logger;
        }

        @Override // defpackage.rz1
        public void c(String str) {
            this.g.log(Level.FINE, str);
        }

        @Override // defpackage.rz1
        public void d(String str, Throwable th) {
            this.g.log(Level.FINE, str, th);
        }

        @Override // defpackage.rz1
        public void f(String str) {
            this.g.log(Level.SEVERE, str);
        }

        @Override // defpackage.rz1
        public void g(String str, Throwable th) {
            this.g.log(Level.SEVERE, str, th);
        }

        @Override // defpackage.rz1
        public void m(String str) {
            this.g.log(Level.INFO, str);
        }

        @Override // defpackage.rz1
        public void n(String str, Throwable th) {
            this.g.log(Level.INFO, str, th);
        }

        @Override // defpackage.rz1
        public boolean p() {
            return this.g.isLoggable(Level.FINE);
        }

        @Override // defpackage.rz1
        public boolean q() {
            return this.g.isLoggable(Level.SEVERE);
        }

        @Override // defpackage.rz1
        public boolean r() {
            return this.g.isLoggable(Level.INFO);
        }

        @Override // defpackage.rz1
        public boolean s() {
            return this.g.isLoggable(Level.WARNING);
        }

        @Override // defpackage.rz1
        public void y(String str) {
            this.g.log(Level.WARNING, str);
        }

        @Override // defpackage.rz1
        public void z(String str, Throwable th) {
            this.g.log(Level.WARNING, str, th);
        }
    }

    @Override // defpackage.sz1
    public rz1 a(String str) {
        return new a(Logger.getLogger(str));
    }
}
