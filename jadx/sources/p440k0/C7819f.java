package p440k0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7819f {

    /* JADX INFO: renamed from: a */
    private final Class f30216a;

    /* JADX INFO: renamed from: b */
    private final Function1 f30217b;

    public C7819f(Class clazz, Function1 initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f30216a = clazz;
        this.f30217b = initializer;
    }

    /* JADX INFO: renamed from: a */
    public final Class m33958a() {
        return this.f30216a;
    }

    /* JADX INFO: renamed from: b */
    public final Function1 m33959b() {
        return this.f30217b;
    }
}
