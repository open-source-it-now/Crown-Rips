package p513p9;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p034C9.C0410r0;
import p034C9.InterfaceC0338B0;
import p046D9.AbstractC0473g;
import p058E9.C0564l;
import p058E9.EnumC0560h;
import p082G9.InterfaceC0825d;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: p9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8641a extends AbstractC0382d0 implements InterfaceC0825d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC0338B0 f32484b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC8642b f32485c;

    /* JADX INFO: renamed from: d */
    private final boolean f32486d;

    /* JADX INFO: renamed from: e */
    private final C0410r0 f32487e;

    public /* synthetic */ C8641a(InterfaceC0338B0 interfaceC0338B0, InterfaceC8642b interfaceC8642b, boolean z10, C0410r0 c0410r0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0338B0, (i10 & 2) != 0 ? new C8643c(interfaceC0338B0) : interfaceC8642b, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? C0410r0.f1427b.m1560k() : c0410r0);
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: J0 */
    public List mo1240J0() {
        return CollectionsKt.m34527m();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: K0 */
    public C0410r0 mo1241K0() {
        return this.f32487e;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return this.f32486d;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: T0 */
    public AbstractC0382d0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C8641a(this.f32484b, mo1242L0(), mo1243M0(), newAttributes);
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public InterfaceC8642b mo1242L0() {
        return this.f32485c;
    }

    @Override // p034C9.AbstractC0382d0
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C8641a mo1262P0(boolean z10) {
        return z10 == mo1243M0() ? this : new C8641a(this.f32484b, mo1242L0(), z10, mo1241K0());
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C8641a mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC0338B0 interfaceC0338B0Mo1266a = this.f32484b.mo1266a(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(interfaceC0338B0Mo1266a, "refine(...)");
        return new C8641a(interfaceC0338B0Mo1266a, mo1242L0(), mo1243M0(), mo1241K0());
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo1249p() {
        return C0564l.m2300a(EnumC0560h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p034C9.AbstractC0382d0
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Captured(");
        sb2.append(this.f32484b);
        sb2.append(')');
        sb2.append(mo1243M0() ? "?" : "");
        return sb2.toString();
    }

    public C8641a(InterfaceC0338B0 typeProjection, InterfaceC8642b constructor, boolean z10, C0410r0 attributes) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f32484b = typeProjection;
        this.f32485c = constructor;
        this.f32486d = z10;
        this.f32487e = attributes;
    }
}
