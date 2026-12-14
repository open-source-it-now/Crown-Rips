package p525q9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p105I8.C0995o;
import p141L8.AbstractC1433y;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;

/* JADX INFO: renamed from: q9.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8806D extends AbstractC8807E {
    public C8806D(short s10) {
        super(Short.valueOf(s10));
    }

    @Override // p525q9.AbstractC8814g
    /* JADX INFO: renamed from: a */
    public AbstractC0367S mo37692a(InterfaceC1367H module) {
        AbstractC0382d0 abstractC0382d0Mo180s;
        Intrinsics.checkNotNullParameter(module, "module");
        InterfaceC1393e interfaceC1393eM5290b = AbstractC1433y.m5290b(module, C0995o.a.f3147E0);
        return (interfaceC1393eM5290b == null || (abstractC0382d0Mo180s = interfaceC1393eM5290b.mo180s()) == null) ? C0564l.m2302d(EnumC0563k.f1870C0, "UShort") : abstractC0382d0Mo180s;
    }

    @Override // p525q9.AbstractC8814g
    public String toString() {
        return ((Number) mo37702b()).intValue() + ".toUShort()";
    }
}
