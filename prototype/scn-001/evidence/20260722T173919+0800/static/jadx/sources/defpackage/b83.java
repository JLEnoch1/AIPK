package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class b83 implements ey4 {

    @q65
    public int statusCode;

    @q65
    public String statusMessage;

    public b83() {
        this.statusCode = -1;
    }

    public b83(int i, String str) {
        this.statusCode = i;
        this.statusMessage = str;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }

    public void setStatusMessage(String str) {
        this.statusMessage = str;
    }
}
