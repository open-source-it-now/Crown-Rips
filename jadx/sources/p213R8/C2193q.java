package p213R8;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8013I;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import p141L8.AbstractC1432x0;
import p141L8.C1430w0;
import p189P8.C1925a;
import p189P8.C1926b;
import p189P8.C1927c;
import p336b9.EnumC4012D;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4019g;
import p449k9.C7919c;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2193q extends AbstractC2197u implements InterfaceC2186j, InterfaceC2169A, InterfaceC4019g {

    /* JADX INFO: renamed from: a */
    private final Class f7384a;

    /* JADX INFO: renamed from: R8.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f7385a = new a();

        a() {
            super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return Boolean.valueOf(p10.isSynthetic());
        }
    }

    /* JADX INFO: renamed from: R8.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final b f7386a = new b();

        b() {
            super(1, C2196t.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2196t invoke(Constructor p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return new C2196t(p10);
        }
    }

    /* JADX INFO: renamed from: R8.q$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class c extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final c f7387a = new c();

        c() {
            super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return Boolean.valueOf(p10.isSynthetic());
        }
    }

    /* JADX INFO: renamed from: R8.q$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class d extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final d f7388a = new d();

        d() {
            super(1, C2199w.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2199w invoke(Field p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return new C2199w(p10);
        }
    }

    /* JADX INFO: renamed from: R8.q$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class e extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final e f7389a = new e();

        e() {
            super(1, C2202z.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2202z invoke(Method p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return new C2202z(p10);
        }
    }

    public C2193q(Class klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f7384a = klass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final boolean m8298Q(Class cls) {
        String simpleName = cls.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final C7922f m8299R(Class cls) {
        String simpleName = cls.getSimpleName();
        if (!C7922f.m34181j(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return C7922f.m34180f(simpleName);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final boolean m8300S(C2193q c2193q, Method method) {
        if (method.isSynthetic()) {
            return false;
        }
        if (!c2193q.mo8305B()) {
            return true;
        }
        Intrinsics.m34619d(method);
        return !c2193q.m8304c0(method);
    }

    /* JADX INFO: renamed from: c0 */
    private final boolean m8304c0(Method method) {
        String name = method.getName();
        if (Intrinsics.m34617b(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            return parameterTypes.length == 0;
        }
        if (Intrinsics.m34617b(name, "valueOf")) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: B */
    public boolean mo8305B() {
        return this.f7384a.isEnum();
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: E */
    public boolean mo8307E() throws IllegalAccessException, InvocationTargetException {
        Boolean boolM8263f = C2178b.f7356a.m8263f(this.f7384a);
        if (boolM8263f != null) {
            return boolM8263f.booleanValue();
        }
        return false;
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: H */
    public boolean mo8308H() {
        return this.f7384a.isInterface();
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: I */
    public EnumC4012D mo8309I() {
        return null;
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: N */
    public Sequence mo8312N() throws IllegalAccessException, InvocationTargetException {
        Class[] clsArrM8260c = C2178b.f7356a.m8260c(this.f7384a);
        if (clsArrM8260c != null) {
            ArrayList arrayList = new ArrayList(clsArrM8260c.length);
            for (Class cls : clsArrM8260c) {
                arrayList.add(new C2195s(cls));
            }
            Sequence sequenceX = CollectionsKt.m34269X(arrayList);
            if (sequenceX != null) {
                return sequenceX;
            }
        }
        return AbstractC8092j.m34776i();
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public List mo8320f() {
        Constructor<?>[] declaredConstructors = this.f7384a.getDeclaredConstructors();
        Intrinsics.checkNotNullExpressionValue(declaredConstructors, "getDeclaredConstructors(...)");
        return AbstractC8092j.m34803Q(AbstractC8092j.m34795I(AbstractC8092j.m34810y(AbstractC7967j.m34512z(declaredConstructors), a.f7385a), b.f7386a));
    }

    @Override // p213R8.InterfaceC2186j
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Class mo8245x() {
        return this.f7384a;
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public List mo8306D() {
        Field[] declaredFields = this.f7384a.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        return AbstractC8092j.m34803Q(AbstractC8092j.m34795I(AbstractC8092j.m34810y(AbstractC7967j.m34512z(declaredFields), c.f7387a), d.f7388a));
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public List mo8310K() {
        Class<?>[] declaredClasses = this.f7384a.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        return AbstractC8092j.m34803Q(AbstractC8092j.m34796J(AbstractC8092j.m34810y(AbstractC7967j.m34512z(declaredClasses), C2190n.f7381a), C2191o.f7382a));
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public List mo8311M() {
        Method[] declaredMethods = this.f7384a.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        return AbstractC8092j.m34803Q(AbstractC8092j.m34795I(AbstractC8092j.m34809x(AbstractC7967j.m34512z(declaredMethods), new C2192p(this)), e.f7389a));
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public C2193q mo8322l() {
        Class<?> declaringClass = this.f7384a.getDeclaringClass();
        if (declaringClass != null) {
            return new C2193q(declaringClass);
        }
        return null;
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC4013a mo8235c(C7919c c7919c) {
        return mo8235c(c7919c);
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: d */
    public C7919c mo8319d() {
        return AbstractC2182f.m8276e(this.f7384a).m34135a();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2193q) && Intrinsics.m34617b(this.f7384a, ((C2193q) obj).f7384a);
    }

    @Override // p336b9.InterfaceC4016d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p213R8.InterfaceC2169A
    public int getModifiers() {
        return this.f7384a.getModifiers();
    }

    @Override // p336b9.InterfaceC4032t
    public C7922f getName() {
        if (!this.f7384a.isAnonymousClass()) {
            C7922f c7922fM34180f = C7922f.m34180f(this.f7384a.getSimpleName());
            Intrinsics.m34619d(c7922fM34180f);
            return c7922fM34180f;
        }
        String name = this.f7384a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C7922f c7922fM34180f2 = C7922f.m34180f(StringsKt.m34875V0(name, ".", null, 2, null));
        Intrinsics.m34619d(c7922fM34180f2);
        return c7922fM34180f2;
    }

    @Override // p336b9.InterfaceC4038z
    public List getTypeParameters() {
        TypeVariable[] typeParameters = this.f7384a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new C2174F(typeVariable));
        }
        return arrayList;
    }

    @Override // p336b9.InterfaceC4031s
    public AbstractC1432x0 getVisibility() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return C1430w0.h.f4647c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return C1430w0.e.f4644c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? C1927c.f6882c : C1926b.f6881c;
        }
        return C1925a.f6880c;
    }

    public int hashCode() {
        return this.f7384a.hashCode();
    }

    @Override // p336b9.InterfaceC4031s
    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // p336b9.InterfaceC4031s
    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // p336b9.InterfaceC4031s
    /* JADX INFO: renamed from: k */
    public boolean mo8321k() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: m */
    public Collection mo8323m() {
        Object[] objArrM8261d = C2178b.f7356a.m8261d(this.f7384a);
        if (objArrM8261d == null) {
            objArrM8261d = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrM8261d.length);
        for (Object obj : objArrM8261d) {
            arrayList.add(new C2172D(obj));
        }
        return arrayList;
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return false;
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: p */
    public Collection mo8324p() {
        if (Intrinsics.m34617b(this.f7384a, Object.class)) {
            return CollectionsKt.m34527m();
        }
        C8013I c8013i = new C8013I(2);
        Type genericSuperclass = this.f7384a.getGenericSuperclass();
        c8013i.m34612a(genericSuperclass != null ? genericSuperclass : Object.class);
        c8013i.m34613b(this.f7384a.getGenericInterfaces());
        List listP = CollectionsKt.m34530p(c8013i.m34615d(new Type[c8013i.m34614c()]));
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listP, 10));
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            arrayList.add(new C2195s((Type) it.next()));
        }
        return arrayList;
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: s */
    public boolean mo8325s() {
        return this.f7384a.isAnnotation();
    }

    public String toString() {
        return C2193q.class.getName() + ": " + this.f7384a;
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: u */
    public boolean mo8326u() throws IllegalAccessException, InvocationTargetException {
        Boolean boolM8262e = C2178b.f7356a.m8262e(this.f7384a);
        if (boolM8262e != null) {
            return boolM8262e.booleanValue();
        }
        return false;
    }

    @Override // p336b9.InterfaceC4019g
    /* JADX INFO: renamed from: v */
    public boolean mo8327v() {
        return false;
    }

    @Override // p213R8.InterfaceC2186j, p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public C2183g mo8235c(C7919c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        AnnotatedElement annotatedElementMo8245x = mo8245x();
        if (annotatedElementMo8245x == null || (declaredAnnotations = annotatedElementMo8245x.getDeclaredAnnotations()) == null) {
            return null;
        }
        return AbstractC2187k.m8293a(declaredAnnotations, fqName);
    }

    @Override // p213R8.InterfaceC2186j, p336b9.InterfaceC4016d
    public List getAnnotations() {
        Annotation[] declaredAnnotations;
        List listM8294b;
        AnnotatedElement annotatedElementMo8245x = mo8245x();
        return (annotatedElementMo8245x == null || (declaredAnnotations = annotatedElementMo8245x.getDeclaredAnnotations()) == null || (listM8294b = AbstractC2187k.m8294b(declaredAnnotations)) == null) ? CollectionsKt.m34527m() : listM8294b;
    }
}
