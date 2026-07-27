package kotlin.text;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'IGNORE_CASE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class m implements f {
    private static final /* synthetic */ m[] $VALUES = $values();
    public static final m CANON_EQ;
    public static final m COMMENTS;
    public static final m DOT_MATCHES_ALL;
    public static final m IGNORE_CASE;
    public static final m LITERAL;
    public static final m MULTILINE;
    public static final m UNIX_LINES;
    private final int mask;
    private final int value;

    private static final /* synthetic */ m[] $values() {
        return new m[]{IGNORE_CASE, MULTILINE, LITERAL, UNIX_LINES, COMMENTS, DOT_MATCHES_ALL, CANON_EQ};
    }

    static {
        int i6 = 2;
        IGNORE_CASE = new m("IGNORE_CASE", 0, i6, 0, 2, null);
        int i7 = 0;
        int i8 = 2;
        kotlin.jvm.internal.g gVar = null;
        MULTILINE = new m("MULTILINE", 1, 8, i7, i8, gVar);
        int i9 = 0;
        int i10 = 2;
        kotlin.jvm.internal.g gVar2 = null;
        LITERAL = new m("LITERAL", i6, 16, i9, i10, gVar2);
        UNIX_LINES = new m("UNIX_LINES", 3, 1, i7, i8, gVar);
        COMMENTS = new m("COMMENTS", 4, 4, i9, i10, gVar2);
        DOT_MATCHES_ALL = new m("DOT_MATCHES_ALL", 5, 32, i7, i8, gVar);
        CANON_EQ = new m("CANON_EQ", 6, 128, i9, i10, gVar2);
    }

    private m(String str, int i6, int i7, int i8) {
        this.value = i7;
        this.mask = i8;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }

    @Override // kotlin.text.f
    public int getMask() {
        return this.mask;
    }

    @Override // kotlin.text.f
    public int getValue() {
        return this.value;
    }

    /* synthetic */ m(String str, int i6, int i7, int i8, int i9, kotlin.jvm.internal.g gVar) {
        this(str, i6, i7, (i9 & 2) != 0 ? i7 : i8);
    }
}
