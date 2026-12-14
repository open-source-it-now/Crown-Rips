package p525q9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p141L8.AbstractC1433y;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;
import p449k9.C7918b;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p498o9.AbstractC8498i;

/* JADX INFO: renamed from: q9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8818k extends AbstractC8814g {

    /* JADX INFO: renamed from: b */
    private final C7918b f32988b;

    /* JADX INFO: renamed from: c */
    private final C7922f f32989c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8818k(C7918b enumClassId, C7922f enumEntryName) {
        super(AbstractC8213r.m35247a(enumClassId, enumEntryName));
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        this.f32988b = enumClassId;
        this.f32989c = enumEntryName;
    }

    @Override // p525q9.AbstractC8814g
    /* JADX INFO: renamed from: a */
    public AbstractC0367S mo37692a(InterfaceC1367H module) {
        AbstractC0382d0 abstractC0382d0Mo180s;
        Intrinsics.checkNotNullParameter(module, "module");
        InterfaceC1393e interfaceC1393eM5290b = AbstractC1433y.m5290b(module, this.f32988b);
        if (interfaceC1393eM5290b != null) {
            if (!AbstractC8498i.m36714A(interfaceC1393eM5290b)) {
                interfaceC1393eM5290b = null;
            }
            if (interfaceC1393eM5290b != null && (abstractC0382d0Mo180s = interfaceC1393eM5290b.mo180s()) != null) {
                return abstractC0382d0Mo180s;
            }
        }
        return C0564l.m2302d(EnumC0563k.f1872D0, this.f32988b.toString(), this.f32989c.toString());
    }

    /* JADX INFO: renamed from: c */
    public final C7922f m37710c() {
        return this.f32989c;
    }

    @Override // p525q9.AbstractC8814g
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f32988b.m34141h());
        sb2.append('.');
        sb2.append(this.f32989c);
        return sb2.toString();
    }
}
