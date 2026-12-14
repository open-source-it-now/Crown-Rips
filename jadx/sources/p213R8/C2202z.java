package p213R8;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4014b;
import p336b9.InterfaceC4030r;

/* JADX INFO: renamed from: R8.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2202z extends AbstractC2201y implements InterfaceC4030r {

    /* JADX INFO: renamed from: a */
    private final Method f7397a;

    public C2202z(Method member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f7397a = member;
    }

    @Override // p336b9.InterfaceC4030r
    /* JADX INFO: renamed from: L */
    public boolean mo8350L() {
        return mo8354t() != null;
    }

    @Override // p213R8.AbstractC2201y
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Method mo8241R() {
        return this.f7397a;
    }

    @Override // p336b9.InterfaceC4030r
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public AbstractC2173E getReturnType() {
        AbstractC2173E.a aVar = AbstractC2173E.f7343a;
        Type genericReturnType = mo8241R().getGenericReturnType();
        Intrinsics.checkNotNullExpressionValue(genericReturnType, "getGenericReturnType(...)");
        return aVar.m8243a(genericReturnType);
    }

    @Override // p336b9.InterfaceC4038z
    public List getTypeParameters() {
        TypeVariable<Method>[] typeParameters = mo8241R().getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new C2174F(typeVariable));
        }
        return arrayList;
    }

    @Override // p336b9.InterfaceC4030r
    /* JADX INFO: renamed from: h */
    public List mo8353h() {
        Type[] genericParameterTypes = mo8241R().getGenericParameterTypes();
        Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = mo8241R().getParameterAnnotations();
        Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
        return m8349S(genericParameterTypes, parameterAnnotations, mo8241R().isVarArgs());
    }

    @Override // p336b9.InterfaceC4030r
    /* JADX INFO: renamed from: t */
    public InterfaceC4014b mo8354t() {
        Object defaultValue = mo8241R().getDefaultValue();
        if (defaultValue != null) {
            return AbstractC2184h.f7373b.m8291a(defaultValue, null);
        }
        return null;
    }
}
