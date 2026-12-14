package p034C9;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;
import p141L8.InterfaceC1410m0;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: C9.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0396k0 extends AbstractC0340C0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1410m0 f1402a;

    /* JADX INFO: renamed from: b */
    private final Lazy f1403b;

    public C0396k0(InterfaceC1410m0 typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this.f1402a = typeParameter;
        this.f1403b = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0394j0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final AbstractC0367S m1487d(C0396k0 c0396k0) {
        return AbstractC0398l0.m1491b(c0396k0.f1402a);
    }

    /* JADX INFO: renamed from: f */
    private final AbstractC0367S m1489f() {
        return (AbstractC0367S) this.f1403b.getValue();
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: a */
    public InterfaceC0338B0 mo1266a(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: b */
    public EnumC0362N0 mo1267b() {
        return EnumC0362N0.OUT_VARIANCE;
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: c */
    public boolean mo1268c() {
        return true;
    }

    @Override // p034C9.InterfaceC0338B0
    public AbstractC0367S getType() {
        return m1489f();
    }
}
