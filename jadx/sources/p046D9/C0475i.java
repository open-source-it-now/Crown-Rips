package p046D9;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0382d0;
import p034C9.C0410r0;
import p034C9.InterfaceC0338B0;
import p058E9.C0564l;
import p058E9.EnumC0560h;
import p082G9.EnumC0823b;
import p082G9.InterfaceC0825d;
import p141L8.InterfaceC1410m0;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: D9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0475i extends AbstractC0382d0 implements InterfaceC0825d {

    /* JADX INFO: renamed from: b */
    private final EnumC0823b f1562b;

    /* JADX INFO: renamed from: c */
    private final C0480n f1563c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0360M0 f1564d;

    /* JADX INFO: renamed from: e */
    private final C0410r0 f1565e;

    /* JADX INFO: renamed from: f */
    private final boolean f1566f;

    /* JADX INFO: renamed from: i */
    private final boolean f1567i;

    public /* synthetic */ C0475i(EnumC0823b enumC0823b, C0480n c0480n, AbstractC0360M0 abstractC0360M0, C0410r0 c0410r0, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC0823b, c0480n, abstractC0360M0, (i10 & 8) != 0 ? C0410r0.f1427b.m1560k() : c0410r0, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? false : z11);
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: J0 */
    public List mo1240J0() {
        return CollectionsKt.m34527m();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: K0 */
    public C0410r0 mo1241K0() {
        return this.f1565e;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return this.f1566f;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: T0 */
    public AbstractC0382d0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C0475i(this.f1562b, mo1242L0(), this.f1564d, newAttributes, mo1243M0(), this.f1567i);
    }

    /* JADX INFO: renamed from: U0 */
    public final EnumC0823b m1878U0() {
        return this.f1562b;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C0480n mo1242L0() {
        return this.f1563c;
    }

    /* JADX INFO: renamed from: W0 */
    public final AbstractC0360M0 m1880W0() {
        return this.f1564d;
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m1881X0() {
        return this.f1567i;
    }

    @Override // p034C9.AbstractC0382d0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public C0475i mo1262P0(boolean z10) {
        return new C0475i(this.f1562b, mo1242L0(), this.f1564d, mo1241K0(), z10, false, 32, null);
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public C0475i mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        EnumC0823b enumC0823b = this.f1562b;
        C0480n c0480nMo1392a = mo1242L0().mo1392a(kotlinTypeRefiner);
        AbstractC0360M0 abstractC0360M0 = this.f1564d;
        return new C0475i(enumC0823b, c0480nMo1392a, abstractC0360M0 != null ? kotlinTypeRefiner.mo1549a(abstractC0360M0).mo1379O0() : null, mo1241K0(), mo1243M0(), false, 32, null);
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo1249p() {
        return C0564l.m2300a(EnumC0560h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public C0475i(EnumC0823b captureStatus, C0480n constructor, AbstractC0360M0 abstractC0360M0, C0410r0 attributes, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f1562b = captureStatus;
        this.f1563c = constructor;
        this.f1564d = abstractC0360M0;
        this.f1565e = attributes;
        this.f1566f = z10;
        this.f1567i = z11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0475i(EnumC0823b captureStatus, AbstractC0360M0 abstractC0360M0, InterfaceC0338B0 projection, InterfaceC1410m0 typeParameter) {
        this(captureStatus, new C0480n(projection, null, null, typeParameter, 6, null), abstractC0360M0, null, false, false, 56, null);
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
    }
}
