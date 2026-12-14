package p345c7;

import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4083f {

    /* JADX INFO: renamed from: a */
    private final String[] f16784a;

    public C4083f(String[] names) {
        Intrinsics.checkNotNullParameter(names, "names");
        this.f16784a = names;
    }

    /* JADX INFO: renamed from: a */
    public final String[] m18473a() {
        return this.f16784a;
    }

    /* JADX INFO: renamed from: b */
    public final C4083f m18474b(C4083f c4083f) {
        return c4083f == null ? this : new C4083f((String[]) AbstractC7967j.m34425u(this.f16784a, c4083f.f16784a));
    }
}
