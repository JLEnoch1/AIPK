package kotlin.text;

import defpackage.c31;
import defpackage.ce0;
import defpackage.ut1;
import defpackage.z33;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes5.dex */
public enum CharDirectionality {
    UNDEFINED(-1),
    LEFT_TO_RIGHT(0),
    RIGHT_TO_LEFT(1),
    RIGHT_TO_LEFT_ARABIC(2),
    EUROPEAN_NUMBER(3),
    EUROPEAN_NUMBER_SEPARATOR(4),
    EUROPEAN_NUMBER_TERMINATOR(5),
    ARABIC_NUMBER(6),
    COMMON_NUMBER_SEPARATOR(7),
    NONSPACING_MARK(8),
    BOUNDARY_NEUTRAL(9),
    PARAGRAPH_SEPARATOR(10),
    SEGMENT_SEPARATOR(11),
    WHITESPACE(12),
    OTHER_NEUTRALS(13),
    LEFT_TO_RIGHT_EMBEDDING(14),
    LEFT_TO_RIGHT_OVERRIDE(15),
    RIGHT_TO_LEFT_EMBEDDING(16),
    RIGHT_TO_LEFT_OVERRIDE(17),
    POP_DIRECTIONAL_FORMAT(18);

    private final int value;
    public static final a Companion = new a(null);
    private static final ut1<Map<Integer, CharDirectionality>> directionalityMap$delegate = kotlin.b.a(new c31<Map<Integer, ? extends CharDirectionality>>() { // from class: kotlin.text.CharDirectionality$Companion$directionalityMap$2
        @Override // defpackage.c31
        public final Map<Integer, ? extends CharDirectionality> invoke() {
            CharDirectionality[] charDirectionalityArrValues = CharDirectionality.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(z33.b(a0.e(charDirectionalityArrValues.length), 16));
            for (CharDirectionality charDirectionality : charDirectionalityArrValues) {
                linkedHashMap.put(Integer.valueOf(charDirectionality.getValue()), charDirectionality);
            }
            return linkedHashMap;
        }
    });

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    CharDirectionality(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
