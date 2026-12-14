package p141L8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0382d0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0418v0;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;

/* JADX INFO: renamed from: L8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1389c implements InterfaceC1410m0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1410m0 f4590a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1409m f4591b;

    /* JADX INFO: renamed from: c */
    private final int f4592c;

    public C1389c(InterfaceC1410m0 originalDescriptor, InterfaceC1409m declarationDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(originalDescriptor, "originalDescriptor");
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        this.f4590a = originalDescriptor;
        this.f4591b = declarationDescriptor;
        this.f4592c = i10;
    }

    @Override // p141L8.InterfaceC1410m0
    /* JADX INFO: renamed from: E */
    public boolean mo5202E() {
        return this.f4590a.mo5202E();
    }

    @Override // p141L8.InterfaceC1411n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        return this.f4591b;
    }

    @Override // p141L8.InterfaceC1410m0
    /* JADX INFO: renamed from: e0 */
    public InterfaceC0205n mo5203e0() {
        InterfaceC0205n interfaceC0205nMo5203e0 = this.f4590a.mo5203e0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0205nMo5203e0, "getStorageManager(...)");
        return interfaceC0205nMo5203e0;
    }

    @Override // p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        return this.f4590a.getAnnotations();
    }

    @Override // p141L8.InterfaceC1410m0
    public int getIndex() {
        return this.f4592c + this.f4590a.getIndex();
    }

    @Override // p141L8.InterfaceC1369J
    public C7922f getName() {
        C7922f name = this.f4590a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p141L8.InterfaceC1410m0
    public List getUpperBounds() {
        List upperBounds = this.f4590a.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // p141L8.InterfaceC1415p
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        InterfaceC1400h0 interfaceC1400h0Mo239j = this.f4590a.mo239j();
        Intrinsics.checkNotNullExpressionValue(interfaceC1400h0Mo239j, "getSource(...)");
        return interfaceC1400h0Mo239j;
    }

    @Override // p141L8.InterfaceC1410m0, p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: k */
    public InterfaceC0418v0 mo240k() {
        InterfaceC0418v0 interfaceC0418v0Mo240k = this.f4590a.mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        return interfaceC0418v0Mo240k;
    }

    @Override // p141L8.InterfaceC1410m0
    /* JADX INFO: renamed from: k0 */
    public boolean mo5204k0() {
        return true;
    }

    @Override // p141L8.InterfaceC1410m0
    /* JADX INFO: renamed from: n */
    public EnumC0362N0 mo5205n() {
        EnumC0362N0 enumC0362N0Mo5205n = this.f4590a.mo5205n();
        Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo5205n, "getVariance(...)");
        return enumC0362N0Mo5205n;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return this.f4590a.mo2268r0(interfaceC1413o, obj);
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: s */
    public AbstractC0382d0 mo180s() {
        AbstractC0382d0 abstractC0382d0Mo180s = this.f4590a.mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        return abstractC0382d0Mo180s;
    }

    public String toString() {
        return this.f4590a + "[inner-copy]";
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: a */
    public InterfaceC1410m0 mo2263a() {
        InterfaceC1410m0 interfaceC1410m0Mo2263a = this.f4590a.mo2263a();
        Intrinsics.checkNotNullExpressionValue(interfaceC1410m0Mo2263a, "getOriginal(...)");
        return interfaceC1410m0Mo2263a;
    }
}
