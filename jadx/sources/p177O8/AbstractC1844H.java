package p177O8;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1413o;
import p153M8.InterfaceC1548h;
import p449k9.C7919c;

/* JADX INFO: renamed from: O8.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1844H extends AbstractC1874n implements InterfaceC1373N {

    /* JADX INFO: renamed from: e */
    private final C7919c f6553e;

    /* JADX INFO: renamed from: f */
    private final String f6554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1844H(InterfaceC1367H module, C7919c fqName) {
        super(module, InterfaceC1548h.f5150g.m5836b(), fqName.m34153g(), InterfaceC1400h0.f4611a);
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f6553e = fqName;
        this.f6554f = "package " + fqName + " of " + module;
    }

    @Override // p141L8.InterfaceC1373N
    /* JADX INFO: renamed from: d */
    public final C7919c mo5180d() {
        return this.f6553e;
    }

    @Override // p177O8.AbstractC1874n, p141L8.InterfaceC1415p
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.mo5231h(this, obj);
    }

    @Override // p177O8.AbstractC1873m
    public String toString() {
        return this.f6554f;
    }

    @Override // p177O8.AbstractC1874n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1367H mo230b() {
        InterfaceC1409m interfaceC1409mMo230b = super.mo230b();
        Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC1367H) interfaceC1409mMo230b;
    }
}
