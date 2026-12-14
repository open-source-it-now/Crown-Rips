package p183P2;

import kotlin.jvm.internal.Intrinsics;
import p207R2.C2141k;

/* JADX INFO: renamed from: P2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1900a extends RuntimeException {

    /* JADX INFO: renamed from: a */
    private final C2141k f6797a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1900a(String str, C2141k encodedImage) {
        super(str);
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        this.f6797a = encodedImage;
    }

    /* JADX INFO: renamed from: a */
    public final C2141k m7363a() {
        return this.f6797a;
    }
}
