package p201Q8;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.Intrinsics;
import p105I8.C0995o;
import p105I8.EnumC0992l;
import p129K8.C1249c;
import p213R8.AbstractC2182f;
import p359d9.InterfaceC6080x;
import p449k9.C7918b;
import p449k9.C7922f;
import p449k9.C7924h;
import p525q9.C8813f;
import p561t9.EnumC9062e;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: Q8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2082c {

    /* JADX INFO: renamed from: a */
    public static final C2082c f7211a = new C2082c();

    private C2082c() {
    }

    /* JADX INFO: renamed from: a */
    private final C8813f m8066a(Class cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
            Intrinsics.checkNotNullExpressionValue(cls, "getComponentType(...)");
        }
        if (cls.isPrimitive()) {
            if (Intrinsics.m34617b(cls, Void.TYPE)) {
                return new C8813f(C7918b.f30495d.m34146c(C0995o.a.f3196f.m34169m()), i10);
            }
            EnumC0992l enumC0992lM38827f = EnumC9062e.m38824c(cls.getName()).m38827f();
            Intrinsics.checkNotNullExpressionValue(enumC0992lM38827f, "getPrimitiveType(...)");
            return i10 > 0 ? new C8813f(C7918b.f30495d.m34146c(enumC0992lM38827f.m3807e()), i10 - 1) : new C8813f(C7918b.f30495d.m34146c(enumC0992lM38827f.m3809h()), i10);
        }
        C7918b c7918bM8276e = AbstractC2182f.m8276e(cls);
        C7918b c7918bM4688m = C1249c.f4098a.m4688m(c7918bM8276e.m34135a());
        if (c7918bM4688m != null) {
            c7918bM8276e = c7918bM4688m;
        }
        return new C8813f(c7918bM8276e, i10);
    }

    /* JADX INFO: renamed from: c */
    private final void m8067c(Class cls, InterfaceC6080x.d dVar) throws InvocationTargetException {
        Iterator itM34660a = AbstractC8021c.m34660a(cls.getDeclaredConstructors());
        while (itM34660a.hasNext()) {
            Constructor constructor = (Constructor) itM34660a.next();
            C7922f c7922f = C7924h.f30525j;
            C2092m c2092m = C2092m.f7225a;
            Intrinsics.m34619d(constructor);
            InterfaceC6080x.e eVarMo25678b = dVar.mo25678b(c7922f, c2092m.m8102a(constructor));
            if (eVarMo25678b != null) {
                Iterator itM34660a2 = AbstractC8021c.m34660a(constructor.getDeclaredAnnotations());
                while (itM34660a2.hasNext()) {
                    Annotation annotation = (Annotation) itM34660a2.next();
                    Intrinsics.m34619d(annotation);
                    m8070f(eVarMo25678b, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                Intrinsics.m34619d(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length2 = parameterAnnotations.length;
                    for (int i10 = 0; i10 < length2; i10++) {
                        Iterator itM34660a3 = AbstractC8021c.m34660a(parameterAnnotations[i10]);
                        while (itM34660a3.hasNext()) {
                            Annotation annotation2 = (Annotation) itM34660a3.next();
                            Class clsM39842b = AbstractC9303a.m39842b(AbstractC9303a.m39841a(annotation2));
                            C7918b c7918bM8276e = AbstractC2182f.m8276e(clsM39842b);
                            Intrinsics.m34619d(annotation2);
                            InterfaceC6080x.a aVarMo25679c = eVarMo25678b.mo25679c(i10 + length, c7918bM8276e, new C2081b(annotation2));
                            if (aVarMo25679c != null) {
                                f7211a.m8072h(aVarMo25679c, annotation2, clsM39842b);
                            }
                        }
                    }
                }
                eVarMo25678b.mo3396a();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m8068d(Class cls, InterfaceC6080x.d dVar) throws InvocationTargetException {
        Iterator itM34660a = AbstractC8021c.m34660a(cls.getDeclaredFields());
        while (itM34660a.hasNext()) {
            Field field = (Field) itM34660a.next();
            C7922f c7922fM34180f = C7922f.m34180f(field.getName());
            Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
            C2092m c2092m = C2092m.f7225a;
            Intrinsics.m34619d(field);
            InterfaceC6080x.c cVarMo25677a = dVar.mo25677a(c7922fM34180f, c2092m.m8103b(field), null);
            if (cVarMo25677a != null) {
                Iterator itM34660a2 = AbstractC8021c.m34660a(field.getDeclaredAnnotations());
                while (itM34660a2.hasNext()) {
                    Annotation annotation = (Annotation) itM34660a2.next();
                    Intrinsics.m34619d(annotation);
                    m8070f(cVarMo25677a, annotation);
                }
                cVarMo25677a.mo3396a();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m8069e(Class cls, InterfaceC6080x.d dVar) throws InvocationTargetException {
        Iterator itM34660a = AbstractC8021c.m34660a(cls.getDeclaredMethods());
        while (itM34660a.hasNext()) {
            Method method = (Method) itM34660a.next();
            C7922f c7922fM34180f = C7922f.m34180f(method.getName());
            Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
            C2092m c2092m = C2092m.f7225a;
            Intrinsics.m34619d(method);
            InterfaceC6080x.e eVarMo25678b = dVar.mo25678b(c7922fM34180f, c2092m.m8104c(method));
            if (eVarMo25678b != null) {
                Iterator itM34660a2 = AbstractC8021c.m34660a(method.getDeclaredAnnotations());
                while (itM34660a2.hasNext()) {
                    Annotation annotation = (Annotation) itM34660a2.next();
                    Intrinsics.m34619d(annotation);
                    m8070f(eVarMo25678b, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    Iterator itM34660a3 = AbstractC8021c.m34660a(annotationArr[i10]);
                    while (itM34660a3.hasNext()) {
                        Annotation annotation2 = (Annotation) itM34660a3.next();
                        Class clsM39842b = AbstractC9303a.m39842b(AbstractC9303a.m39841a(annotation2));
                        C7918b c7918bM8276e = AbstractC2182f.m8276e(clsM39842b);
                        Intrinsics.m34619d(annotation2);
                        InterfaceC6080x.a aVarMo25679c = eVarMo25678b.mo25679c(i10, c7918bM8276e, new C2081b(annotation2));
                        if (aVarMo25679c != null) {
                            f7211a.m8072h(aVarMo25679c, annotation2, clsM39842b);
                        }
                    }
                }
                eVarMo25678b.mo3396a();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m8070f(InterfaceC6080x.c cVar, Annotation annotation) throws InvocationTargetException {
        Class clsM39842b = AbstractC9303a.m39842b(AbstractC9303a.m39841a(annotation));
        InterfaceC6080x.a aVarMo3397b = cVar.mo3397b(AbstractC2182f.m8276e(clsM39842b), new C2081b(annotation));
        if (aVarMo3397b != null) {
            f7211a.m8072h(aVarMo3397b, annotation, clsM39842b);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m8071g(InterfaceC6080x.a aVar, C7922f c7922f, Object obj) throws InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (Intrinsics.m34617b(enclosingClass, Class.class)) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            aVar.mo25723f(c7922f, m8066a((Class) obj));
            return;
        }
        if (AbstractC2088i.f7218a.contains(enclosingClass)) {
            aVar.mo25721d(c7922f, obj);
            return;
        }
        if (AbstractC2182f.m8283l(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            Intrinsics.m34619d(enclosingClass);
            C7918b c7918bM8276e = AbstractC2182f.m8276e(enclosingClass);
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            C7922f c7922fM34180f = C7922f.m34180f(((Enum) obj).name());
            Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
            aVar.mo25719b(c7922f, c7918bM8276e, c7922fM34180f);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
            Class cls = (Class) AbstractC7967j.m34504t0(interfaces);
            Intrinsics.m34619d(cls);
            InterfaceC6080x.a aVarMo25720c = aVar.mo25720c(c7922f, AbstractC2182f.m8276e(cls));
            if (aVarMo25720c == null) {
                return;
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Annotation");
            m8072h(aVarMo25720c, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        InterfaceC6080x.b bVarMo25722e = aVar.mo25722e(c7922f);
        if (bVarMo25722e == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i10 = 0;
        if (componentType.isEnum()) {
            Intrinsics.m34619d(componentType);
            C7918b c7918bM8276e2 = AbstractC2182f.m8276e(componentType);
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i10 < length) {
                Object obj2 = objArr[i10];
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                C7922f c7922fM34180f2 = C7922f.m34180f(((Enum) obj2).name());
                Intrinsics.checkNotNullExpressionValue(c7922fM34180f2, "identifier(...)");
                bVarMo25722e.mo25732e(c7918bM8276e2, c7922fM34180f2);
                i10++;
            }
        } else if (Intrinsics.m34617b(componentType, Class.class)) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i10 < length2) {
                Object obj3 = objArr2[i10];
                Intrinsics.m34620e(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                bVarMo25722e.mo25729b(m8066a((Class) obj3));
                i10++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i10 < length3) {
                Object obj4 = objArr3[i10];
                Intrinsics.m34619d(componentType);
                InterfaceC6080x.a aVarMo25731d = bVarMo25722e.mo25731d(AbstractC2182f.m8276e(componentType));
                if (aVarMo25731d != null) {
                    Intrinsics.m34620e(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    m8072h(aVarMo25731d, (Annotation) obj4, componentType);
                }
                i10++;
            }
        } else {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i10 < length4) {
                bVarMo25722e.mo25730c(objArr4[i10]);
                i10++;
            }
        }
        bVarMo25722e.mo25728a();
    }

    /* JADX INFO: renamed from: h */
    private final void m8072h(InterfaceC6080x.a aVar, Annotation annotation, Class cls) throws InvocationTargetException {
        Iterator itM34660a = AbstractC8021c.m34660a(cls.getDeclaredMethods());
        while (itM34660a.hasNext()) {
            Method method = (Method) itM34660a.next();
            try {
                Object objInvoke = method.invoke(annotation, null);
                Intrinsics.m34619d(objInvoke);
                C7922f c7922fM34180f = C7922f.m34180f(method.getName());
                Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
                m8071g(aVar, c7922fM34180f, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.mo25726a();
    }

    /* JADX INFO: renamed from: b */
    public final void m8073b(Class klass, InterfaceC6080x.c visitor) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Iterator itM34660a = AbstractC8021c.m34660a(klass.getDeclaredAnnotations());
        while (itM34660a.hasNext()) {
            Annotation annotation = (Annotation) itM34660a.next();
            Intrinsics.m34619d(annotation);
            m8070f(visitor, annotation);
        }
        visitor.mo3396a();
    }

    /* JADX INFO: renamed from: i */
    public final void m8074i(Class klass, InterfaceC6080x.d memberVisitor) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(memberVisitor, "memberVisitor");
        m8069e(klass, memberVisitor);
        m8067c(klass, memberVisitor);
        m8068d(klass, memberVisitor);
    }
}
