package p118J9;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: J9.y */
/* JADX INFO: loaded from: classes3.dex */
class C1130y implements Function1 {

    /* JADX INFO: renamed from: a */
    private final AbstractC1131z f3667a;

    public C1130y(AbstractC1131z abstractC1131z) {
        this.f3667a = abstractC1131z;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Integer.valueOf(AbstractC1131z.m4253g(this.f3667a, (String) obj));
    }
}
