package p201Q8;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1402i0;

/* JADX INFO: renamed from: Q8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2081b implements InterfaceC1400h0 {

    /* JADX INFO: renamed from: b */
    private final Annotation f7210b;

    public C2081b(Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f7210b = annotation;
    }

    @Override // p141L8.InterfaceC1400h0
    /* JADX INFO: renamed from: a */
    public InterfaceC1402i0 mo5219a() {
        InterfaceC1402i0 NO_SOURCE_FILE = InterfaceC1402i0.f4612a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    /* JADX INFO: renamed from: d */
    public final Annotation m8065d() {
        return this.f7210b;
    }
}
