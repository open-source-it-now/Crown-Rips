package p141L8;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p550s9.AbstractC9005e;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: L8.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1396f0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1393e f4607a;

    /* JADX INFO: renamed from: b */
    private final Function1 f4608b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0473g f4609c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0200i f4610d;

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ InterfaceC8071k[] f4606f = {C8010F.m34605h(new C8042x(C1396f0.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: e */
    public static final a f4605e = new a(null);

    /* JADX INFO: renamed from: L8.f0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1396f0 m5218a(InterfaceC1393e classDescriptor, InterfaceC0205n storageManager, AbstractC0473g kotlinTypeRefinerForOwnerModule, Function1 scopeFactory) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            Intrinsics.checkNotNullParameter(scopeFactory, "scopeFactory");
            return new C1396f0(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }

        private a() {
        }
    }

    public /* synthetic */ C1396f0(InterfaceC1393e interfaceC1393e, InterfaceC0205n interfaceC0205n, Function1 function1, AbstractC0473g abstractC0473g, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1393e, interfaceC0205n, function1, abstractC0473g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC9262k m5214d(C1396f0 c1396f0, AbstractC0473g abstractC0473g) {
        return (InterfaceC9262k) c1396f0.f4608b.invoke(abstractC0473g);
    }

    /* JADX INFO: renamed from: e */
    private final InterfaceC9262k m5215e() {
        return (InterfaceC9262k) AbstractC0204m.m808a(this.f4610d, this, f4606f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final InterfaceC9262k m5216f(C1396f0 c1396f0) {
        return (InterfaceC9262k) c1396f0.f4608b.invoke(c1396f0.f4609c);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC9262k m5217c(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.mo1870d(AbstractC9005e.m38601s(this.f4607a))) {
            return m5215e();
        }
        InterfaceC0418v0 interfaceC0418v0Mo240k = this.f4607a.mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        return !kotlinTypeRefiner.mo1871e(interfaceC0418v0Mo240k) ? m5215e() : kotlinTypeRefiner.mo1869c(this.f4607a, new C1394e0(this, kotlinTypeRefiner));
    }

    private C1396f0(InterfaceC1393e interfaceC1393e, InterfaceC0205n interfaceC0205n, Function1 function1, AbstractC0473g abstractC0473g) {
        this.f4607a = interfaceC1393e;
        this.f4608b = function1;
        this.f4609c = abstractC0473g;
        this.f4610d = interfaceC0205n.mo767d(new C1392d0(this));
    }
}
