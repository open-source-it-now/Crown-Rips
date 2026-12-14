package p295Y6;

import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y6.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2991i {

    /* JADX INFO: renamed from: a */
    public static final a f10643a = a.f10644a;

    /* JADX INFO: renamed from: Y6.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f10644a = new a();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final Object m11538e(Method method, Class cls, int i10) {
            return method.invoke(null, cls, Integer.valueOf(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final Object m11539f(Method method, Object obj, Class cls) {
            return method.invoke(obj, cls);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final Object m11540g(Class cls) {
            throw new IllegalArgumentException("Cannot allocate " + cls);
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC2991i m11541d(final Class clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    Object objInvoke = declaredMethod.invoke(null, Object.class);
                    Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                    final int iIntValue = ((Integer) objInvoke).intValue();
                    final Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new InterfaceC2991i() { // from class: Y6.f
                        @Override // p295Y6.InterfaceC2991i
                        /* JADX INFO: renamed from: b */
                        public final Object mo11534b() {
                            return InterfaceC2991i.a.m11538e(declaredMethod2, clazz, iIntValue);
                        }
                    };
                } catch (Throwable unused) {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    final Object obj = declaredField.get(null);
                    final Method method = cls.getMethod("allocateInstance", Class.class);
                    return new InterfaceC2991i() { // from class: Y6.g
                        @Override // p295Y6.InterfaceC2991i
                        /* JADX INFO: renamed from: b */
                        public final Object mo11534b() {
                            return InterfaceC2991i.a.m11539f(method, obj, clazz);
                        }
                    };
                }
            } catch (Throwable unused2) {
                return new InterfaceC2991i() { // from class: Y6.h
                    @Override // p295Y6.InterfaceC2991i
                    /* JADX INFO: renamed from: b */
                    public final Object mo11534b() {
                        return InterfaceC2991i.a.m11540g(clazz);
                    }
                };
            }
        }
    }

    /* JADX INFO: renamed from: b */
    Object mo11534b();
}
