package freemarker.template;

import defpackage.e5;
import defpackage.nl2;
import defpackage.ou3;
import defpackage.rg4;
import java.io.Serializable;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DefaultArrayAdapter extends m implements ou3, e5, rg4, Serializable {

    private static class BooleanArrayAdapter extends DefaultArrayAdapter {
        private final boolean[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                boolean[] zArr = this.array;
                if (i < zArr.length) {
                    return wrap(Boolean.valueOf(zArr[i]));
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private BooleanArrayAdapter(boolean[] zArr, h hVar) {
            super(hVar);
            this.array = zArr;
        }
    }

    private static class ByteArrayAdapter extends DefaultArrayAdapter {
        private final byte[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                byte[] bArr = this.array;
                if (i < bArr.length) {
                    return wrap(Byte.valueOf(bArr[i]));
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private ByteArrayAdapter(byte[] bArr, h hVar) {
            super(hVar);
            this.array = bArr;
        }
    }

    private static class CharArrayAdapter extends DefaultArrayAdapter {
        private final char[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                char[] cArr = this.array;
                if (i < cArr.length) {
                    return wrap(Character.valueOf(cArr[i]));
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private CharArrayAdapter(char[] cArr, h hVar) {
            super(hVar);
            this.array = cArr;
        }
    }

    private static class DoubleArrayAdapter extends DefaultArrayAdapter {
        private final double[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                double[] dArr = this.array;
                if (i < dArr.length) {
                    return wrap(Double.valueOf(dArr[i]));
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private DoubleArrayAdapter(double[] dArr, h hVar) {
            super(hVar);
            this.array = dArr;
        }
    }

    private static class FloatArrayAdapter extends DefaultArrayAdapter {
        private final float[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                float[] fArr = this.array;
                if (i < fArr.length) {
                    return wrap(Float.valueOf(fArr[i]));
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private FloatArrayAdapter(float[] fArr, h hVar) {
            super(hVar);
            this.array = fArr;
        }
    }

    private static class GenericPrimitiveArrayAdapter extends DefaultArrayAdapter {
        private final Object array;
        private final int length;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i < 0 || i >= this.length) {
                return null;
            }
            return wrap(Array.get(this.array, i));
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.length;
        }

        private GenericPrimitiveArrayAdapter(Object obj, h hVar) {
            super(hVar);
            this.array = obj;
            this.length = Array.getLength(obj);
        }
    }

    private static class IntArrayAdapter extends DefaultArrayAdapter {
        private final int[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                int[] iArr = this.array;
                if (i < iArr.length) {
                    return wrap(Integer.valueOf(iArr[i]));
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private IntArrayAdapter(int[] iArr, h hVar) {
            super(hVar);
            this.array = iArr;
        }
    }

    private static class LongArrayAdapter extends DefaultArrayAdapter {
        private final long[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                long[] jArr = this.array;
                if (i < jArr.length) {
                    return wrap(Long.valueOf(jArr[i]));
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private LongArrayAdapter(long[] jArr, h hVar) {
            super(hVar);
            this.array = jArr;
        }
    }

    private static class ObjectArrayAdapter extends DefaultArrayAdapter {
        private final Object[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                Object[] objArr = this.array;
                if (i < objArr.length) {
                    return wrap(objArr[i]);
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private ObjectArrayAdapter(Object[] objArr, h hVar) {
            super(hVar);
            this.array = objArr;
        }
    }

    private static class ShortArrayAdapter extends DefaultArrayAdapter {
        private final short[] array;

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            if (i >= 0) {
                short[] sArr = this.array;
                if (i < sArr.length) {
                    return wrap(Short.valueOf(sArr[i]));
                }
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.rg4
        public Object getWrappedObject() {
            return this.array;
        }

        @Override // freemarker.template.DefaultArrayAdapter, defpackage.ou3
        public int size() throws TemplateModelException {
            return this.array.length;
        }

        private ShortArrayAdapter(short[] sArr, h hVar) {
            super(hVar);
            this.array = sArr;
        }
    }

    public static DefaultArrayAdapter adapt(Object obj, nl2 nl2Var) {
        Class<?> componentType = obj.getClass().getComponentType();
        if (componentType == null) {
            throw new IllegalArgumentException("Not an array");
        }
        return componentType.isPrimitive() ? componentType == Integer.TYPE ? new IntArrayAdapter((int[]) obj, nl2Var) : componentType == Double.TYPE ? new DoubleArrayAdapter((double[]) obj, nl2Var) : componentType == Long.TYPE ? new LongArrayAdapter((long[]) obj, nl2Var) : componentType == Boolean.TYPE ? new BooleanArrayAdapter((boolean[]) obj, nl2Var) : componentType == Float.TYPE ? new FloatArrayAdapter((float[]) obj, nl2Var) : componentType == Character.TYPE ? new CharArrayAdapter((char[]) obj, nl2Var) : componentType == Short.TYPE ? new ShortArrayAdapter((short[]) obj, nl2Var) : componentType == Byte.TYPE ? new ByteArrayAdapter((byte[]) obj, nl2Var) : new GenericPrimitiveArrayAdapter(obj, nl2Var) : new ObjectArrayAdapter((Object[]) obj, nl2Var);
    }

    @Override // defpackage.ou3
    public abstract /* synthetic */ l get(int i) throws TemplateModelException;

    @Override // defpackage.e5
    public final Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }

    @Override // defpackage.rg4
    public abstract /* synthetic */ Object getWrappedObject();

    @Override // defpackage.ou3
    public abstract /* synthetic */ int size() throws TemplateModelException;

    private DefaultArrayAdapter(h hVar) {
        super(hVar);
    }
}
