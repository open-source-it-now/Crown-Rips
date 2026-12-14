package p069F8;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: F8.a0 */
/* JADX INFO: loaded from: classes3.dex */
class C0691a0 implements Comparator {

    /* JADX INFO: renamed from: a */
    private final Function2 f2280a;

    public C0691a0(Function2 function2) {
        this.f2280a = function2;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return AbstractC0700d0.m2802F(this.f2280a, obj, obj2);
    }
}
