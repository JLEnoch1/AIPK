package com.sun.jna.win32;

import com.sun.jna.DefaultTypeMapper;
import com.sun.jna.FromNativeContext;
import com.sun.jna.StringArray;
import com.sun.jna.ToNativeContext;
import com.sun.jna.TypeConverter;
import com.sun.jna.TypeMapper;
import com.sun.jna.WString;

/* JADX INFO: loaded from: classes5.dex */
public class b extends DefaultTypeMapper {
    public static final TypeMapper ASCII;
    public static final TypeMapper DEFAULT;
    public static final TypeMapper UNICODE;

    class a implements TypeConverter {
        a() {
        }

        @Override // com.sun.jna.FromNativeConverter
        public Object fromNative(Object obj, FromNativeContext fromNativeContext) {
            if (obj == null) {
                return null;
            }
            return obj.toString();
        }

        @Override // com.sun.jna.FromNativeConverter, com.sun.jna.ToNativeConverter
        public Class<?> nativeType() {
            return WString.class;
        }

        @Override // com.sun.jna.ToNativeConverter
        public Object toNative(Object obj, ToNativeContext toNativeContext) {
            if (obj == null) {
                return null;
            }
            return obj instanceof String[] ? new StringArray((String[]) obj, true) : new WString(obj.toString());
        }
    }

    /* JADX INFO: renamed from: com.sun.jna.win32.b$b, reason: collision with other inner class name */
    class C0636b implements TypeConverter {
        C0636b() {
        }

        @Override // com.sun.jna.FromNativeConverter
        public Object fromNative(Object obj, FromNativeContext fromNativeContext) {
            return ((Integer) obj).intValue() != 0 ? Boolean.TRUE : Boolean.FALSE;
        }

        @Override // com.sun.jna.FromNativeConverter, com.sun.jna.ToNativeConverter
        public Class<?> nativeType() {
            return Integer.class;
        }

        @Override // com.sun.jna.ToNativeConverter
        public Object toNative(Object obj, ToNativeContext toNativeContext) {
            return Integer.valueOf(Boolean.TRUE.equals(obj) ? 1 : 0);
        }
    }

    static {
        b bVar = new b(true);
        UNICODE = bVar;
        b bVar2 = new b(false);
        ASCII = bVar2;
        if (Boolean.getBoolean("w32.ascii")) {
            bVar = bVar2;
        }
        DEFAULT = bVar;
    }

    protected b(boolean z) {
        if (z) {
            a aVar = new a();
            addTypeConverter(String.class, aVar);
            addToNativeConverter(String[].class, aVar);
        }
        addTypeConverter(Boolean.class, new C0636b());
    }
}
