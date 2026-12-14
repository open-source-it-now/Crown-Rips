package p118J9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: J9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1118m implements InterfaceC1111f {

    /* JADX INFO: renamed from: a */
    public static final C1118m f3588a = new C1118m();

    /* JADX INFO: renamed from: b */
    private static final String f3589b = "should not have varargs or parameters with default values";

    private C1118m() {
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
        List<InterfaceC1424t0> listMo2278h = functionDescriptor.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        if (listMo2278h != null && listMo2278h.isEmpty()) {
            return true;
        }
        for (InterfaceC1424t0 interfaceC1424t0 : listMo2278h) {
            Intrinsics.m34619d(interfaceC1424t0);
            if (AbstractC9005e.m38588f(interfaceC1424t0) || interfaceC1424t0.mo5278g0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // p118J9.InterfaceC1111f
    public String getDescription() {
        return f3589b;
    }
}
