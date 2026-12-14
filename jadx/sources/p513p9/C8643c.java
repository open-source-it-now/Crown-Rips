package p513p9;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p046D9.AbstractC0473g;
import p046D9.C0480n;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1399h;

/* JADX INFO: renamed from: p9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8643c implements InterfaceC8642b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0338B0 f32488a;

    /* JADX INFO: renamed from: b */
    private C0480n f32489b;

    public C8643c(InterfaceC0338B0 projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.f32488a = projection;
        mo1893b().mo1267b();
        EnumC0362N0 enumC0362N0 = EnumC0362N0.INVARIANT;
    }

    @Override // p513p9.InterfaceC8642b
    /* JADX INFO: renamed from: b */
    public InterfaceC0338B0 mo1893b() {
        return this.f32488a;
    }

    /* JADX INFO: renamed from: c */
    public Void m37200c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final C0480n m37201d() {
        return this.f32489b;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C8643c mo1392a(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC0338B0 interfaceC0338B0Mo1266a = mo1893b().mo1266a(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(interfaceC0338B0Mo1266a, "refine(...)");
        return new C8643c(interfaceC0338B0Mo1266a);
    }

    /* JADX INFO: renamed from: f */
    public final void m37203f(C0480n c0480n) {
        this.f32489b = c0480n;
    }

    @Override // p034C9.InterfaceC0418v0
    public List getParameters() {
        return CollectionsKt.m34527m();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: o */
    public AbstractC0989i mo1398o() {
        AbstractC0989i abstractC0989iMo1398o = mo1893b().getType().mo1242L0().mo1398o();
        Intrinsics.checkNotNullExpressionValue(abstractC0989iMo1398o, "getBuiltIns(...)");
        return abstractC0989iMo1398o;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: p */
    public Collection mo1399p() {
        AbstractC0367S type = mo1893b().mo1267b() == EnumC0362N0.OUT_VARIANCE ? mo1893b().getType() : mo1398o().m3764J();
        Intrinsics.m34619d(type);
        return CollectionsKt.m34519e(type);
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ InterfaceC1399h mo267q() {
        return (InterfaceC1399h) m37200c();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: r */
    public boolean mo268r() {
        return false;
    }

    public String toString() {
        return "CapturedTypeConstructor(" + mo1893b() + ')';
    }
}
