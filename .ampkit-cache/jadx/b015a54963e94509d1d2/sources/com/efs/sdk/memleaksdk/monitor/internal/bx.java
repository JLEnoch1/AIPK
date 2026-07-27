package com.efs.sdk.memleaksdk.monitor.internal;

import com.vivo.push.PushClientConstants;
import defpackage.pn1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class bx implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8655a = new a(0);
    private static final long serialVersionUID = -5113635523713591133L;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    public static final class b extends bx {
        public static final a d = new a(0);
        private static final long serialVersionUID = 6649791455204159802L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f8656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8657c;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b2) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super((byte) 0);
            pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
            pn1.f(str2, "fieldName");
            this.f8656b = str;
            this.f8657c = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return pn1.a(this.f8656b, bVar.f8656b) && pn1.a(this.f8657c, bVar.f8657c);
        }

        public int hashCode() {
            String str = this.f8656b;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f8657c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "instance field " + this.f8656b + '#' + this.f8657c;
        }
    }

    public static final class c extends bx {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f8658c = new a(0);
        private static final long serialVersionUID = -8985446122829543654L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f8659b;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b2) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super((byte) 0);
            pn1.f(str, "threadName");
            this.f8659b = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof c) && pn1.a(this.f8659b, ((c) obj).f8659b);
            }
            return true;
        }

        public int hashCode() {
            String str = this.f8659b;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "local variable on thread " + this.f8659b;
        }
    }

    public static final class d extends bx {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f8660c = new a(0);
        private static final long serialVersionUID = -2651328076202244933L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f8661b;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b2) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super((byte) 0);
            pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
            this.f8661b = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof d) && pn1.a(this.f8661b, ((d) obj).f8661b);
            }
            return true;
        }

        public int hashCode() {
            String str = this.f8661b;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "native global variable referencing " + this.f8661b;
        }
    }

    public static final class e extends bx {
        public static final a d = new a(0);
        private static final long serialVersionUID = 7656908128775899611L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f8662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8663c;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b2) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, String str2) {
            super((byte) 0);
            pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
            pn1.f(str2, "fieldName");
            this.f8662b = str;
            this.f8663c = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return pn1.a(this.f8662b, eVar.f8662b) && pn1.a(this.f8663c, eVar.f8663c);
        }

        public int hashCode() {
            String str = this.f8662b;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f8663c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "static field " + this.f8662b + '#' + this.f8663c;
        }
    }

    private bx() {
    }

    public /* synthetic */ bx(byte b2) {
        this();
    }
}
