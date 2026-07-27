package xyz.adscope.amps.tool;

import java.lang.reflect.Constructor;
import xyz.adscope.amps.base.AMPSBaseAdapter;
import xyz.adscope.amps.init.inter.AMPSChannelInitMediation;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSAdapterFactory {
    protected static AMPSAdapterFactory instance = new AMPSAdapterFactory();

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static AMPSBaseAdapter createAdapterClass(String str) {
        if (str != null) {
            try {
                return instance.internalCreateClass(Class.forName(str).asSubclass(AMPSBaseAdapter.class));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static AMPSChannelInitMediation createAdapterInit(String str) {
        if (str != null) {
            try {
                return instance.internalCreateInit(Class.forName(str).asSubclass(AMPSChannelInitMediation.class));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    protected AMPSBaseAdapter internalCreateClass(Class<? extends AMPSBaseAdapter> cls) throws Exception {
        if (cls == null) {
            return null;
        }
        try {
            Constructor<? extends AMPSBaseAdapter> declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    protected AMPSChannelInitMediation internalCreateInit(Class<? extends AMPSChannelInitMediation> cls) throws Exception {
        if (cls == null) {
            return null;
        }
        try {
            return (AMPSChannelInitMediation) cls.getMethod("getInstance", new Class[0]).invoke(new Class[0], new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
