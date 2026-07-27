package freemarker.template;

import defpackage.lu3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public final class SimpleNumber implements lu3, Serializable {
    private final Number value;

    public SimpleNumber(Number number) {
        this.value = number;
    }

    @Override // defpackage.lu3
    public Number getAsNumber() {
        return this.value;
    }

    public String toString() {
        return this.value.toString();
    }

    public SimpleNumber(byte b2) {
        this.value = Byte.valueOf(b2);
    }

    public SimpleNumber(short s) {
        this.value = Short.valueOf(s);
    }

    public SimpleNumber(int i) {
        this.value = Integer.valueOf(i);
    }

    public SimpleNumber(long j) {
        this.value = Long.valueOf(j);
    }

    public SimpleNumber(float f) {
        this.value = Float.valueOf(f);
    }

    public SimpleNumber(double d) {
        this.value = Double.valueOf(d);
    }
}
