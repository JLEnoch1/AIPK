package kotlin.text;

/* JADX INFO: loaded from: classes5.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f23505a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Regex f23506b;

    static {
        String str = "[eE][+-]?(\\p{Digit}+)";
        f23506b = new Regex("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + ("((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)(" + str + ")?)|(\\.((\\p{Digit}+))(" + str + ")?)|((" + ("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+))") + ")[pP][+-]?(\\p{Digit}+))") + ")[fFdD]?))[\\x00-\\x20]*");
    }

    private g() {
    }
}
