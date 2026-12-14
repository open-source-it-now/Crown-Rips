package p498o9;

import kotlin.jvm.functions.Function2;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1409m;

/* JADX INFO: renamed from: o9.f */
/* JADX INFO: loaded from: classes3.dex */
class C8495f implements Function2 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1385a f32188a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1385a f32189b;

    public C8495f(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2) {
        this.f32188a = interfaceC1385a;
        this.f32189b = interfaceC1385a2;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(C8496g.m36685i(this.f32188a, this.f32189b, (InterfaceC1409m) obj, (InterfaceC1409m) obj2));
    }
}
