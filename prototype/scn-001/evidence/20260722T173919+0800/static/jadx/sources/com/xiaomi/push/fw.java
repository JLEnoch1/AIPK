package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes5.dex */
public class fw extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private gf f19500a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private gg f559a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Throwable f560a;

    public fw() {
        this.f19500a = null;
        this.f559a = null;
        this.f560a = null;
    }

    public fw(gf gfVar) {
        this.f559a = null;
        this.f560a = null;
        this.f19500a = gfVar;
    }

    public fw(String str) {
        super(str);
        this.f19500a = null;
        this.f559a = null;
        this.f560a = null;
    }

    public fw(String str, Throwable th) {
        super(str);
        this.f19500a = null;
        this.f559a = null;
        this.f560a = th;
    }

    public fw(Throwable th) {
        this.f19500a = null;
        this.f559a = null;
        this.f560a = th;
    }

    public Throwable a() {
        return this.f560a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        gf gfVar;
        gg ggVar;
        String message = super.getMessage();
        return (message != null || (ggVar = this.f559a) == null) ? (message != null || (gfVar = this.f19500a) == null) ? message : gfVar.toString() : ggVar.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f560a != null) {
            printStream.println("Nested Exception: ");
            this.f560a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f560a != null) {
            printWriter.println("Nested Exception: ");
            this.f560a.printStackTrace(printWriter);
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(": ");
        }
        gg ggVar = this.f559a;
        if (ggVar != null) {
            sb.append(ggVar);
        }
        gf gfVar = this.f19500a;
        if (gfVar != null) {
            sb.append(gfVar);
        }
        if (this.f560a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f560a);
        }
        return sb.toString();
    }
}
