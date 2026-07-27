package c0;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import okhttp3.HttpUrl;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final o f3222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f3223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f3225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f3226h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f3229c;

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    public static final class C0031a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f3232c;

        public C0031a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z5) {
            return z5 ? a.f3226h : a.f3225g;
        }

        private void c(boolean z5) {
            this.f3230a = z5;
            this.f3232c = a.f3222d;
            this.f3231b = 2;
        }

        public a a() {
            return (this.f3231b == 2 && this.f3232c == a.f3222d) ? b(this.f3230a) : new a(this.f3230a, this.f3231b, this.f3232c);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f3233f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f3234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f3238e;

        static {
            for (int i6 = 0; i6 < 1792; i6++) {
                f3233f[i6] = Character.getDirectionality(i6);
            }
        }

        b(CharSequence charSequence, boolean z5) {
            this.f3234a = charSequence;
            this.f3235b = z5;
            this.f3236c = charSequence.length();
        }

        private static byte c(char c6) {
            return c6 < 1792 ? f3233f[c6] : Character.getDirectionality(c6);
        }

        private byte f() {
            char cCharAt;
            int i6 = this.f3237d;
            do {
                int i7 = this.f3237d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3234a;
                int i8 = i7 - 1;
                this.f3237d = i8;
                cCharAt = charSequence.charAt(i8);
                this.f3238e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f3237d = i6;
            this.f3238e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i6 = this.f3237d;
                if (i6 >= this.f3236c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f3234a;
                this.f3237d = i6 + 1;
                cCharAt = charSequence.charAt(i6);
                this.f3238e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i6 = this.f3237d;
            while (true) {
                int i7 = this.f3237d;
                if (i7 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3234a;
                int i8 = i7 - 1;
                this.f3237d = i8;
                char cCharAt2 = charSequence.charAt(i8);
                this.f3238e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i9 = this.f3237d;
                        if (i9 > 0) {
                            CharSequence charSequence2 = this.f3234a;
                            int i10 = i9 - 1;
                            this.f3237d = i10;
                            cCharAt = charSequence2.charAt(i10);
                            this.f3238e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f3237d = i6;
            this.f3238e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i6 = this.f3237d;
            while (true) {
                int i7 = this.f3237d;
                if (i7 >= this.f3236c) {
                    this.f3237d = i6;
                    this.f3238e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f3234a;
                this.f3237d = i7 + 1;
                char cCharAt2 = charSequence.charAt(i7);
                this.f3238e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i8 = this.f3237d;
                        if (i8 < this.f3236c) {
                            CharSequence charSequence2 = this.f3234a;
                            this.f3237d = i8 + 1;
                            cCharAt = charSequence2.charAt(i8);
                            this.f3238e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f3234a.charAt(this.f3237d - 1);
            this.f3238e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f3234a, this.f3237d);
                this.f3237d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f3237d--;
            byte bC = c(this.f3238e);
            if (!this.f3235b) {
                return bC;
            }
            char c6 = this.f3238e;
            return c6 == '>' ? h() : c6 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f3234a.charAt(this.f3237d);
            this.f3238e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f3234a, this.f3237d);
                this.f3237d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f3237d++;
            byte bC = c(this.f3238e);
            if (!this.f3235b) {
                return bC;
            }
            char c6 = this.f3238e;
            return c6 == '<' ? i() : c6 == '&' ? g() : bC;
        }

        int d() {
            this.f3237d = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (this.f3237d < this.f3236c && i6 == 0) {
                byte b6 = b();
                if (b6 != 0) {
                    if (b6 == 1 || b6 == 2) {
                        if (i8 == 0) {
                            return 1;
                        }
                    } else if (b6 != 9) {
                        switch (b6) {
                            case 14:
                            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                                i8++;
                                i7 = -1;
                                continue;
                            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                            case 17:
                                i8++;
                                i7 = 1;
                                continue;
                            case 18:
                                i8--;
                                i7 = 0;
                                continue;
                        }
                    }
                } else if (i8 == 0) {
                    return -1;
                }
                i6 = i8;
            }
            if (i6 == 0) {
                return 0;
            }
            if (i7 != 0) {
                return i7;
            }
            while (this.f3237d > 0) {
                switch (a()) {
                    case 14:
                    case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                        if (i6 == i8) {
                            return -1;
                        }
                        break;
                    case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                    case 17:
                        if (i6 == i8) {
                            return 1;
                        }
                        break;
                    case 18:
                        i8++;
                        continue;
                }
                i8--;
            }
            return 0;
        }

        int e() {
            this.f3237d = this.f3236c;
            int i6 = 0;
            int i7 = 0;
            while (this.f3237d > 0) {
                byte bA = a();
                if (bA == 0) {
                    if (i6 == 0) {
                        return -1;
                    }
                    if (i7 == 0) {
                        i7 = i6;
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i6 == 0) {
                        return 1;
                    }
                    if (i7 == 0) {
                        i7 = i6;
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                            if (i7 == i6) {
                                return -1;
                            }
                            i6--;
                            break;
                        case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                        case 17:
                            if (i7 == i6) {
                                return 1;
                            }
                            i6--;
                            break;
                        case 18:
                            i6++;
                            break;
                        default:
                            if (i7 == 0) {
                                i7 = i6;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    static {
        o oVar = p.f3250c;
        f3222d = oVar;
        f3223e = Character.toString((char) 8206);
        f3224f = Character.toString((char) 8207);
        f3225g = new a(false, 2, oVar);
        f3226h = new a(true, 2, oVar);
    }

    a(boolean z5, int i6, o oVar) {
        this.f3227a = z5;
        this.f3228b = i6;
        this.f3229c = oVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0031a().a();
    }

    static boolean e(Locale locale) {
        return q.a(locale) == 1;
    }

    private String f(CharSequence charSequence, o oVar) {
        boolean zA = oVar.a(charSequence, 0, charSequence.length());
        return (this.f3227a || !(zA || b(charSequence) == 1)) ? this.f3227a ? (!zA || b(charSequence) == -1) ? f3224f : HttpUrl.FRAGMENT_ENCODE_SET : HttpUrl.FRAGMENT_ENCODE_SET : f3223e;
    }

    private String g(CharSequence charSequence, o oVar) {
        boolean zA = oVar.a(charSequence, 0, charSequence.length());
        return (this.f3227a || !(zA || a(charSequence) == 1)) ? this.f3227a ? (!zA || a(charSequence) == -1) ? f3224f : HttpUrl.FRAGMENT_ENCODE_SET : HttpUrl.FRAGMENT_ENCODE_SET : f3223e;
    }

    public boolean d() {
        return (this.f3228b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f3229c, true);
    }

    public CharSequence i(CharSequence charSequence, o oVar, boolean z5) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = oVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z5) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zA ? p.f3249b : p.f3248a));
        }
        if (zA != this.f3227a) {
            spannableStringBuilder.append(zA ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z5) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zA ? p.f3249b : p.f3248a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f3229c, true);
    }

    public String k(String str, o oVar, boolean z5) {
        if (str == null) {
            return null;
        }
        return i(str, oVar, z5).toString();
    }
}
