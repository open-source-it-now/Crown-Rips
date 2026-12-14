package p213R8;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4023k;

/* JADX INFO: renamed from: R8.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2196t extends AbstractC2201y implements InterfaceC4023k {

    /* JADX INFO: renamed from: a */
    private final Constructor f7393a;

    public C2196t(Constructor member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f7393a = member;
    }

    @Override // p213R8.AbstractC2201y
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Constructor mo8241R() {
        return this.f7393a;
    }

    @Override // p336b9.InterfaceC4038z
    public List getTypeParameters() {
        TypeVariable[] typeParameters = mo8241R().getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new C2174F(typeVariable));
        }
        return arrayList;
    }

    @Override // p336b9.InterfaceC4023k
    /* JADX INFO: renamed from: h */
    public List mo8340h() {
        Type[] genericParameterTypes = mo8241R().getGenericParameterTypes();
        Intrinsics.m34619d(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return CollectionsKt.m34527m();
        }
        Class declaringClass = mo8241R().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) AbstractC7967j.m34417m(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = mo8241R().getParameterAnnotations();
        if (parameterAnnotations.length < genericParameterTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + mo8241R());
        }
        if (parameterAnnotations.length > genericParameterTypes.length) {
            Intrinsics.m34619d(parameterAnnotations);
            parameterAnnotations = (Annotation[][]) AbstractC7967j.m34417m(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
        }
        Intrinsics.m34619d(genericParameterTypes);
        Intrinsics.m34619d(parameterAnnotations);
        return m8349S(genericParameterTypes, parameterAnnotations, mo8241R().isVarArgs());
    }
}
