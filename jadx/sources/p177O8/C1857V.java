package p177O8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.C0348G0;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1413o;
import p141L8.InterfaceC1424t0;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p462l8.AbstractC8202g;
import p525q9.AbstractC8814g;

/* JADX INFO: renamed from: O8.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1857V extends AbstractC1859X implements InterfaceC1424t0 {

    /* JADX INFO: renamed from: r */
    public static final a f6619r = new a(null);

    /* JADX INFO: renamed from: f */
    private final int f6620f;

    /* JADX INFO: renamed from: i */
    private final boolean f6621i;

    /* JADX INFO: renamed from: n */
    private final boolean f6622n;

    /* JADX INFO: renamed from: o */
    private final boolean f6623o;

    /* JADX INFO: renamed from: p */
    private final AbstractC0367S f6624p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC1424t0 f6625q;

    /* JADX INFO: renamed from: O8.V$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1857V m7209a(InterfaceC1385a containingDeclaration, InterfaceC1424t0 interfaceC1424t0, int i10, InterfaceC1548h annotations, C7922f name, AbstractC0367S outType, boolean z10, boolean z11, boolean z12, AbstractC0367S abstractC0367S, InterfaceC1400h0 source, Function0 function0) {
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            return function0 == null ? new C1857V(containingDeclaration, interfaceC1424t0, i10, annotations, name, outType, z10, z11, z12, abstractC0367S, source) : new b(containingDeclaration, interfaceC1424t0, i10, annotations, name, outType, z10, z11, z12, abstractC0367S, source, function0);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: O8.V$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends C1857V {

        /* JADX INFO: renamed from: s */
        private final Lazy f6626s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1385a containingDeclaration, InterfaceC1424t0 interfaceC1424t0, int i10, InterfaceC1548h annotations, C7922f name, AbstractC0367S outType, boolean z10, boolean z11, boolean z12, AbstractC0367S abstractC0367S, InterfaceC1400h0 source, Function0 destructuringVariables) {
            super(containingDeclaration, interfaceC1424t0, i10, annotations, name, outType, z10, z11, z12, abstractC0367S, source);
            Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(outType, "outType");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(destructuringVariables, "destructuringVariables");
            this.f6626s = AbstractC8202g.m35228a(destructuringVariables);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: M0 */
        public static final List m7211M0(b bVar) {
            return bVar.m7212N0();
        }

        /* JADX INFO: renamed from: N0 */
        public final List m7212N0() {
            return (List) this.f6626s.getValue();
        }

        @Override // p177O8.C1857V, p141L8.InterfaceC1424t0
        /* JADX INFO: renamed from: i0 */
        public InterfaceC1424t0 mo5279i0(InterfaceC1385a newOwner, C7922f newName, int i10) {
            Intrinsics.checkNotNullParameter(newOwner, "newOwner");
            Intrinsics.checkNotNullParameter(newName, "newName");
            InterfaceC1548h annotations = getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
            AbstractC0367S type = getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            boolean zMo5280q0 = mo5280q0();
            boolean zMo5277X = mo5277X();
            boolean zMo5276V = mo5276V();
            AbstractC0367S abstractC0367SMo5278g0 = mo5278g0();
            InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            return new b(newOwner, null, i10, annotations, newName, type, zMo5280q0, zMo5277X, zMo5276V, abstractC0367SMo5278g0, NO_SOURCE, new C1858W(this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1857V(InterfaceC1385a containingDeclaration, InterfaceC1424t0 interfaceC1424t0, int i10, InterfaceC1548h annotations, C7922f name, AbstractC0367S outType, boolean z10, boolean z11, boolean z12, AbstractC0367S abstractC0367S, InterfaceC1400h0 source) {
        super(containingDeclaration, annotations, name, outType, source);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outType, "outType");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f6620f = i10;
        this.f6621i = z10;
        this.f6622n = z11;
        this.f6623o = z12;
        this.f6624p = abstractC0367S;
        this.f6625q = interfaceC1424t0 == null ? this : interfaceC1424t0;
    }

    /* JADX INFO: renamed from: I0 */
    public static final C1857V m7206I0(InterfaceC1385a interfaceC1385a, InterfaceC1424t0 interfaceC1424t0, int i10, InterfaceC1548h interfaceC1548h, C7922f c7922f, AbstractC0367S abstractC0367S, boolean z10, boolean z11, boolean z12, AbstractC0367S abstractC0367S2, InterfaceC1400h0 interfaceC1400h0, Function0 function0) {
        return f6619r.m7209a(interfaceC1385a, interfaceC1424t0, i10, interfaceC1548h, c7922f, abstractC0367S, z10, z11, z12, abstractC0367S2, interfaceC1400h0, function0);
    }

    /* JADX INFO: renamed from: J0 */
    public Void m7207J0() {
        return null;
    }

    @Override // p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1424t0 mo177c(C0348G0 substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.m1312k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p141L8.InterfaceC1426u0
    /* JADX INFO: renamed from: U */
    public /* bridge */ /* synthetic */ AbstractC8814g mo2273U() {
        return (AbstractC8814g) m7207J0();
    }

    @Override // p141L8.InterfaceC1424t0
    /* JADX INFO: renamed from: V */
    public boolean mo5276V() {
        return this.f6623o;
    }

    @Override // p141L8.InterfaceC1424t0
    /* JADX INFO: renamed from: X */
    public boolean mo5277X() {
        return this.f6622n;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: e */
    public Collection mo2275e() {
        Collection collectionMo2275e = mo230b().mo2275e();
        Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo2275e, 10));
        Iterator it = collectionMo2275e.iterator();
        while (it.hasNext()) {
            arrayList.add((InterfaceC1424t0) ((InterfaceC1385a) it.next()).mo2278h().get(getIndex()));
        }
        return arrayList;
    }

    @Override // p141L8.InterfaceC1426u0
    /* JADX INFO: renamed from: f0 */
    public boolean mo2276f0() {
        return false;
    }

    @Override // p141L8.InterfaceC1424t0
    /* JADX INFO: renamed from: g0 */
    public AbstractC0367S mo5278g0() {
        return this.f6624p;
    }

    @Override // p141L8.InterfaceC1424t0
    public int getIndex() {
        return this.f6620f;
    }

    @Override // p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        AbstractC1425u LOCAL = AbstractC1423t.f4624f;
        Intrinsics.checkNotNullExpressionValue(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // p141L8.InterfaceC1424t0
    /* JADX INFO: renamed from: i0 */
    public InterfaceC1424t0 mo5279i0(InterfaceC1385a newOwner, C7922f newName, int i10) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newName, "newName");
        InterfaceC1548h annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        AbstractC0367S type = getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        boolean zMo5280q0 = mo5280q0();
        boolean zMo5277X = mo5277X();
        boolean zMo5276V = mo5276V();
        AbstractC0367S abstractC0367SMo5278g0 = mo5278g0();
        InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return new C1857V(newOwner, null, i10, annotations, newName, type, zMo5280q0, zMo5277X, zMo5276V, abstractC0367SMo5278g0, NO_SOURCE);
    }

    @Override // p141L8.InterfaceC1424t0
    /* JADX INFO: renamed from: q0 */
    public boolean mo5280q0() {
        if (!this.f6621i) {
            return false;
        }
        InterfaceC1385a interfaceC1385aMo230b = mo230b();
        Intrinsics.m34620e(interfaceC1385aMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
        return ((InterfaceC1387b) interfaceC1385aMo230b).mo2280i().m5201a();
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.mo5230g(this, obj);
    }

    @Override // p177O8.AbstractC1874n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1385a mo230b() {
        InterfaceC1409m interfaceC1409mMo230b = super.mo230b();
        Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC1385a) interfaceC1409mMo230b;
    }

    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: a */
    public InterfaceC1424t0 mo2263a() {
        InterfaceC1424t0 interfaceC1424t0 = this.f6625q;
        return interfaceC1424t0 == this ? this : interfaceC1424t0.mo2263a();
    }
}
