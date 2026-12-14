package p141L8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L8.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1382X {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1401i f4582a;

    /* JADX INFO: renamed from: b */
    private final List f4583b;

    /* JADX INFO: renamed from: c */
    private final C1382X f4584c;

    public C1382X(InterfaceC1401i classifierDescriptor, List arguments, C1382X c1382x) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "classifierDescriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f4582a = classifierDescriptor;
        this.f4583b = arguments;
        this.f4584c = c1382x;
    }

    /* JADX INFO: renamed from: a */
    public final List m5196a() {
        return this.f4583b;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1401i m5197b() {
        return this.f4582a;
    }

    /* JADX INFO: renamed from: c */
    public final C1382X m5198c() {
        return this.f4584c;
    }
}
