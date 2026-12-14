package p347c9;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: c9.a */
/* JADX INFO: loaded from: classes3.dex */
class C4114a implements Function1 {

    /* JADX INFO: renamed from: a */
    private final AbstractC4120d f16829a;

    /* JADX INFO: renamed from: b */
    private final AbstractC4120d.a f16830b;

    public C4114a(AbstractC4120d abstractC4120d, AbstractC4120d.a aVar) {
        this.f16829a = abstractC4120d;
        this.f16830b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(AbstractC4120d.m18506i(this.f16829a, this.f16830b, obj));
    }
}
