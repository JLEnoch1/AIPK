package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class dj4 extends aj4 {
    public dj4(Throwable th) {
        super(th);
    }

    @Override // defpackage.aj4
    protected String a(Object obj) {
        String message = ((Throwable) obj).getMessage();
        return (message == null || message.length() == 0) ? "[No exception message]" : message;
    }
}
