package defpackage;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

/* JADX INFO: loaded from: classes5.dex */
public final class lj4 implements kj4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kj4 f23935a = new lj4();

    private lj4() {
    }

    @Override // defpackage.kj4
    public void a(DecimalFormat decimalFormat, RoundingMode roundingMode) {
        decimalFormat.setRoundingMode(roundingMode);
    }

    @Override // defpackage.kj4
    public void b(DecimalFormatSymbols decimalFormatSymbols, String str) {
        decimalFormatSymbols.setExponentSeparator(str);
    }
}
