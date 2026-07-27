package cn.sharesdk.framework.utils;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements Escaper {

    private static final class a extends ThreadLocal<char[]> {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[1024];
        }
    }

    protected static final int b(CharSequence charSequence, int i, int i2) {
        if (i >= i2) {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
        char cCharAt = charSequence.charAt(i);
        int i3 = i + 1;
        if (cCharAt < 55296 || cCharAt > 57343) {
            return cCharAt;
        }
        if (cCharAt > 56319) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unexpected low surrogate character '");
            sb.append(cCharAt);
            sb.append("' with value ");
            sb.append((int) cCharAt);
            sb.append(" at index ");
            sb.append(i3 - 1);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i3 == i2) {
            return -cCharAt;
        }
        char cCharAt2 = charSequence.charAt(i3);
        if (Character.isLowSurrogate(cCharAt2)) {
            return Character.toCodePoint(cCharAt, cCharAt2);
        }
        throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt2 + "' with value " + ((int) cCharAt2) + " at index " + i3);
    }

    protected int a(CharSequence charSequence, int i, int i2) {
        while (i < i2) {
            int iB = b(charSequence, i, i2);
            if (iB < 0 || a(iB) != null) {
                break;
            }
            i += Character.isSupplementaryCodePoint(iB) ? 2 : 1;
        }
        return i;
    }

    protected abstract char[] a(int i);

    @Override // cn.sharesdk.framework.utils.Escaper
    public String escape(String str) {
        int length = str.length();
        int iA = a(str, 0, length);
        return iA == length ? str : a(str, iA);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String a(String str, int i) {
        int length = str.length();
        char[] cArrA = new a().get();
        int i2 = 0;
        int length2 = 0;
        while (i < length) {
            int iB = b(str, i, length);
            if (iB >= 0) {
                char[] cArrA2 = a(iB);
                if (cArrA2 != null) {
                    int i3 = i - i2;
                    int i4 = length2 + i3;
                    int length3 = cArrA2.length + i4;
                    if (cArrA.length < length3) {
                        cArrA = a(cArrA, length2, length3 + (length - i) + 32);
                    }
                    if (i3 > 0) {
                        str.getChars(i2, i, cArrA, length2);
                        length2 = i4;
                    }
                    if (cArrA2.length > 0) {
                        System.arraycopy(cArrA2, 0, cArrA, length2, cArrA2.length);
                        length2 += cArrA2.length;
                    }
                }
                i2 = (Character.isSupplementaryCodePoint(iB) ? 2 : 1) + i;
                i = a(str, i2, length);
            } else {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
        }
        int i5 = length - i2;
        if (i5 > 0) {
            int i6 = i5 + length2;
            if (cArrA.length < i6) {
                cArrA = a(cArrA, length2, i6);
            }
            str.getChars(i2, length, cArrA, length2);
            length2 = i6;
        }
        return new String(cArrA, 0, length2);
    }

    @Override // cn.sharesdk.framework.utils.Escaper
    public Appendable escape(final Appendable appendable) {
        e.a(appendable);
        return new Appendable() { // from class: cn.sharesdk.framework.utils.i.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f2895a = -1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            char[] f2896b = new char[2];

            private void a(char[] cArr, int i) throws IOException {
                for (int i2 = 0; i2 < i; i2++) {
                    appendable.append(cArr[i2]);
                }
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence) throws IOException {
                return append(charSequence, 0, charSequence.length());
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
                int i3;
                if (i < i2) {
                    if (this.f2895a != -1) {
                        char cCharAt = charSequence.charAt(i);
                        int i4 = i + 1;
                        if (!Character.isLowSurrogate(cCharAt)) {
                            throw new IllegalArgumentException("Expected low surrogate character but got " + cCharAt);
                        }
                        char[] cArrA = i.this.a(Character.toCodePoint((char) this.f2895a, cCharAt));
                        if (cArrA != null) {
                            a(cArrA, cArrA.length);
                            i = i4;
                        } else {
                            appendable.append((char) this.f2895a);
                        }
                        this.f2895a = -1;
                        i3 = i;
                        i = i4;
                    } else {
                        i3 = i;
                    }
                    while (true) {
                        int iA = i.this.a(charSequence, i, i2);
                        if (iA > i3) {
                            appendable.append(charSequence, i3, iA);
                        }
                        if (iA == i2) {
                            break;
                        }
                        int iB = i.b(charSequence, iA, i2);
                        if (iB < 0) {
                            this.f2895a = -iB;
                            break;
                        }
                        char[] cArrA2 = i.this.a(iB);
                        if (cArrA2 != null) {
                            a(cArrA2, cArrA2.length);
                        } else {
                            a(this.f2896b, Character.toChars(iB, this.f2896b, 0));
                        }
                        i3 = (Character.isSupplementaryCodePoint(iB) ? 2 : 1) + iA;
                        i = i3;
                    }
                }
                return this;
            }

            @Override // java.lang.Appendable
            public Appendable append(char c2) throws IOException {
                if (this.f2895a != -1) {
                    if (Character.isLowSurrogate(c2)) {
                        char[] cArrA = i.this.a(Character.toCodePoint((char) this.f2895a, c2));
                        if (cArrA != null) {
                            a(cArrA, cArrA.length);
                        } else {
                            appendable.append((char) this.f2895a);
                            appendable.append(c2);
                        }
                        this.f2895a = -1;
                    } else {
                        throw new IllegalArgumentException("Expected low surrogate character but got '" + c2 + "' with value " + ((int) c2));
                    }
                } else if (Character.isHighSurrogate(c2)) {
                    this.f2895a = c2;
                } else if (!Character.isLowSurrogate(c2)) {
                    char[] cArrA2 = i.this.a(c2);
                    if (cArrA2 != null) {
                        a(cArrA2, cArrA2.length);
                    } else {
                        appendable.append(c2);
                    }
                } else {
                    throw new IllegalArgumentException("Unexpected low surrogate character '" + c2 + "' with value " + ((int) c2));
                }
                return this;
            }
        };
    }

    private static final char[] a(char[] cArr, int i, int i2) {
        char[] cArr2 = new char[i2];
        if (i > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i);
        }
        return cArr2;
    }
}
