package p213R8;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1432x0;
import p141L8.C1430w0;
import p189P8.C1925a;
import p189P8.C1926b;
import p189P8.C1927c;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4029q;
import p449k9.C7919c;
import p449k9.C7922f;
import p449k9.C7924h;

/* JADX INFO: renamed from: R8.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2201y extends AbstractC2197u implements InterfaceC2186j, InterfaceC2169A, InterfaceC4029q {
    @Override // p336b9.InterfaceC4029q
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public C2193q mo8347P() {
        Class<?> declaringClass = mo8241R().getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
        return new C2193q(declaringClass);
    }

    /* JADX INFO: renamed from: R */
    public abstract Member mo8241R();

    /* JADX INFO: renamed from: S */
    protected final List m8349S(Type[] parameterTypes, Annotation[][] parameterAnnotations, boolean z10) throws IllegalAccessException, InvocationTargetException {
        String str;
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(parameterAnnotations, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(parameterTypes.length);
        List listM8269b = C2179c.f7362a.m8269b(mo8241R());
        int size = listM8269b != null ? listM8269b.size() - parameterTypes.length : 0;
        int length = parameterTypes.length;
        int i10 = 0;
        while (i10 < length) {
            AbstractC2173E abstractC2173EM8243a = AbstractC2173E.f7343a.m8243a(parameterTypes[i10]);
            if (listM8269b != null) {
                str = (String) CollectionsKt.m34290l0(listM8269b, i10 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + abstractC2173EM8243a + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new C2175G(abstractC2173EM8243a, parameterAnnotations[i10], str, z10 && i10 == AbstractC7967j.m34454L(parameterTypes)));
            i10++;
        }
        return arrayList;
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC4013a mo8235c(C7919c c7919c) {
        return mo8235c(c7919c);
    }

    public boolean equals(Object obj) {
        return (obj instanceof AbstractC2201y) && Intrinsics.m34617b(mo8241R(), ((AbstractC2201y) obj).mo8241R());
    }

    @Override // p336b9.InterfaceC4016d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p213R8.InterfaceC2169A
    public int getModifiers() {
        return mo8241R().getModifiers();
    }

    @Override // p336b9.InterfaceC4032t
    public C7922f getName() {
        C7922f c7922fM34180f;
        String name = mo8241R().getName();
        return (name == null || (c7922fM34180f = C7922f.m34180f(name)) == null) ? C7924h.f30517b : c7922fM34180f;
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
        return mo8241R().hashCode();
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

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return false;
    }

    public String toString() {
        return getClass().getName() + ": " + mo8241R();
    }

    @Override // p213R8.InterfaceC2186j
    /* JADX INFO: renamed from: x */
    public AnnotatedElement mo8245x() {
        Member memberMo8241R = mo8241R();
        Intrinsics.m34620e(memberMo8241R, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberMo8241R;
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
