package p174O5;

import java.util.Map;
import p090H5.EnumC0865a;
import p090H5.InterfaceC0871g;
import p126K5.C1224b;

/* JADX INFO: renamed from: O5.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1809o implements InterfaceC0871g {

    /* JADX INFO: renamed from: a */
    private final C1804j f6470a = new C1804j();

    @Override // p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (enumC0865a == EnumC0865a.UPC_A) {
            return this.f6470a.mo3322a("0".concat(String.valueOf(str)), EnumC0865a.EAN_13, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(enumC0865a)));
    }
}
