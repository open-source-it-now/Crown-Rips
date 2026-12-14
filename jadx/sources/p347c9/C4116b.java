package p347c9;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: c9.b */
/* JADX INFO: loaded from: classes3.dex */
class C4116b implements Function1 {

    /* JADX INFO: renamed from: a */
    private final C4149r0 f16832a;

    /* JADX INFO: renamed from: b */
    private final C4128h[] f16833b;

    public C4116b(C4149r0 c4149r0, C4128h[] c4128hArr) {
        this.f16832a = c4149r0;
        this.f16833b = c4128hArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC4120d.m18502e(this.f16832a, this.f16833b, ((Number) obj).intValue());
    }
}
