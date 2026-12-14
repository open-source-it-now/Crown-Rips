package p213R8;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4011C;

/* JADX INFO: renamed from: R8.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2176H extends AbstractC2173E implements InterfaceC4011C {

    /* JADX INFO: renamed from: b */
    private final WildcardType f7349b;

    /* JADX INFO: renamed from: c */
    private final Collection f7350c;

    /* JADX INFO: renamed from: d */
    private final boolean f7351d;

    public C2176H(WildcardType reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f7349b = reflectType;
        this.f7350c = CollectionsKt.m34527m();
    }

    @Override // p336b9.InterfaceC4011C
    /* JADX INFO: renamed from: J */
    public boolean mo8249J() {
        Type[] upperBounds = mo8239Q().getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        return !Intrinsics.m34617b(AbstractC7967j.m34446H(upperBounds), Object.class);
    }

    @Override // p336b9.InterfaceC4011C
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public AbstractC2173E mo8248C() {
        Type[] upperBounds = mo8239Q().getUpperBounds();
        Type[] lowerBounds = mo8239Q().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + mo8239Q());
        }
        if (lowerBounds.length == 1) {
            AbstractC2173E.a aVar = AbstractC2173E.f7343a;
            Intrinsics.m34619d(lowerBounds);
            Object objT0 = AbstractC7967j.m34504t0(lowerBounds);
            Intrinsics.checkNotNullExpressionValue(objT0, "single(...)");
            return aVar.m8243a((Type) objT0);
        }
        if (upperBounds.length == 1) {
            Intrinsics.m34619d(upperBounds);
            Type type = (Type) AbstractC7967j.m34504t0(upperBounds);
            if (!Intrinsics.m34617b(type, Object.class)) {
                AbstractC2173E.a aVar2 = AbstractC2173E.f7343a;
                Intrinsics.m34619d(type);
                return aVar2.m8243a(type);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p213R8.AbstractC2173E
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public WildcardType mo8239Q() {
        return this.f7349b;
    }

    @Override // p336b9.InterfaceC4016d
    public Collection getAnnotations() {
        return this.f7350c;
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return this.f7351d;
    }
}
