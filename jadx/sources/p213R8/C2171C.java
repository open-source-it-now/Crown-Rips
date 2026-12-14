package p213R8;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p105I8.EnumC0992l;
import p336b9.InterfaceC4034v;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: R8.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2171C extends AbstractC2173E implements InterfaceC4034v {

    /* JADX INFO: renamed from: b */
    private final Class f7339b;

    /* JADX INFO: renamed from: c */
    private final Collection f7340c;

    /* JADX INFO: renamed from: d */
    private final boolean f7341d;

    public C2171C(Class reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f7339b = reflectType;
        this.f7340c = CollectionsKt.m34527m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p213R8.AbstractC2173E
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Class mo8239Q() {
        return this.f7339b;
    }

    @Override // p336b9.InterfaceC4016d
    public Collection getAnnotations() {
        return this.f7340c;
    }

    @Override // p336b9.InterfaceC4034v
    public EnumC0992l getType() {
        if (Intrinsics.m34617b(mo8239Q(), Void.TYPE)) {
            return null;
        }
        return EnumC9062e.m38824c(mo8239Q().getName()).m38827f();
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return this.f7341d;
    }
}
