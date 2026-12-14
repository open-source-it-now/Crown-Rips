package p586v9;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p022B9.C0197f;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;

/* JADX INFO: renamed from: v9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9260i extends AbstractC9252a {

    /* JADX INFO: renamed from: b */
    private final InterfaceC0200i f34821b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9260i(Function0 getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(getScope, "getScope");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final InterfaceC9262k m39732k(Function0 function0) {
        InterfaceC9262k interfaceC9262k = (InterfaceC9262k) function0.invoke();
        return interfaceC9262k instanceof AbstractC9252a ? ((AbstractC9252a) interfaceC9262k).m39693h() : interfaceC9262k;
    }

    @Override // p586v9.AbstractC9252a
    /* JADX INFO: renamed from: i */
    protected InterfaceC9262k mo39694i() {
        return (InterfaceC9262k) this.f34821b.invoke();
    }

    public /* synthetic */ C9260i(InterfaceC0205n interfaceC0205n, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? C0197f.f704e : interfaceC0205n, function0);
    }

    public C9260i(InterfaceC0205n storageManager, Function0 getScope) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(getScope, "getScope");
        this.f34821b = storageManager.mo767d(new C9259h(getScope));
    }
}
