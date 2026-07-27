package com.icinfo.fastjson.serializer;

import anetwork.channel.util.RequestConstant;
import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.util.IOUtils;
import com.icinfo.fastjson.util.RyuDouble;
import com.icinfo.fastjson.util.RyuFloat;
import defpackage.ko4;
import defpackage.xo4;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.List;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class SerializeWriter extends Writer {
    private static int BUFFER_THRESHOLD;
    public static final int nonDirectFeatures;
    public boolean beanToArray;
    public boolean browserSecure;
    public char[] buf;
    public int count;
    public boolean disableCircularReferenceDetect;
    public int features;
    public char keySeperator;
    public int maxBufSize;
    public boolean notWriteDefaultValue;
    public boolean quoteFieldNames;
    public long sepcialBits;
    public boolean sortField;
    public boolean useSingleQuotes;
    public boolean writeDirect;
    public boolean writeEnumUsingName;
    public boolean writeEnumUsingToString;
    public boolean writeNonStringValueAsString;
    private final Writer writer;
    private static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
    private static final ThreadLocal<byte[]> bytesBufLocal = new ThreadLocal<>();
    private static final char[] VALUE_TRUE = ":true".toCharArray();
    private static final char[] VALUE_FALSE = ":false".toCharArray();

    static {
        int i;
        BUFFER_THRESHOLD = 131072;
        try {
            String stringProperty = IOUtils.getStringProperty("fastjson.serializer_buffer_threshold");
            if (stringProperty != null && stringProperty.length() > 0 && (i = Integer.parseInt(stringProperty)) >= 64 && i <= 65536) {
                BUFFER_THRESHOLD = i * 1024;
            }
        } catch (Throwable unused) {
        }
        nonDirectFeatures = SerializerFeature.UseSingleQuotes.mask | 0 | SerializerFeature.BrowserCompatible.mask | SerializerFeature.PrettyFormat.mask | SerializerFeature.WriteEnumUsingToString.mask | SerializerFeature.WriteNonStringValueAsString.mask | SerializerFeature.WriteSlashAsSpecial.mask | SerializerFeature.IgnoreErrorGetter.mask | SerializerFeature.WriteClassName.mask | SerializerFeature.NotWriteDefaultValue.mask;
    }

    public SerializeWriter() {
        this((Writer) null);
    }

    private int encodeToUTF8(OutputStream outputStream) throws IOException {
        int i = (int) (((double) this.count) * 3.0d);
        ThreadLocal<byte[]> threadLocal = bytesBufLocal;
        byte[] bArr = threadLocal.get();
        if (bArr == null) {
            bArr = new byte[8192];
            threadLocal.set(bArr);
        }
        byte[] bArr2 = bArr.length < i ? new byte[i] : bArr;
        int iEncodeUTF8 = IOUtils.encodeUTF8(this.buf, 0, this.count, bArr2);
        outputStream.write(bArr2, 0, iEncodeUTF8);
        if (bArr2 != bArr && bArr2.length <= BUFFER_THRESHOLD) {
            threadLocal.set(bArr2);
        }
        return iEncodeUTF8;
    }

    private byte[] encodeToUTF8Bytes() {
        int i = (int) (((double) this.count) * 3.0d);
        ThreadLocal<byte[]> threadLocal = bytesBufLocal;
        byte[] bArr = threadLocal.get();
        if (bArr == null) {
            bArr = new byte[8192];
            threadLocal.set(bArr);
        }
        byte[] bArr2 = bArr.length < i ? new byte[i] : bArr;
        int iEncodeUTF8 = IOUtils.encodeUTF8(this.buf, 0, this.count, bArr2);
        byte[] bArr3 = new byte[iEncodeUTF8];
        System.arraycopy(bArr2, 0, bArr3, 0, iEncodeUTF8);
        if (bArr2 != bArr && bArr2.length <= BUFFER_THRESHOLD) {
            threadLocal.set(bArr2);
        }
        return bArr3;
    }

    private void writeEnumFieldValue(char c2, String str, String str2) {
        if (this.useSingleQuotes) {
            writeFieldValue(c2, str, str2);
        } else {
            writeFieldValueStringWithDoubleQuote(c2, str, str2);
        }
    }

    private void writeKeyWithSingleQuoteIfHasSpecial(String str) {
        byte[] bArr = IOUtils.specicalFlags_singleQuotes;
        int length = str.length();
        boolean z = true;
        int i = this.count + length + 1;
        int i2 = 0;
        if (i > this.buf.length) {
            if (this.writer != null) {
                if (length == 0) {
                    write(39);
                    write(39);
                    write(58);
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        char cCharAt = str.charAt(i3);
                        if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                            break;
                        } else {
                            i3++;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    write(39);
                }
                while (i2 < length) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 >= bArr.length || bArr[cCharAt2] == 0) {
                        write(cCharAt2);
                    } else {
                        write(92);
                        write(IOUtils.replaceChars[cCharAt2]);
                    }
                    i2++;
                }
                if (z) {
                    write(39);
                }
                write(58);
                return;
            }
            expandCapacity(i);
        }
        if (length == 0) {
            int i4 = this.count + 3;
            if (i4 > this.buf.length) {
                expandCapacity(i4);
            }
            char[] cArr = this.buf;
            int i5 = this.count;
            int i6 = i5 + 1;
            cArr[i5] = '\'';
            int i7 = i6 + 1;
            cArr[i6] = '\'';
            this.count = i7 + 1;
            cArr[i7] = ':';
            return;
        }
        int i8 = this.count;
        int i9 = i8 + length;
        str.getChars(0, length, this.buf, i8);
        this.count = i;
        int i10 = i8;
        boolean z2 = false;
        while (i10 < i9) {
            char[] cArr2 = this.buf;
            char c2 = cArr2[i10];
            if (c2 < bArr.length && bArr[c2] != 0) {
                if (z2) {
                    i++;
                    if (i > cArr2.length) {
                        expandCapacity(i);
                    }
                    this.count = i;
                    char[] cArr3 = this.buf;
                    int i11 = i10 + 1;
                    System.arraycopy(cArr3, i11, cArr3, i10 + 2, i9 - i10);
                    char[] cArr4 = this.buf;
                    cArr4[i10] = '\\';
                    cArr4[i11] = IOUtils.replaceChars[c2];
                    i9++;
                    i10 = i11;
                } else {
                    i += 3;
                    if (i > cArr2.length) {
                        expandCapacity(i);
                    }
                    this.count = i;
                    char[] cArr5 = this.buf;
                    int i12 = i10 + 1;
                    System.arraycopy(cArr5, i12, cArr5, i10 + 3, (i9 - i10) - 1);
                    char[] cArr6 = this.buf;
                    System.arraycopy(cArr6, i2, cArr6, 1, i10);
                    char[] cArr7 = this.buf;
                    cArr7[i8] = '\'';
                    cArr7[i12] = '\\';
                    int i13 = i12 + 1;
                    cArr7[i13] = IOUtils.replaceChars[c2];
                    i9 += 2;
                    cArr7[this.count - 2] = '\'';
                    i10 = i13;
                    z2 = true;
                }
            }
            i10++;
            i2 = 0;
        }
        this.buf[i - 1] = ':';
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.writer != null && this.count > 0) {
            flush();
        }
        char[] cArr = this.buf;
        if (cArr.length <= BUFFER_THRESHOLD) {
            bufLocal.set(cArr);
        }
        this.buf = null;
    }

    public void computeFeatures() {
        int i = this.features;
        boolean z = (SerializerFeature.QuoteFieldNames.mask & i) != 0;
        this.quoteFieldNames = z;
        boolean z2 = (SerializerFeature.UseSingleQuotes.mask & i) != 0;
        this.useSingleQuotes = z2;
        this.sortField = (SerializerFeature.SortField.mask & i) != 0;
        this.disableCircularReferenceDetect = (SerializerFeature.DisableCircularReferenceDetect.mask & i) != 0;
        boolean z3 = (SerializerFeature.BeanToArray.mask & i) != 0;
        this.beanToArray = z3;
        this.writeNonStringValueAsString = (SerializerFeature.WriteNonStringValueAsString.mask & i) != 0;
        this.notWriteDefaultValue = (SerializerFeature.NotWriteDefaultValue.mask & i) != 0;
        boolean z4 = (SerializerFeature.WriteEnumUsingName.mask & i) != 0;
        this.writeEnumUsingName = z4;
        this.writeEnumUsingToString = (SerializerFeature.WriteEnumUsingToString.mask & i) != 0;
        this.writeDirect = z && (nonDirectFeatures & i) == 0 && (z3 || z4);
        this.keySeperator = z2 ? '\'' : '\"';
        boolean z5 = (SerializerFeature.BrowserSecure.mask & i) != 0;
        this.browserSecure = z5;
        this.sepcialBits = z5 ? 5764610843043954687L : (i & SerializerFeature.WriteSlashAsSpecial.mask) != 0 ? 140758963191807L : 21474836479L;
    }

    public void config(SerializerFeature serializerFeature, boolean z) {
        if (z) {
            int mask = this.features | serializerFeature.getMask();
            this.features = mask;
            SerializerFeature serializerFeature2 = SerializerFeature.WriteEnumUsingToString;
            if (serializerFeature == serializerFeature2) {
                this.features = (~SerializerFeature.WriteEnumUsingName.getMask()) & mask;
            } else if (serializerFeature == SerializerFeature.WriteEnumUsingName) {
                this.features = (~serializerFeature2.getMask()) & mask;
            }
        } else {
            this.features = (~serializerFeature.getMask()) & this.features;
        }
        computeFeatures();
    }

    public void expandCapacity(int i) {
        ThreadLocal<char[]> threadLocal;
        char[] cArr;
        int i2 = this.maxBufSize;
        if (i2 != -1 && i >= i2) {
            StringBuilder sbA = ko4.a("serialize exceeded MAX_OUTPUT_LENGTH=");
            sbA.append(this.maxBufSize);
            sbA.append(", minimumCapacity=");
            sbA.append(i);
            throw new JSONException(sbA.toString());
        }
        char[] cArr2 = this.buf;
        int length = cArr2.length + (cArr2.length >> 1) + 1;
        if (length >= i) {
            i = length;
        }
        char[] cArr3 = new char[i];
        System.arraycopy(cArr2, 0, cArr3, 0, this.count);
        if (this.buf.length < BUFFER_THRESHOLD && ((cArr = (threadLocal = bufLocal).get()) == null || cArr.length < this.buf.length)) {
            threadLocal.set(this.buf);
        }
        this.buf = cArr3;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.writer;
        if (writer == null) {
            return;
        }
        try {
            writer.write(this.buf, 0, this.count);
            this.writer.flush();
            this.count = 0;
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    public int getBufferLength() {
        return this.buf.length;
    }

    public int getMaxBufSize() {
        return this.maxBufSize;
    }

    public boolean isEnabled(SerializerFeature serializerFeature) {
        return (serializerFeature.mask & this.features) != 0;
    }

    public boolean isNotWriteDefaultValue() {
        return this.notWriteDefaultValue;
    }

    public boolean isSortField() {
        return this.sortField;
    }

    public void reset() {
        this.count = 0;
    }

    public void setMaxBufSize(int i) {
        if (i >= this.buf.length) {
            this.maxBufSize = i;
        } else {
            StringBuilder sbA = ko4.a("must > ");
            sbA.append(this.buf.length);
            throw new JSONException(sbA.toString());
        }
    }

    public int size() {
        return this.count;
    }

    public byte[] toBytes(String str) {
        return toBytes((str == null || "UTF-8".equals(str)) ? IOUtils.UTF8 : Charset.forName(str));
    }

    public char[] toCharArray() {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        int i = this.count;
        char[] cArr = new char[i];
        System.arraycopy(this.buf, 0, cArr, 0, i);
        return cArr;
    }

    public char[] toCharArrayForSpringWebSocket() {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        int i = this.count - 2;
        char[] cArr = new char[i];
        System.arraycopy(this.buf, 1, cArr, 0, i);
        return cArr;
    }

    public String toString() {
        return new String(this.buf, 0, this.count);
    }

    @Override // java.io.Writer
    public void write(int i) {
        int i2 = 1;
        int i3 = this.count + 1;
        if (i3 <= this.buf.length) {
            i2 = i3;
        } else if (this.writer == null) {
            expandCapacity(i3);
            i2 = i3;
        } else {
            flush();
        }
        this.buf[this.count] = (char) i;
        this.count = i2;
    }

    public void writeByteArray(byte[] bArr) {
        if (isEnabled(SerializerFeature.WriteClassName.mask)) {
            writeHex(bArr);
            return;
        }
        int length = bArr.length;
        boolean z = this.useSingleQuotes;
        char c2 = z ? '\'' : '\"';
        if (length == 0) {
            write(z ? "''" : "\"\"");
            return;
        }
        char[] cArr = IOUtils.CA;
        int i = (length / 3) * 3;
        int i2 = length - 1;
        int i3 = this.count;
        int i4 = (((i2 / 3) + 1) << 2) + i3 + 2;
        if (i4 > this.buf.length) {
            if (this.writer != null) {
                write(c2);
                int i5 = 0;
                while (i5 < i) {
                    int i6 = i5 + 1;
                    int i7 = i6 + 1;
                    int i8 = ((bArr[i5] & 255) << 16) | ((bArr[i6] & 255) << 8) | (bArr[i7] & 255);
                    write(cArr[(i8 >>> 18) & 63]);
                    write(cArr[(i8 >>> 12) & 63]);
                    write(cArr[(i8 >>> 6) & 63]);
                    write(cArr[i8 & 63]);
                    i5 = i7 + 1;
                }
                int i9 = length - i;
                if (i9 > 0) {
                    int i10 = ((bArr[i] & 255) << 10) | (i9 == 2 ? (bArr[i2] & 255) << 2 : 0);
                    write(cArr[i10 >> 12]);
                    write(cArr[(i10 >>> 6) & 63]);
                    write(i9 == 2 ? cArr[i10 & 63] : '=');
                    write(61);
                }
                write(c2);
                return;
            }
            expandCapacity(i4);
        }
        this.count = i4;
        int i11 = i3 + 1;
        this.buf[i3] = c2;
        int i12 = 0;
        while (i12 < i) {
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            int i15 = ((bArr[i12] & 255) << 16) | ((bArr[i13] & 255) << 8);
            int i16 = i14 + 1;
            int i17 = i15 | (bArr[i14] & 255);
            char[] cArr2 = this.buf;
            int i18 = i11 + 1;
            cArr2[i11] = cArr[(i17 >>> 18) & 63];
            int i19 = i18 + 1;
            cArr2[i18] = cArr[(i17 >>> 12) & 63];
            int i20 = i19 + 1;
            cArr2[i19] = cArr[(i17 >>> 6) & 63];
            i11 = i20 + 1;
            cArr2[i20] = cArr[i17 & 63];
            i12 = i16;
        }
        int i21 = length - i;
        if (i21 > 0) {
            int i22 = ((bArr[i] & 255) << 10) | (i21 == 2 ? (bArr[i2] & 255) << 2 : 0);
            char[] cArr3 = this.buf;
            cArr3[i4 - 5] = cArr[i22 >> 12];
            cArr3[i4 - 4] = cArr[(i22 >>> 6) & 63];
            cArr3[i4 - 3] = i21 == 2 ? cArr[i22 & 63] : '=';
            cArr3[i4 - 2] = '=';
        }
        this.buf[i4 - 1] = c2;
    }

    public void writeDouble(double d, boolean z) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            writeNull();
            return;
        }
        int i = this.count + 24;
        if (i > this.buf.length) {
            if (this.writer != null) {
                String string = RyuDouble.toString(d);
                write(string, 0, string.length());
                if (z && isEnabled(SerializerFeature.WriteClassName)) {
                    write(68);
                    return;
                }
                return;
            }
            expandCapacity(i);
        }
        this.count += RyuDouble.toString(d, this.buf, this.count);
        if (z && isEnabled(SerializerFeature.WriteClassName)) {
            write(68);
        }
    }

    public void writeEnum(Enum<?> r2) {
        if (r2 == null) {
            writeNull();
            return;
        }
        String string = (!this.writeEnumUsingName || this.writeEnumUsingToString) ? this.writeEnumUsingToString ? r2.toString() : null : r2.name();
        if (string == null) {
            writeInt(r2.ordinal());
            return;
        }
        int i = isEnabled(SerializerFeature.UseSingleQuotes) ? 39 : 34;
        write(i);
        write(string);
        write(i);
    }

    public void writeFieldName(String str) {
        writeFieldName(str, false);
    }

    public void writeFieldNameDirect(String str) {
        int length = str.length();
        int i = this.count + length + 3;
        if (i > this.buf.length) {
            expandCapacity(i);
        }
        int i2 = this.count;
        char[] cArr = this.buf;
        cArr[i2] = '\"';
        str.getChars(0, length, cArr, i2 + 1);
        this.count = i;
        char[] cArr2 = this.buf;
        cArr2[i - 2] = '\"';
        cArr2[i - 1] = ':';
    }

    public void writeFieldValue(char c2, String str, char c3) {
        write(c2);
        writeFieldName(str);
        if (c3 == 0) {
            writeString("\u0000");
        } else {
            writeString(Character.toString(c3));
        }
    }

    public void writeFieldValueStringWithDoubleQuote(char c2, String str, String str2) {
        int length = str.length();
        int i = this.count;
        int length2 = str2.length();
        int i2 = length + length2 + 6 + i;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c2);
                writeStringWithDoubleQuote(str, ':');
                writeStringWithDoubleQuote(str2, (char) 0);
                return;
            }
            expandCapacity(i2);
        }
        char[] cArr = this.buf;
        int i3 = this.count;
        cArr[i3] = c2;
        int i4 = i3 + 2;
        int i5 = i4 + length;
        cArr[i3 + 1] = '\"';
        str.getChars(0, length, cArr, i4);
        this.count = i2;
        char[] cArr2 = this.buf;
        cArr2[i5] = '\"';
        int i6 = i5 + 1;
        int i7 = i6 + 1;
        cArr2[i6] = ':';
        cArr2[i7] = '\"';
        str2.getChars(0, length2, cArr2, i7 + 1);
        this.buf[this.count - 1] = '\"';
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1 A[PHI: r1 r6 r10 r12
      0x00a1: PHI (r1v39 int) = (r1v29 int), (r1v3 int) binds: [B:55:0x00dc, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r6v14 int) = (r6v12 int), (r6v16 int) binds: [B:55:0x00dc, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r10v16 int) = (r10v14 int), (r10v18 int) binds: [B:55:0x00dc, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r12v21 int) = (r12v3 int), (r12v23 int) binds: [B:55:0x00dc, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeFieldValueStringWithDoubleQuoteCheck(char c2, String str, String str2) {
        int i;
        int i2;
        int i3;
        int length = str.length();
        int i4 = this.count;
        if (str2 == null) {
            i = length + 8 + i4;
            i2 = 4;
        } else {
            int length2 = str2.length();
            i = i4 + length + length2 + 6;
            i2 = length2;
        }
        if (i > this.buf.length) {
            if (this.writer != null) {
                write(c2);
                writeStringWithDoubleQuote(str, ':');
                writeStringWithDoubleQuote(str2, (char) 0);
                return;
            }
            expandCapacity(i);
        }
        char[] cArr = this.buf;
        int i5 = this.count;
        cArr[i5] = c2;
        int i6 = i5 + 2;
        int i7 = i6 + length;
        cArr[i5 + 1] = '\"';
        str.getChars(0, length, cArr, i6);
        this.count = i;
        char[] cArr2 = this.buf;
        cArr2[i7] = '\"';
        int i8 = i7 + 1;
        int i9 = i8 + 1;
        cArr2[i8] = ':';
        if (str2 == null) {
            int i10 = i9 + 1;
            cArr2[i9] = 'n';
            int i11 = i10 + 1;
            cArr2[i10] = 'u';
            cArr2[i11] = 'l';
            cArr2[i11 + 1] = 'l';
            return;
        }
        int i12 = i9 + 1;
        cArr2[i9] = '\"';
        int i13 = i12 + i2;
        str2.getChars(0, i2, cArr2, i12);
        int i14 = -1;
        int i15 = 0;
        char c3 = 0;
        int i16 = -1;
        int i17 = -1;
        for (int i18 = i12; i18 < i13; i18++) {
            char c4 = this.buf[i18];
            if (c4 < ']') {
                if ((c4 < '@' && (this.sepcialBits & (1 << c4)) != 0) || c4 == '\\') {
                    i15++;
                    if (c4 == '(' || c4 == ')' || c4 == '<' || c4 == '>') {
                        i += 4;
                        i14 = -1;
                        if (i16 != -1) {
                            i16 = i18;
                            i17 = i16;
                        } else {
                            i17 = i18;
                        }
                    } else {
                        byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                        if (c4 < bArr.length && bArr[c4] == 4) {
                        }
                        i14 = -1;
                        if (i16 != -1) {
                        }
                    }
                } else {
                    i14 = -1;
                }
            } else if (c4 >= 127 && (c4 == 8232 || c4 == 8233 || c4 < 160)) {
                if (i16 == i14) {
                    i16 = i18;
                }
                i15++;
                i += 4;
                i17 = i18;
            }
            c3 = c4;
        }
        if (i15 > 0) {
            int i19 = i + i15;
            if (i19 > this.buf.length) {
                expandCapacity(i19);
            }
            this.count = i19;
            if (i15 == 1) {
                if (c3 == 8232) {
                    int i20 = i17 + 1;
                    char[] cArr3 = this.buf;
                    System.arraycopy(cArr3, i20, cArr3, i17 + 6, (i13 - i17) - 1);
                    char[] cArr4 = this.buf;
                    cArr4[i17] = '\\';
                    cArr4[i20] = 'u';
                    int i21 = i20 + 1;
                    cArr4[i21] = '2';
                    int i22 = i21 + 1;
                    cArr4[i22] = '0';
                    int i23 = i22 + 1;
                    cArr4[i23] = '2';
                    cArr4[i23 + 1] = '8';
                } else if (c3 == 8233) {
                    int i24 = i17 + 1;
                    char[] cArr5 = this.buf;
                    System.arraycopy(cArr5, i24, cArr5, i17 + 6, (i13 - i17) - 1);
                    char[] cArr6 = this.buf;
                    cArr6[i17] = '\\';
                    cArr6[i24] = 'u';
                    int i25 = i24 + 1;
                    cArr6[i25] = '2';
                    int i26 = i25 + 1;
                    cArr6[i26] = '0';
                    int i27 = i26 + 1;
                    cArr6[i27] = '2';
                    cArr6[i27 + 1] = '9';
                } else if (c3 == '(' || c3 == ')' || c3 == '<' || c3 == '>') {
                    int i28 = i17 + 1;
                    char[] cArr7 = this.buf;
                    System.arraycopy(cArr7, i28, cArr7, i17 + 6, (i13 - i17) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i17] = '\\';
                    int i29 = i28 + 1;
                    cArr8[i28] = 'u';
                    int i30 = i29 + 1;
                    char[] cArr9 = IOUtils.DIGITS;
                    cArr8[i29] = cArr9[(c3 >>> '\f') & 15];
                    int i31 = i30 + 1;
                    cArr8[i30] = cArr9[(c3 >>> '\b') & 15];
                    cArr8[i31] = cArr9[(c3 >>> 4) & 15];
                    cArr8[i31 + 1] = cArr9[c3 & 15];
                } else {
                    byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                    if (c3 >= bArr2.length || bArr2[c3] != 4) {
                        int i32 = i17 + 1;
                        char[] cArr10 = this.buf;
                        System.arraycopy(cArr10, i32, cArr10, i17 + 2, (i13 - i17) - 1);
                        char[] cArr11 = this.buf;
                        cArr11[i17] = '\\';
                        cArr11[i32] = IOUtils.replaceChars[c3];
                    } else {
                        int i33 = i17 + 1;
                        char[] cArr12 = this.buf;
                        System.arraycopy(cArr12, i33, cArr12, i17 + 6, (i13 - i17) - 1);
                        char[] cArr13 = this.buf;
                        cArr13[i17] = '\\';
                        int i34 = i33 + 1;
                        cArr13[i33] = 'u';
                        int i35 = i34 + 1;
                        char[] cArr14 = IOUtils.DIGITS;
                        cArr13[i34] = cArr14[(c3 >>> '\f') & 15];
                        int i36 = i35 + 1;
                        cArr13[i35] = cArr14[(c3 >>> '\b') & 15];
                        cArr13[i36] = cArr14[(c3 >>> 4) & 15];
                        cArr13[i36 + 1] = cArr14[c3 & 15];
                    }
                }
            } else if (i15 > 1) {
                for (int i37 = i16 - i12; i37 < str2.length(); i37++) {
                    char cCharAt = str2.charAt(i37);
                    if (this.browserSecure) {
                        if (cCharAt != '(' && cCharAt != ')') {
                            if (cCharAt == '<' || cCharAt == '>') {
                            }
                        }
                        char[] cArr15 = this.buf;
                        int i38 = i16 + 1;
                        cArr15[i16] = '\\';
                        int i39 = i38 + 1;
                        cArr15[i38] = 'u';
                        int i40 = i39 + 1;
                        char[] cArr16 = IOUtils.DIGITS;
                        cArr15[i39] = cArr16[(cCharAt >>> '\f') & 15];
                        int i41 = i40 + 1;
                        cArr15[i40] = cArr16[(cCharAt >>> '\b') & 15];
                        int i42 = i41 + 1;
                        cArr15[i41] = cArr16[(cCharAt >>> 4) & 15];
                        i16 = i42 + 1;
                        cArr15[i42] = cArr16[cCharAt & 15];
                    }
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if ((cCharAt < bArr3.length && bArr3[cCharAt] != 0) || (cCharAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        char[] cArr17 = this.buf;
                        int i43 = i16 + 1;
                        cArr17[i16] = '\\';
                        if (bArr3[cCharAt] == 4) {
                            int i44 = i43 + 1;
                            cArr17[i43] = 'u';
                            int i45 = i44 + 1;
                            char[] cArr18 = IOUtils.DIGITS;
                            cArr17[i44] = cArr18[(cCharAt >>> '\f') & 15];
                            int i46 = i45 + 1;
                            cArr17[i45] = cArr18[(cCharAt >>> '\b') & 15];
                            int i47 = i46 + 1;
                            cArr17[i46] = cArr18[(cCharAt >>> 4) & 15];
                            i3 = i47 + 1;
                            cArr17[i47] = cArr18[cCharAt & 15];
                        } else {
                            i3 = i43 + 1;
                            cArr17[i43] = IOUtils.replaceChars[cCharAt];
                        }
                        i16 = i3;
                    } else if (cCharAt == 8232 || cCharAt == 8233) {
                        char[] cArr19 = this.buf;
                        int i48 = i16 + 1;
                        cArr19[i16] = '\\';
                        int i49 = i48 + 1;
                        cArr19[i48] = 'u';
                        int i50 = i49 + 1;
                        char[] cArr20 = IOUtils.DIGITS;
                        cArr19[i49] = cArr20[(cCharAt >>> '\f') & 15];
                        int i51 = i50 + 1;
                        cArr19[i50] = cArr20[(cCharAt >>> '\b') & 15];
                        int i52 = i51 + 1;
                        cArr19[i51] = cArr20[(cCharAt >>> 4) & 15];
                        i16 = i52 + 1;
                        cArr19[i52] = cArr20[cCharAt & 15];
                    } else {
                        this.buf[i16] = cCharAt;
                        i16++;
                    }
                }
            }
        }
        this.buf[this.count - 1] = '\"';
    }

    public void writeFloat(float f, boolean z) {
        if (f != f || f == Float.POSITIVE_INFINITY || f == Float.NEGATIVE_INFINITY) {
            writeNull();
            return;
        }
        int i = this.count + 15;
        if (i > this.buf.length) {
            if (this.writer != null) {
                String string = RyuFloat.toString(f);
                write(string, 0, string.length());
                if (z && isEnabled(SerializerFeature.WriteClassName)) {
                    write(70);
                    return;
                }
                return;
            }
            expandCapacity(i);
        }
        this.count += RyuFloat.toString(f, this.buf, this.count);
        if (z && isEnabled(SerializerFeature.WriteClassName)) {
            write(70);
        }
    }

    public void writeHex(byte[] bArr) {
        int length = (bArr.length * 2) + this.count + 3;
        if (length > this.buf.length) {
            expandCapacity(length);
        }
        char[] cArr = this.buf;
        int i = this.count;
        int i2 = i + 1;
        cArr[i] = 'x';
        this.count = i2 + 1;
        cArr[i2] = '\'';
        for (byte b2 : bArr) {
            int i3 = b2 & 255;
            int i4 = i3 >> 4;
            int i5 = i3 & 15;
            char[] cArr2 = this.buf;
            int i6 = this.count;
            int i7 = i6 + 1;
            this.count = i7;
            int i8 = 48;
            cArr2[i6] = (char) (i4 + (i4 < 10 ? 48 : 55));
            this.count = i7 + 1;
            if (i5 >= 10) {
                i8 = 55;
            }
            cArr2[i7] = (char) (i5 + i8);
        }
        char[] cArr3 = this.buf;
        int i9 = this.count;
        this.count = i9 + 1;
        cArr3[i9] = '\'';
    }

    public void writeInt(int i) {
        if (i == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int iStringSize = i < 0 ? IOUtils.stringSize(-i) + 1 : IOUtils.stringSize(i);
        int i2 = this.count + iStringSize;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                char[] cArr = new char[iStringSize];
                IOUtils.getChars(i, iStringSize, cArr);
                write(cArr, 0, iStringSize);
                return;
            }
            expandCapacity(i2);
        }
        IOUtils.getChars(i, i2, this.buf);
        this.count = i2;
    }

    public void writeLong(long j) {
        boolean z = isEnabled(SerializerFeature.BrowserCompatible) && !isEnabled(SerializerFeature.WriteClassName) && (j > 9007199254740991L || j < -9007199254740991L);
        if (j == Long.MIN_VALUE) {
            if (z) {
                write("\"-9223372036854775808\"");
                return;
            } else {
                write("-9223372036854775808");
                return;
            }
        }
        int iStringSize = j < 0 ? IOUtils.stringSize(-j) + 1 : IOUtils.stringSize(j);
        int i = this.count + iStringSize;
        if (z) {
            i += 2;
        }
        if (i > this.buf.length) {
            if (this.writer != null) {
                char[] cArr = new char[iStringSize];
                IOUtils.getChars(j, iStringSize, cArr);
                if (!z) {
                    write(cArr, 0, iStringSize);
                    return;
                }
                write(34);
                write(cArr, 0, iStringSize);
                write(34);
                return;
            }
            expandCapacity(i);
        }
        if (z) {
            char[] cArr2 = this.buf;
            cArr2[this.count] = '\"';
            int i2 = i - 1;
            IOUtils.getChars(j, i2, cArr2);
            this.buf[i2] = '\"';
        } else {
            IOUtils.getChars(j, i, this.buf);
        }
        this.count = i;
    }

    public void writeLongAndChar(long j, char c2) {
        writeLong(j);
        write(c2);
    }

    public void writeNull() {
        write("null");
    }

    public void writeString(String str, char c2) {
        if (!this.useSingleQuotes) {
            writeStringWithDoubleQuote(str, c2);
        } else {
            writeStringWithSingleQuote(str);
            write(c2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02b2 A[PHI: r4 r5 r8 r12
      0x02b2: PHI (r4v44 int) = (r4v42 int), (r4v46 int) binds: [B:168:0x02f0, B:143:0x02ae] A[DONT_GENERATE, DONT_INLINE]
      0x02b2: PHI (r5v35 int) = (r5v5 int), (r5v37 int) binds: [B:168:0x02f0, B:143:0x02ae] A[DONT_GENERATE, DONT_INLINE]
      0x02b2: PHI (r8v20 int) = (r8v10 int), (r8v3 int) binds: [B:168:0x02f0, B:143:0x02ae] A[DONT_GENERATE, DONT_INLINE]
      0x02b2: PHI (r12v13 int) = (r12v11 int), (r12v15 int) binds: [B:168:0x02f0, B:143:0x02ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeStringWithDoubleQuote(String str, char c2) {
        if (str == null) {
            writeNull();
            if (c2 != 0) {
                write(c2);
                return;
            }
            return;
        }
        int length = str.length();
        int i = this.count + length + 2;
        if (c2 != 0) {
            i++;
        }
        char c3 = '>';
        if (i > this.buf.length) {
            if (this.writer != null) {
                write(34);
                int i2 = 0;
                while (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    if (isEnabled(SerializerFeature.BrowserSecure) && (cCharAt == '(' || cCharAt == ')' || cCharAt == '<' || cCharAt == c3)) {
                        write(92);
                        write(117);
                        char[] cArr = IOUtils.DIGITS;
                        write(cArr[(cCharAt >>> '\f') & 15]);
                        write(cArr[(cCharAt >>> '\b') & 15]);
                        write(cArr[(cCharAt >>> 4) & 15]);
                        write(cArr[cCharAt & 15]);
                    } else if (!isEnabled(SerializerFeature.BrowserCompatible)) {
                        byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                        if ((cCharAt < bArr.length && bArr[cCharAt] != 0) || (cCharAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                            write(92);
                            if (bArr[cCharAt] == 4) {
                                write(117);
                                char[] cArr2 = IOUtils.DIGITS;
                                write(cArr2[(cCharAt >>> '\f') & 15]);
                                write(cArr2[(cCharAt >>> '\b') & 15]);
                                write(cArr2[(cCharAt >>> 4) & 15]);
                                write(cArr2[cCharAt & 15]);
                            } else {
                                write(IOUtils.replaceChars[cCharAt]);
                            }
                        }
                    } else if (cCharAt == '\b' || cCharAt == '\f' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\"' || cCharAt == '/' || cCharAt == '\\') {
                        write(92);
                        write(IOUtils.replaceChars[cCharAt]);
                    } else if (cCharAt < ' ') {
                        write(92);
                        write(117);
                        write(48);
                        write(48);
                        char[] cArr3 = IOUtils.ASCII_CHARS;
                        int i3 = cCharAt * 2;
                        write(cArr3[i3]);
                        write(cArr3[i3 + 1]);
                    } else if (cCharAt >= 127) {
                        write(92);
                        write(117);
                        char[] cArr4 = IOUtils.DIGITS;
                        write(cArr4[(cCharAt >>> '\f') & 15]);
                        write(cArr4[(cCharAt >>> '\b') & 15]);
                        write(cArr4[(cCharAt >>> 4) & 15]);
                        write(cArr4[cCharAt & 15]);
                    } else {
                        write(cCharAt);
                    }
                    i2++;
                    c3 = '>';
                }
                write(34);
                if (c2 != 0) {
                    write(c2);
                    return;
                }
                return;
            }
            expandCapacity(i);
        }
        int i4 = this.count;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr5 = this.buf;
        cArr5[i4] = '\"';
        str.getChars(0, length, cArr5, i5);
        this.count = i;
        int i7 = -1;
        if (isEnabled(SerializerFeature.BrowserCompatible)) {
            for (int i8 = i5; i8 < i6; i8++) {
                char c4 = this.buf[i8];
                if (c4 == '\"' || c4 == '/' || c4 == '\\' || c4 == '\b' || c4 == '\f' || c4 == '\n' || c4 == '\r' || c4 == '\t') {
                    i++;
                } else if (c4 < ' ' || c4 >= 127) {
                    i += 5;
                }
                i7 = i8;
            }
            if (i > this.buf.length) {
                expandCapacity(i);
            }
            this.count = i;
            while (i7 >= i5) {
                char[] cArr6 = this.buf;
                char c5 = cArr6[i7];
                if (c5 == '\b' || c5 == '\f' || c5 == '\n' || c5 == '\r' || c5 == '\t') {
                    int i9 = i7 + 1;
                    System.arraycopy(cArr6, i9, cArr6, i7 + 2, (i6 - i7) - 1);
                    char[] cArr7 = this.buf;
                    cArr7[i7] = '\\';
                    cArr7[i9] = IOUtils.replaceChars[c5];
                } else if (c5 == '\"' || c5 == '/' || c5 == '\\') {
                    int i10 = i7 + 1;
                    System.arraycopy(cArr6, i10, cArr6, i7 + 2, (i6 - i7) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i7] = '\\';
                    cArr8[i10] = c5;
                } else {
                    if (c5 < ' ') {
                        int i11 = i7 + 1;
                        System.arraycopy(cArr6, i11, cArr6, i7 + 6, (i6 - i7) - 1);
                        char[] cArr9 = this.buf;
                        cArr9[i7] = '\\';
                        cArr9[i11] = 'u';
                        cArr9[i7 + 2] = '0';
                        cArr9[i7 + 3] = '0';
                        char[] cArr10 = IOUtils.ASCII_CHARS;
                        int i12 = c5 * 2;
                        cArr9[i7 + 4] = cArr10[i12];
                        cArr9[i7 + 5] = cArr10[i12 + 1];
                    } else if (c5 >= 127) {
                        int i13 = i7 + 1;
                        System.arraycopy(cArr6, i13, cArr6, i7 + 6, (i6 - i7) - 1);
                        char[] cArr11 = this.buf;
                        cArr11[i7] = '\\';
                        cArr11[i13] = 'u';
                        char[] cArr12 = IOUtils.DIGITS;
                        cArr11[i7 + 2] = cArr12[(c5 >>> '\f') & 15];
                        cArr11[i7 + 3] = cArr12[(c5 >>> '\b') & 15];
                        cArr11[i7 + 4] = cArr12[(c5 >>> 4) & 15];
                        cArr11[i7 + 5] = cArr12[c5 & 15];
                    } else {
                        i7--;
                    }
                    i6 += 5;
                    i7--;
                }
                i6++;
                i7--;
            }
            if (c2 == 0) {
                this.buf[this.count - 1] = '\"';
                return;
            }
            char[] cArr13 = this.buf;
            int i14 = this.count;
            cArr13[i14 - 2] = '\"';
            cArr13[i14 - 1] = c2;
            return;
        }
        int i15 = -1;
        int i16 = 0;
        char c6 = 0;
        int i17 = -1;
        for (int i18 = i5; i18 < i6; i18++) {
            char c7 = this.buf[i18];
            if (c7 < ']') {
                if ((c7 < '@' && (this.sepcialBits & (1 << c7)) != 0) || c7 == '\\') {
                    i16++;
                    if (c7 == '(' || c7 == ')' || c7 == '<' || c7 == '>') {
                        i += 4;
                        i7 = -1;
                        if (i15 != -1) {
                            i15 = i18;
                            i17 = i15;
                        } else {
                            i17 = i18;
                        }
                    } else {
                        byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                        if (c7 < bArr2.length && bArr2[c7] == 4) {
                        }
                        i7 = -1;
                        if (i15 != -1) {
                        }
                    }
                } else {
                    i7 = -1;
                }
            } else if (c7 >= 127 && (c7 == 8232 || c7 == 8233 || c7 < 160)) {
                if (i15 == i7) {
                    i15 = i18;
                }
                i16++;
                i += 4;
                i17 = i18;
            }
            c6 = c7;
        }
        if (i16 > 0) {
            int i19 = i + i16;
            if (i19 > this.buf.length) {
                expandCapacity(i19);
            }
            this.count = i19;
            if (i16 == 1) {
                if (c6 == 8232) {
                    int i20 = i17 + 1;
                    char[] cArr14 = this.buf;
                    System.arraycopy(cArr14, i20, cArr14, i17 + 6, (i6 - i17) - 1);
                    char[] cArr15 = this.buf;
                    cArr15[i17] = '\\';
                    cArr15[i20] = 'u';
                    int i21 = i20 + 1;
                    cArr15[i21] = '2';
                    int i22 = i21 + 1;
                    cArr15[i22] = '0';
                    int i23 = i22 + 1;
                    cArr15[i23] = '2';
                    cArr15[i23 + 1] = '8';
                } else if (c6 == 8233) {
                    int i24 = i17 + 1;
                    char[] cArr16 = this.buf;
                    System.arraycopy(cArr16, i24, cArr16, i17 + 6, (i6 - i17) - 1);
                    char[] cArr17 = this.buf;
                    cArr17[i17] = '\\';
                    cArr17[i24] = 'u';
                    int i25 = i24 + 1;
                    cArr17[i25] = '2';
                    int i26 = i25 + 1;
                    cArr17[i26] = '0';
                    int i27 = i26 + 1;
                    cArr17[i27] = '2';
                    cArr17[i27 + 1] = '9';
                } else if (c6 == '(' || c6 == ')' || c6 == '<' || c6 == '>') {
                    int i28 = i17 + 1;
                    char[] cArr18 = this.buf;
                    System.arraycopy(cArr18, i28, cArr18, i17 + 6, (i6 - i17) - 1);
                    char[] cArr19 = this.buf;
                    cArr19[i17] = '\\';
                    cArr19[i28] = 'u';
                    int i29 = i28 + 1;
                    char[] cArr20 = IOUtils.DIGITS;
                    cArr19[i29] = cArr20[(c6 >>> '\f') & 15];
                    int i30 = i29 + 1;
                    cArr19[i30] = cArr20[(c6 >>> '\b') & 15];
                    int i31 = i30 + 1;
                    cArr19[i31] = cArr20[(c6 >>> 4) & 15];
                    cArr19[i31 + 1] = cArr20[c6 & 15];
                } else {
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if (c6 >= bArr3.length || bArr3[c6] != 4) {
                        int i32 = i17 + 1;
                        char[] cArr21 = this.buf;
                        System.arraycopy(cArr21, i32, cArr21, i17 + 2, (i6 - i17) - 1);
                        char[] cArr22 = this.buf;
                        cArr22[i17] = '\\';
                        cArr22[i32] = IOUtils.replaceChars[c6];
                    } else {
                        int i33 = i17 + 1;
                        char[] cArr23 = this.buf;
                        System.arraycopy(cArr23, i33, cArr23, i17 + 6, (i6 - i17) - 1);
                        char[] cArr24 = this.buf;
                        cArr24[i17] = '\\';
                        int i34 = i33 + 1;
                        cArr24[i33] = 'u';
                        int i35 = i34 + 1;
                        char[] cArr25 = IOUtils.DIGITS;
                        cArr24[i34] = cArr25[(c6 >>> '\f') & 15];
                        int i36 = i35 + 1;
                        cArr24[i35] = cArr25[(c6 >>> '\b') & 15];
                        cArr24[i36] = cArr25[(c6 >>> 4) & 15];
                        cArr24[i36 + 1] = cArr25[c6 & 15];
                    }
                }
            } else if (i16 > 1) {
                for (int i37 = i15 - i5; i37 < str.length(); i37++) {
                    char cCharAt2 = str.charAt(i37);
                    if (this.browserSecure) {
                        if (cCharAt2 != '(' && cCharAt2 != ')') {
                            if (cCharAt2 == '<' || cCharAt2 == '>') {
                            }
                        }
                        char[] cArr26 = this.buf;
                        int i38 = i15 + 1;
                        cArr26[i15] = '\\';
                        int i39 = i38 + 1;
                        cArr26[i38] = 'u';
                        int i40 = i39 + 1;
                        char[] cArr27 = IOUtils.DIGITS;
                        cArr26[i39] = cArr27[(cCharAt2 >>> '\f') & 15];
                        int i41 = i40 + 1;
                        cArr26[i40] = cArr27[(cCharAt2 >>> '\b') & 15];
                        int i42 = i41 + 1;
                        cArr26[i41] = cArr27[(cCharAt2 >>> 4) & 15];
                        i15 = i42 + 1;
                        cArr26[i42] = cArr27[cCharAt2 & 15];
                    }
                    byte[] bArr4 = IOUtils.specicalFlags_doubleQuotes;
                    if ((cCharAt2 < bArr4.length && bArr4[cCharAt2] != 0) || (cCharAt2 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        char[] cArr28 = this.buf;
                        int i43 = i15 + 1;
                        cArr28[i15] = '\\';
                        if (bArr4[cCharAt2] == 4) {
                            int i44 = i43 + 1;
                            cArr28[i43] = 'u';
                            int i45 = i44 + 1;
                            char[] cArr29 = IOUtils.DIGITS;
                            cArr28[i44] = cArr29[(cCharAt2 >>> '\f') & 15];
                            int i46 = i45 + 1;
                            cArr28[i45] = cArr29[(cCharAt2 >>> '\b') & 15];
                            int i47 = i46 + 1;
                            cArr28[i46] = cArr29[(cCharAt2 >>> 4) & 15];
                            i15 = i47 + 1;
                            cArr28[i47] = cArr29[cCharAt2 & 15];
                        } else {
                            i15 = i43 + 1;
                            cArr28[i43] = IOUtils.replaceChars[cCharAt2];
                        }
                    } else if (cCharAt2 == 8232 || cCharAt2 == 8233) {
                        char[] cArr30 = this.buf;
                        int i48 = i15 + 1;
                        cArr30[i15] = '\\';
                        int i49 = i48 + 1;
                        cArr30[i48] = 'u';
                        int i50 = i49 + 1;
                        char[] cArr31 = IOUtils.DIGITS;
                        cArr30[i49] = cArr31[(cCharAt2 >>> '\f') & 15];
                        int i51 = i50 + 1;
                        cArr30[i50] = cArr31[(cCharAt2 >>> '\b') & 15];
                        int i52 = i51 + 1;
                        cArr30[i51] = cArr31[(cCharAt2 >>> 4) & 15];
                        i15 = i52 + 1;
                        cArr30[i52] = cArr31[cCharAt2 & 15];
                    } else {
                        this.buf[i15] = cCharAt2;
                        i15++;
                    }
                }
            }
        }
        if (c2 == 0) {
            this.buf[this.count - 1] = '\"';
            return;
        }
        char[] cArr32 = this.buf;
        int i53 = this.count;
        cArr32[i53 - 2] = '\"';
        cArr32[i53 - 1] = c2;
    }

    public void writeStringWithSingleQuote(String str) {
        int i = 0;
        if (str == null) {
            int i2 = this.count + 4;
            if (i2 > this.buf.length) {
                expandCapacity(i2);
            }
            "null".getChars(0, 4, this.buf, this.count);
            this.count = i2;
            return;
        }
        int length = str.length();
        int i3 = this.count + length + 2;
        if (i3 > this.buf.length) {
            if (this.writer != null) {
                write(39);
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt <= '\r' || cCharAt == '\\' || cCharAt == '\'' || (cCharAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        write(92);
                        write(IOUtils.replaceChars[cCharAt]);
                    } else {
                        write(cCharAt);
                    }
                    i++;
                }
                write(39);
                return;
            }
            expandCapacity(i3);
        }
        int i4 = this.count;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.buf;
        cArr[i4] = '\'';
        str.getChars(0, length, cArr, i5);
        this.count = i3;
        int i7 = -1;
        char c2 = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c3 = this.buf[i8];
            if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c2 = c3;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.buf.length) {
            expandCapacity(i9);
        }
        this.count = i9;
        if (i == 1) {
            char[] cArr2 = this.buf;
            int i10 = i7 + 1;
            System.arraycopy(cArr2, i10, cArr2, i7 + 2, (i6 - i7) - 1);
            char[] cArr3 = this.buf;
            cArr3[i7] = '\\';
            cArr3[i10] = IOUtils.replaceChars[c2];
        } else if (i > 1) {
            char[] cArr4 = this.buf;
            int i11 = i7 + 1;
            System.arraycopy(cArr4, i11, cArr4, i7 + 2, (i6 - i7) - 1);
            char[] cArr5 = this.buf;
            cArr5[i7] = '\\';
            cArr5[i11] = IOUtils.replaceChars[c2];
            int i12 = i6 + 1;
            for (int i13 = i11 - 2; i13 >= i5; i13--) {
                char c4 = this.buf[i13];
                if (c4 <= '\r' || c4 == '\\' || c4 == '\'' || (c4 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                    char[] cArr6 = this.buf;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr6, i14, cArr6, i13 + 2, (i12 - i13) - 1);
                    char[] cArr7 = this.buf;
                    cArr7[i13] = '\\';
                    cArr7[i14] = IOUtils.replaceChars[c4];
                    i12++;
                }
            }
        }
        this.buf[this.count - 1] = '\'';
    }

    public void writeTo(Writer writer) throws IOException {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        writer.write(this.buf, 0, this.count);
    }

    public int writeToEx(OutputStream outputStream, Charset charset) throws IOException {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        if (charset == IOUtils.UTF8) {
            return encodeToUTF8(outputStream);
        }
        byte[] bytes = new String(this.buf, 0, this.count).getBytes(charset);
        outputStream.write(bytes);
        return bytes.length;
    }

    public SerializeWriter(Writer writer) {
        this(writer, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
    }

    public boolean isEnabled(int i) {
        return (i & this.features) != 0;
    }

    public void writeFieldName(String str, boolean z) {
        if (str == null) {
            write("null:");
            return;
        }
        if (this.useSingleQuotes) {
            if (!this.quoteFieldNames) {
                writeKeyWithSingleQuoteIfHasSpecial(str);
                return;
            } else {
                writeStringWithSingleQuote(str);
                write(58);
                return;
            }
        }
        if (this.quoteFieldNames) {
            writeStringWithDoubleQuote(str, ':');
            return;
        }
        boolean z2 = true;
        boolean z3 = str.length() == 0;
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                z2 = z3;
                break;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt < '@' && (this.sepcialBits & (1 << cCharAt)) != 0) || cCharAt == '\\') {
                break;
            } else {
                i++;
            }
        }
        if (z2) {
            writeStringWithDoubleQuote(str, ':');
        } else {
            write(str);
            write(58);
        }
    }

    public void writeNull(SerializerFeature serializerFeature) {
        writeNull(0, serializerFeature.mask);
    }

    public SerializeWriter(SerializerFeature... serializerFeatureArr) {
        this((Writer) null, serializerFeatureArr);
    }

    public void writeNull(int i, int i2) {
        if ((i & i2) == 0 && (this.features & i2) == 0) {
            writeNull();
            return;
        }
        int i3 = SerializerFeature.WriteMapNullValue.mask;
        if ((i & i3) != 0 && (i & (~i3) & SerializerFeature.WRITE_MAP_NULL_FEATURES) == 0) {
            writeNull();
            return;
        }
        if (i2 == SerializerFeature.WriteNullListAsEmpty.mask) {
            write(StringUtil.EMPTY_LIST_STRING);
            return;
        }
        if (i2 == SerializerFeature.WriteNullStringAsEmpty.mask) {
            writeString("");
            return;
        }
        if (i2 == SerializerFeature.WriteNullBooleanAsFalse.mask) {
            write(RequestConstant.FALSE);
        } else if (i2 == SerializerFeature.WriteNullNumberAsZero.mask) {
            write(48);
        } else {
            writeNull();
        }
    }

    public SerializeWriter(Writer writer, SerializerFeature... serializerFeatureArr) {
        this(writer, 0, serializerFeatureArr);
    }

    public byte[] toBytes(Charset charset) {
        if (this.writer == null) {
            if (charset == IOUtils.UTF8) {
                return encodeToUTF8Bytes();
            }
            return new String(this.buf, 0, this.count).getBytes(charset);
        }
        throw new UnsupportedOperationException("writer not null");
    }

    public void writeTo(OutputStream outputStream, String str) throws IOException {
        writeTo(outputStream, Charset.forName(str));
    }

    public SerializeWriter(Writer writer, int i, SerializerFeature... serializerFeatureArr) {
        this.maxBufSize = -1;
        this.writer = writer;
        ThreadLocal<char[]> threadLocal = bufLocal;
        char[] cArr = threadLocal.get();
        this.buf = cArr;
        if (cArr != null) {
            threadLocal.set(null);
        } else {
            this.buf = new char[2048];
        }
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i |= serializerFeature.getMask();
        }
        this.features = i;
        computeFeatures();
    }

    public void writeFieldValue(char c2, String str, boolean z) {
        if (!this.quoteFieldNames) {
            write(c2);
            writeFieldName(str);
            write(z);
            return;
        }
        int i = z ? 4 : 5;
        int length = str.length();
        int i2 = this.count + length + 4 + i;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c2);
                writeString(str);
                write(58);
                write(z);
                return;
            }
            expandCapacity(i2);
        }
        int i3 = this.count;
        this.count = i2;
        char[] cArr = this.buf;
        cArr[i3] = c2;
        int i4 = i3 + length + 1;
        cArr[i3 + 1] = this.keySeperator;
        str.getChars(0, length, cArr, i3 + 2);
        char[] cArr2 = this.buf;
        cArr2[i4 + 1] = this.keySeperator;
        if (z) {
            System.arraycopy(VALUE_TRUE, 0, cArr2, i4 + 2, 5);
        } else {
            System.arraycopy(VALUE_FALSE, 0, cArr2, i4 + 2, 6);
        }
    }

    public void writeString(String str) {
        if (this.useSingleQuotes) {
            writeStringWithSingleQuote(str);
        } else {
            writeStringWithDoubleQuote(str, (char) 0);
        }
    }

    public void writeTo(OutputStream outputStream, Charset charset) throws IOException {
        writeToEx(outputStream, charset);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence) {
        String string = charSequence == null ? "null" : charSequence.toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.count + i2;
        if (i4 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i4);
            } else {
                do {
                    char[] cArr2 = this.buf;
                    int length = cArr2.length;
                    int i5 = this.count;
                    int i6 = length - i5;
                    System.arraycopy(cArr, i, cArr2, i5, i6);
                    this.count = this.buf.length;
                    flush();
                    i2 -= i6;
                    i += i6;
                } while (i2 > this.buf.length);
                i4 = i2;
            }
        }
        System.arraycopy(cArr, i, this.buf, this.count, i2);
        this.count = i4;
    }

    public void writeString(char[] cArr) {
        if (this.useSingleQuotes) {
            writeStringWithSingleQuote(cArr);
        } else {
            writeStringWithDoubleQuote(new String(cArr), (char) 0);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String string = charSequence.subSequence(i, i2).toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(char c2) {
        write(c2);
        return this;
    }

    public SerializeWriter(int i) {
        this((Writer) null, i);
    }

    public SerializeWriter(Writer writer, int i) {
        this.maxBufSize = -1;
        this.writer = writer;
        if (i > 0) {
            this.buf = new char[i];
            computeFeatures();
            return;
        }
        throw new IllegalArgumentException(xo4.a("Negative initial size: ", i));
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        int i4 = this.count + i2;
        if (i4 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i4);
            } else {
                while (true) {
                    char[] cArr = this.buf;
                    int length = cArr.length;
                    int i5 = this.count;
                    int i6 = length - i5;
                    i3 = i + i6;
                    str.getChars(i, i3, cArr, i5);
                    this.count = this.buf.length;
                    flush();
                    i2 -= i6;
                    if (i2 <= this.buf.length) {
                        break;
                    } else {
                        i = i3;
                    }
                }
                i4 = i2;
                i = i3;
            }
        }
        str.getChars(i, i2 + i, this.buf, this.count);
        this.count = i4;
    }

    public void writeFieldValue(char c2, String str, int i) {
        if (i != Integer.MIN_VALUE && this.quoteFieldNames) {
            int iStringSize = i < 0 ? IOUtils.stringSize(-i) + 1 : IOUtils.stringSize(i);
            int length = str.length();
            int i2 = this.count + length + 4 + iStringSize;
            if (i2 > this.buf.length) {
                if (this.writer != null) {
                    write(c2);
                    writeFieldName(str);
                    writeInt(i);
                    return;
                }
                expandCapacity(i2);
            }
            int i3 = this.count;
            this.count = i2;
            char[] cArr = this.buf;
            cArr[i3] = c2;
            int i4 = i3 + length + 1;
            cArr[i3 + 1] = this.keySeperator;
            str.getChars(0, length, cArr, i3 + 2);
            char[] cArr2 = this.buf;
            cArr2[i4 + 1] = this.keySeperator;
            cArr2[i4 + 2] = ':';
            IOUtils.getChars(i, this.count, cArr2);
            return;
        }
        write(c2);
        writeFieldName(str);
        writeInt(i);
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            writeNull();
        } else {
            write(str, 0, str.length());
        }
    }

    public void write(List<String> list) {
        boolean z;
        int i;
        if (list.isEmpty()) {
            write(StringUtil.EMPTY_LIST_STRING);
            return;
        }
        int i2 = this.count;
        int size = list.size();
        int i3 = i2;
        int i4 = 0;
        while (i4 < size) {
            String str = list.get(i4);
            if (str == null) {
                z = true;
            } else {
                int length = str.length();
                z = false;
                for (int i5 = 0; i5 < length; i5++) {
                    char cCharAt = str.charAt(i5);
                    z = cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\\';
                    if (z) {
                        break;
                    }
                }
            }
            if (z) {
                this.count = i2;
                write(91);
                for (int i6 = 0; i6 < list.size(); i6++) {
                    String str2 = list.get(i6);
                    if (i6 != 0) {
                        write(44);
                    }
                    if (str2 == null) {
                        write("null");
                    } else {
                        writeStringWithDoubleQuote(str2, (char) 0);
                    }
                }
                write(93);
                return;
            }
            int length2 = str.length() + i3 + 3;
            if (i4 == list.size() - 1) {
                length2++;
            }
            if (length2 > this.buf.length) {
                this.count = i3;
                expandCapacity(length2);
            }
            if (i4 == 0) {
                i = i3 + 1;
                this.buf[i3] = '[';
            } else {
                i = i3 + 1;
                this.buf[i3] = ',';
            }
            int i7 = i + 1;
            this.buf[i] = '\"';
            str.getChars(0, str.length(), this.buf, i7);
            int length3 = str.length() + i7;
            this.buf[length3] = '\"';
            i4++;
            i3 = length3 + 1;
        }
        this.buf[i3] = ']';
        this.count = i3 + 1;
    }

    public void writeStringWithSingleQuote(char[] cArr) {
        int i = 0;
        if (cArr == null) {
            int i2 = this.count + 4;
            if (i2 > this.buf.length) {
                expandCapacity(i2);
            }
            "null".getChars(0, 4, this.buf, this.count);
            this.count = i2;
            return;
        }
        int length = cArr.length;
        int i3 = this.count + length + 2;
        if (i3 > this.buf.length) {
            if (this.writer != null) {
                write(39);
                while (i < cArr.length) {
                    char c2 = cArr[i];
                    if (c2 > '\r' && c2 != '\\' && c2 != '\'' && (c2 != '/' || !isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        write(c2);
                    } else {
                        write(92);
                        write(IOUtils.replaceChars[c2]);
                    }
                    i++;
                }
                write(39);
                return;
            }
            expandCapacity(i3);
        }
        int i4 = this.count;
        int i5 = i4 + 1;
        int i6 = length + i5;
        char[] cArr2 = this.buf;
        cArr2[i4] = '\'';
        System.arraycopy(cArr, 0, cArr2, i5, cArr.length);
        this.count = i3;
        int i7 = -1;
        char c3 = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c4 = this.buf[i8];
            if (c4 <= '\r' || c4 == '\\' || c4 == '\'' || (c4 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c3 = c4;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.buf.length) {
            expandCapacity(i9);
        }
        this.count = i9;
        if (i == 1) {
            char[] cArr3 = this.buf;
            int i10 = i7 + 1;
            System.arraycopy(cArr3, i10, cArr3, i7 + 2, (i6 - i7) - 1);
            char[] cArr4 = this.buf;
            cArr4[i7] = '\\';
            cArr4[i10] = IOUtils.replaceChars[c3];
        } else if (i > 1) {
            char[] cArr5 = this.buf;
            int i11 = i7 + 1;
            System.arraycopy(cArr5, i11, cArr5, i7 + 2, (i6 - i7) - 1);
            char[] cArr6 = this.buf;
            cArr6[i7] = '\\';
            cArr6[i11] = IOUtils.replaceChars[c3];
            int i12 = i6 + 1;
            for (int i13 = i11 - 2; i13 >= i5; i13--) {
                char c5 = this.buf[i13];
                if (c5 <= '\r' || c5 == '\\' || c5 == '\'' || (c5 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                    char[] cArr7 = this.buf;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr7, i14, cArr7, i13 + 2, (i12 - i13) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i13] = '\\';
                    cArr8[i14] = IOUtils.replaceChars[c5];
                    i12++;
                }
            }
        }
        this.buf[this.count - 1] = '\'';
    }

    public void writeFieldValue(char c2, String str, long j) {
        if (j != Long.MIN_VALUE && this.quoteFieldNames && !isEnabled(SerializerFeature.BrowserCompatible.mask)) {
            int iStringSize = j < 0 ? IOUtils.stringSize(-j) + 1 : IOUtils.stringSize(j);
            int length = str.length();
            int i = this.count + length + 4 + iStringSize;
            if (i > this.buf.length) {
                if (this.writer != null) {
                    write(c2);
                    writeFieldName(str);
                    writeLong(j);
                    return;
                }
                expandCapacity(i);
            }
            int i2 = this.count;
            this.count = i;
            char[] cArr = this.buf;
            cArr[i2] = c2;
            int i3 = i2 + length + 1;
            cArr[i2 + 1] = this.keySeperator;
            str.getChars(0, length, cArr, i2 + 2);
            char[] cArr2 = this.buf;
            cArr2[i3 + 1] = this.keySeperator;
            cArr2[i3 + 2] = ':';
            IOUtils.getChars(j, this.count, cArr2);
            return;
        }
        write(c2);
        writeFieldName(str);
        writeLong(j);
    }

    public void write(boolean z) {
        if (z) {
            write(RequestConstant.TRUE);
        } else {
            write(RequestConstant.FALSE);
        }
    }

    public void writeFieldValue(char c2, String str, float f) {
        write(c2);
        writeFieldName(str);
        writeFloat(f, false);
    }

    public void writeFieldValue(char c2, String str, double d) {
        write(c2);
        writeFieldName(str);
        writeDouble(d, false);
    }

    public void writeFieldValue(char c2, String str, String str2) {
        if (this.quoteFieldNames) {
            if (this.useSingleQuotes) {
                write(c2);
                writeFieldName(str);
                if (str2 == null) {
                    writeNull();
                    return;
                } else {
                    writeString(str2);
                    return;
                }
            }
            if (isEnabled(SerializerFeature.BrowserCompatible)) {
                write(c2);
                writeStringWithDoubleQuote(str, ':');
                writeStringWithDoubleQuote(str2, (char) 0);
                return;
            }
            writeFieldValueStringWithDoubleQuoteCheck(c2, str, str2);
            return;
        }
        write(c2);
        writeFieldName(str);
        if (str2 == null) {
            writeNull();
        } else {
            writeString(str2);
        }
    }

    public void writeFieldValue(char c2, String str, Enum<?> r4) {
        if (r4 == null) {
            write(c2);
            writeFieldName(str);
            writeNull();
        } else if (this.writeEnumUsingName && !this.writeEnumUsingToString) {
            writeEnumFieldValue(c2, str, r4.name());
        } else if (this.writeEnumUsingToString) {
            writeEnumFieldValue(c2, str, r4.toString());
        } else {
            writeFieldValue(c2, str, r4.ordinal());
        }
    }

    public void writeFieldValue(char c2, String str, BigDecimal bigDecimal) {
        String string;
        write(c2);
        writeFieldName(str);
        if (bigDecimal == null) {
            writeNull();
            return;
        }
        int iScale = bigDecimal.scale();
        if (isEnabled(SerializerFeature.WriteBigDecimalAsPlain) && iScale >= -100 && iScale < 100) {
            string = bigDecimal.toPlainString();
        } else {
            string = bigDecimal.toString();
        }
        write(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeStringWithDoubleQuote(char[] cArr, char c2) {
        int i;
        if (cArr == null) {
            writeNull();
            if (c2 != 0) {
                write(c2);
                return;
            }
            return;
        }
        int length = cArr.length;
        int i2 = this.count + length + 2;
        if (c2 != 0) {
            i2++;
        }
        char c3 = '>';
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(34);
                int i3 = 0;
                while (i3 < cArr.length) {
                    char c4 = cArr[i3];
                    if (isEnabled(SerializerFeature.BrowserSecure) && (c4 == '(' || c4 == ')' || c4 == '<' || c4 == c3)) {
                        write(92);
                        write(117);
                        char[] cArr2 = IOUtils.DIGITS;
                        write(cArr2[(c4 >>> '\f') & 15]);
                        write(cArr2[(c4 >>> '\b') & 15]);
                        write(cArr2[(c4 >>> 4) & 15]);
                        write(cArr2[c4 & 15]);
                    } else if (!isEnabled(SerializerFeature.BrowserCompatible)) {
                        byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                        if ((c4 < bArr.length && bArr[c4] != 0) || (c4 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                            write(92);
                            if (bArr[c4] == 4) {
                                write(117);
                                char[] cArr3 = IOUtils.DIGITS;
                                write(cArr3[(c4 >>> '\f') & 15]);
                                write(cArr3[(c4 >>> '\b') & 15]);
                                write(cArr3[(c4 >>> 4) & 15]);
                                write(cArr3[c4 & 15]);
                            } else {
                                write(IOUtils.replaceChars[c4]);
                            }
                        }
                    } else if (c4 == '\b' || c4 == '\f' || c4 == '\n' || c4 == '\r' || c4 == '\t' || c4 == '\"' || c4 == '/' || c4 == '\\') {
                        write(92);
                        write(IOUtils.replaceChars[c4]);
                    } else if (c4 < ' ') {
                        write(92);
                        write(117);
                        write(48);
                        write(48);
                        char[] cArr4 = IOUtils.ASCII_CHARS;
                        int i4 = c4 * 2;
                        write(cArr4[i4]);
                        write(cArr4[i4 + 1]);
                    } else if (c4 >= 127) {
                        write(92);
                        write(117);
                        char[] cArr5 = IOUtils.DIGITS;
                        write(cArr5[(c4 >>> '\f') & 15]);
                        write(cArr5[(c4 >>> '\b') & 15]);
                        write(cArr5[(c4 >>> 4) & 15]);
                        write(cArr5[c4 & 15]);
                    } else {
                        write(c4);
                    }
                    i3++;
                    c3 = '>';
                }
                write(34);
                if (c2 != 0) {
                    write(c2);
                    return;
                }
                return;
            }
            expandCapacity(i2);
        }
        int i5 = this.count;
        int i6 = i5 + 1;
        int i7 = length + i6;
        char[] cArr6 = this.buf;
        cArr6[i5] = '\"';
        System.arraycopy(cArr, 0, cArr6, i6, cArr.length);
        this.count = i2;
        int i8 = -1;
        if (isEnabled(SerializerFeature.BrowserCompatible)) {
            for (int i9 = i6; i9 < i7; i9++) {
                char c5 = this.buf[i9];
                if (c5 == '\"' || c5 == '/' || c5 == '\\' || c5 == '\b' || c5 == '\f' || c5 == '\n' || c5 == '\r' || c5 == '\t') {
                    i2++;
                } else if (c5 < ' ' || c5 >= 127) {
                    i2 += 5;
                }
                i8 = i9;
            }
            if (i2 > this.buf.length) {
                expandCapacity(i2);
            }
            this.count = i2;
            while (i8 >= i6) {
                char[] cArr7 = this.buf;
                char c6 = cArr7[i8];
                if (c6 == '\b' || c6 == '\f' || c6 == '\n' || c6 == '\r' || c6 == '\t') {
                    int i10 = i8 + 1;
                    System.arraycopy(cArr7, i10, cArr7, i8 + 2, (i7 - i8) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i8] = '\\';
                    cArr8[i10] = IOUtils.replaceChars[c6];
                } else if (c6 == '\"' || c6 == '/' || c6 == '\\') {
                    int i11 = i8 + 1;
                    System.arraycopy(cArr7, i11, cArr7, i8 + 2, (i7 - i8) - 1);
                    char[] cArr9 = this.buf;
                    cArr9[i8] = '\\';
                    cArr9[i11] = c6;
                } else {
                    if (c6 < ' ') {
                        int i12 = i8 + 1;
                        System.arraycopy(cArr7, i12, cArr7, i8 + 6, (i7 - i8) - 1);
                        char[] cArr10 = this.buf;
                        cArr10[i8] = '\\';
                        cArr10[i12] = 'u';
                        cArr10[i8 + 2] = '0';
                        cArr10[i8 + 3] = '0';
                        char[] cArr11 = IOUtils.ASCII_CHARS;
                        int i13 = c6 * 2;
                        cArr10[i8 + 4] = cArr11[i13];
                        cArr10[i8 + 5] = cArr11[i13 + 1];
                    } else if (c6 >= 127) {
                        int i14 = i8 + 1;
                        System.arraycopy(cArr7, i14, cArr7, i8 + 6, (i7 - i8) - 1);
                        char[] cArr12 = this.buf;
                        cArr12[i8] = '\\';
                        cArr12[i14] = 'u';
                        char[] cArr13 = IOUtils.DIGITS;
                        cArr12[i8 + 2] = cArr13[(c6 >>> '\f') & 15];
                        cArr12[i8 + 3] = cArr13[(c6 >>> '\b') & 15];
                        cArr12[i8 + 4] = cArr13[(c6 >>> 4) & 15];
                        cArr12[i8 + 5] = cArr13[c6 & 15];
                    } else {
                        i8--;
                    }
                    i7 += 5;
                    i8--;
                }
                i7++;
                i8--;
            }
            if (c2 != 0) {
                char[] cArr14 = this.buf;
                int i15 = this.count;
                cArr14[i15 - 2] = '\"';
                cArr14[i15 - 1] = c2;
                return;
            }
            this.buf[this.count - 1] = '\"';
            return;
        }
        int i16 = i6;
        int i17 = -1;
        int i18 = 0;
        char c7 = 0;
        int i19 = -1;
        while (i16 < i7) {
            char c8 = this.buf[i16];
            if (c8 < ']') {
                int i20 = i17;
                if ((c8 < '@' && (this.sepcialBits & (1 << c8)) != 0) || c8 == '\\') {
                    i18++;
                    if (c8 == '(' || c8 == ')' || c8 == '<' || c8 == '>') {
                        i2 += 4;
                        i = i20;
                        if (i != -1) {
                            i = i16;
                            i19 = i;
                        } else {
                            i19 = i16;
                        }
                        c7 = c8;
                    } else {
                        byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                        if (c8 < bArr2.length && bArr2[c8] == 4) {
                        }
                        i = i20;
                        if (i != -1) {
                        }
                        c7 = c8;
                    }
                    i16++;
                    i17 = i;
                    i8 = -1;
                } else {
                    i = i20;
                }
            } else if (c8 < 127 || !(c8 == 8232 || c8 == 8233 || c8 < 160)) {
                i = i17;
            } else {
                if (i17 == i8) {
                    i17 = i16;
                }
                i18++;
                i2 += 4;
                i19 = i16;
                i = i17;
                c7 = c8;
            }
            i16++;
            i17 = i;
            i8 = -1;
        }
        int i21 = i17;
        if (i18 > 0) {
            int i22 = i2 + i18;
            if (i22 > this.buf.length) {
                expandCapacity(i22);
            }
            this.count = i22;
            if (i18 == 1) {
                if (c7 == 8232) {
                    int i23 = i19 + 1;
                    char[] cArr15 = this.buf;
                    System.arraycopy(cArr15, i23, cArr15, i19 + 6, (i7 - i19) - 1);
                    char[] cArr16 = this.buf;
                    cArr16[i19] = '\\';
                    cArr16[i23] = 'u';
                    int i24 = i23 + 1;
                    cArr16[i24] = '2';
                    int i25 = i24 + 1;
                    cArr16[i25] = '0';
                    int i26 = i25 + 1;
                    cArr16[i26] = '2';
                    cArr16[i26 + 1] = '8';
                } else if (c7 == 8233) {
                    int i27 = i19 + 1;
                    char[] cArr17 = this.buf;
                    System.arraycopy(cArr17, i27, cArr17, i19 + 6, (i7 - i19) - 1);
                    char[] cArr18 = this.buf;
                    cArr18[i19] = '\\';
                    cArr18[i27] = 'u';
                    int i28 = i27 + 1;
                    cArr18[i28] = '2';
                    int i29 = i28 + 1;
                    cArr18[i29] = '0';
                    int i30 = i29 + 1;
                    cArr18[i30] = '2';
                    cArr18[i30 + 1] = '9';
                } else if (c7 != '(' && c7 != ')' && c7 != '<' && c7 != '>') {
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if (c7 < bArr3.length && bArr3[c7] == 4) {
                        int i31 = i19 + 1;
                        char[] cArr19 = this.buf;
                        System.arraycopy(cArr19, i31, cArr19, i19 + 6, (i7 - i19) - 1);
                        char[] cArr20 = this.buf;
                        cArr20[i19] = '\\';
                        int i32 = i31 + 1;
                        cArr20[i31] = 'u';
                        int i33 = i32 + 1;
                        char[] cArr21 = IOUtils.DIGITS;
                        cArr20[i32] = cArr21[(c7 >>> '\f') & 15];
                        int i34 = i33 + 1;
                        cArr20[i33] = cArr21[(c7 >>> '\b') & 15];
                        cArr20[i34] = cArr21[(c7 >>> 4) & 15];
                        cArr20[i34 + 1] = cArr21[c7 & 15];
                    } else {
                        int i35 = i19 + 1;
                        char[] cArr22 = this.buf;
                        System.arraycopy(cArr22, i35, cArr22, i19 + 2, (i7 - i19) - 1);
                        char[] cArr23 = this.buf;
                        cArr23[i19] = '\\';
                        cArr23[i35] = IOUtils.replaceChars[c7];
                    }
                } else {
                    int i36 = i19 + 1;
                    char[] cArr24 = this.buf;
                    System.arraycopy(cArr24, i36, cArr24, i19 + 6, (i7 - i19) - 1);
                    char[] cArr25 = this.buf;
                    cArr25[i19] = '\\';
                    cArr25[i36] = 'u';
                    int i37 = i36 + 1;
                    char[] cArr26 = IOUtils.DIGITS;
                    cArr25[i37] = cArr26[(c7 >>> '\f') & 15];
                    int i38 = i37 + 1;
                    cArr25[i38] = cArr26[(c7 >>> '\b') & 15];
                    int i39 = i38 + 1;
                    cArr25[i39] = cArr26[(c7 >>> 4) & 15];
                    cArr25[i39 + 1] = cArr26[c7 & 15];
                }
            } else if (i18 > 1) {
                for (int i40 = i21 - i6; i40 < cArr.length; i40++) {
                    char c9 = cArr[i40];
                    if (this.browserSecure) {
                        if (c9 != '(' && c9 != ')') {
                            if (c9 == '<' || c9 == '>') {
                            }
                        }
                        char[] cArr27 = this.buf;
                        int i41 = i21 + 1;
                        cArr27[i21] = '\\';
                        int i42 = i41 + 1;
                        cArr27[i41] = 'u';
                        int i43 = i42 + 1;
                        char[] cArr28 = IOUtils.DIGITS;
                        cArr27[i42] = cArr28[(c9 >>> '\f') & 15];
                        int i44 = i43 + 1;
                        cArr27[i43] = cArr28[(c9 >>> '\b') & 15];
                        int i45 = i44 + 1;
                        cArr27[i44] = cArr28[(c9 >>> 4) & 15];
                        i21 = i45 + 1;
                        cArr27[i45] = cArr28[c9 & 15];
                    }
                    byte[] bArr4 = IOUtils.specicalFlags_doubleQuotes;
                    if ((c9 < bArr4.length && bArr4[c9] != 0) || (c9 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        char[] cArr29 = this.buf;
                        int i46 = i21 + 1;
                        cArr29[i21] = '\\';
                        if (bArr4[c9] == 4) {
                            int i47 = i46 + 1;
                            cArr29[i46] = 'u';
                            int i48 = i47 + 1;
                            char[] cArr30 = IOUtils.DIGITS;
                            cArr29[i47] = cArr30[(c9 >>> '\f') & 15];
                            int i49 = i48 + 1;
                            cArr29[i48] = cArr30[(c9 >>> '\b') & 15];
                            int i50 = i49 + 1;
                            cArr29[i49] = cArr30[(c9 >>> 4) & 15];
                            i21 = i50 + 1;
                            cArr29[i50] = cArr30[c9 & 15];
                        } else {
                            i21 = i46 + 1;
                            cArr29[i46] = IOUtils.replaceChars[c9];
                        }
                    } else if (c9 != 8232 && c9 != 8233) {
                        this.buf[i21] = c9;
                        i21++;
                    } else {
                        char[] cArr31 = this.buf;
                        int i51 = i21 + 1;
                        cArr31[i21] = '\\';
                        int i52 = i51 + 1;
                        cArr31[i51] = 'u';
                        int i53 = i52 + 1;
                        char[] cArr32 = IOUtils.DIGITS;
                        cArr31[i52] = cArr32[(c9 >>> '\f') & 15];
                        int i54 = i53 + 1;
                        cArr31[i53] = cArr32[(c9 >>> '\b') & 15];
                        int i55 = i54 + 1;
                        cArr31[i54] = cArr32[(c9 >>> 4) & 15];
                        i21 = i55 + 1;
                        cArr31[i55] = cArr32[c9 & 15];
                    }
                }
            }
        }
        if (c2 != 0) {
            char[] cArr33 = this.buf;
            int i56 = this.count;
            cArr33[i56 - 2] = '\"';
            cArr33[i56 - 1] = c2;
            return;
        }
        this.buf[this.count - 1] = '\"';
    }
}
