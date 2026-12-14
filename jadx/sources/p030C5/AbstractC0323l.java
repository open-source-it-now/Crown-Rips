package p030C5;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: C5.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0323l {

    /* JADX INFO: renamed from: C5.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC0323l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Method f1259a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f1260b;

        a(Method method, Object obj) {
            this.f1259a = method;
            this.f1260b = obj;
        }

        @Override // p030C5.AbstractC0323l
        /* JADX INFO: renamed from: c */
        public Object mo1227c(Class cls) {
            AbstractC0323l.m1225a(cls);
            return this.f1259a.invoke(this.f1260b, cls);
        }
    }

    /* JADX INFO: renamed from: C5.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC0323l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Method f1261a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f1262b;

        b(Method method, int i10) {
            this.f1261a = method;
            this.f1262b = i10;
        }

        @Override // p030C5.AbstractC0323l
        /* JADX INFO: renamed from: c */
        public Object mo1227c(Class cls) {
            AbstractC0323l.m1225a(cls);
            return this.f1261a.invoke(null, cls, Integer.valueOf(this.f1262b));
        }
    }

    /* JADX INFO: renamed from: C5.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AbstractC0323l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Method f1263a;

        c(Method method) {
            this.f1263a = method;
        }

        @Override // p030C5.AbstractC0323l
        /* JADX INFO: renamed from: c */
        public Object mo1227c(Class cls) {
            AbstractC0323l.m1225a(cls);
            return this.f1263a.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: renamed from: C5.l$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends AbstractC0323l {
        d() {
        }

        @Override // p030C5.AbstractC0323l
        /* JADX INFO: renamed from: c */
        public Object mo1227c(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m1225a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC0323l m1226b() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    return new d();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                return new c(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            return new b(declaredMethod3, iIntValue);
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo1227c(Class cls);
}
