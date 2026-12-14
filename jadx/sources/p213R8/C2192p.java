package p213R8;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: R8.p */
/* JADX INFO: loaded from: classes3.dex */
class C2192p implements Function1 {

    /* JADX INFO: renamed from: a */
    private final C2193q f7383a;

    public C2192p(C2193q c2193q) {
        this.f7383a = c2193q;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(C2193q.m8300S(this.f7383a, (Method) obj));
    }
}
