package p118J9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p094H9.AbstractC0889d;
import p105I8.C0994n;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: J9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1115j implements InterfaceC1111f {

    /* JADX INFO: renamed from: a */
    public static final C1115j f3582a = new C1115j();

    /* JADX INFO: renamed from: b */
    private static final String f3583b = "second parameter must be of type KProperty<*> or its supertype";

    private C1115j() {
    }

    @Override // p118J9.InterfaceC1111f
    /* JADX INFO: renamed from: a */
    public String mo4210a(InterfaceC1434z interfaceC1434z) {
        return InterfaceC1111f.a.m4224a(this, interfaceC1434z);
    }

    @Override // p118J9.InterfaceC1111f
    /* JADX INFO: renamed from: b */
    public boolean mo4211b(InterfaceC1434z functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) functionDescriptor.mo2278h().get(1);
        C0994n.b bVar = C0994n.f3089k;
        Intrinsics.m34619d(interfaceC1424t0);
        AbstractC0367S abstractC0367SM3818a = bVar.m3818a(AbstractC9005e.m38601s(interfaceC1424t0));
        if (abstractC0367SM3818a == null) {
            return false;
        }
        AbstractC0367S type = interfaceC1424t0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return AbstractC0889d.m3426w(abstractC0367SM3818a, AbstractC0889d.m3398A(type));
    }

    @Override // p118J9.InterfaceC1111f
    public String getDescription() {
        return f3583b;
    }
}
