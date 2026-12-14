package p213R8;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4018f;

/* JADX INFO: renamed from: R8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2189m extends AbstractC2173E implements InterfaceC4018f {

    /* JADX INFO: renamed from: b */
    private final Type f7377b;

    /* JADX INFO: renamed from: c */
    private final AbstractC2173E f7378c;

    /* JADX INFO: renamed from: d */
    private final Collection f7379d;

    /* JADX INFO: renamed from: e */
    private final boolean f7380e;

    public C2189m(Type reflectType) {
        AbstractC2173E abstractC2173EM8243a;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f7377b = reflectType;
        Type typeMo8239Q = mo8239Q();
        if (!(typeMo8239Q instanceof GenericArrayType)) {
            if (typeMo8239Q instanceof Class) {
                Class cls = (Class) typeMo8239Q;
                if (cls.isArray()) {
                    AbstractC2173E.a aVar = AbstractC2173E.f7343a;
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
                    abstractC2173EM8243a = aVar.m8243a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + mo8239Q().getClass() + "): " + mo8239Q());
        }
        AbstractC2173E.a aVar2 = AbstractC2173E.f7343a;
        Type genericComponentType = ((GenericArrayType) typeMo8239Q).getGenericComponentType();
        Intrinsics.checkNotNullExpressionValue(genericComponentType, "getGenericComponentType(...)");
        abstractC2173EM8243a = aVar2.m8243a(genericComponentType);
        this.f7378c = abstractC2173EM8243a;
        this.f7379d = CollectionsKt.m34527m();
    }

    @Override // p213R8.AbstractC2173E
    /* JADX INFO: renamed from: Q */
    protected Type mo8239Q() {
        return this.f7377b;
    }

    @Override // p336b9.InterfaceC4018f
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public AbstractC2173E mo8297o() {
        return this.f7378c;
    }

    @Override // p336b9.InterfaceC4016d
    public Collection getAnnotations() {
        return this.f7379d;
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return this.f7380e;
    }
}
