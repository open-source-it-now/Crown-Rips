package p213R8;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4026n;

/* JADX INFO: renamed from: R8.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2199w extends AbstractC2201y implements InterfaceC4026n {

    /* JADX INFO: renamed from: a */
    private final Field f7395a;

    public C2199w(Field member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f7395a = member;
    }

    @Override // p336b9.InterfaceC4026n
    /* JADX INFO: renamed from: G */
    public boolean mo8343G() {
        return mo8241R().isEnumConstant();
    }

    @Override // p336b9.InterfaceC4026n
    /* JADX INFO: renamed from: O */
    public boolean mo8344O() {
        return false;
    }

    @Override // p213R8.AbstractC2201y
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Field mo8241R() {
        return this.f7395a;
    }

    @Override // p336b9.InterfaceC4026n
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public AbstractC2173E getType() {
        AbstractC2173E.a aVar = AbstractC2173E.f7343a;
        Type genericType = mo8241R().getGenericType();
        Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
        return aVar.m8243a(genericType);
    }
}
