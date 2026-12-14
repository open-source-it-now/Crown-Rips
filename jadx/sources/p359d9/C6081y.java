package p359d9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1402i0;
import p297Y8.C3006D;

/* JADX INFO: renamed from: d9.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6081y implements InterfaceC1400h0 {

    /* JADX INFO: renamed from: b */
    private final C3006D f23021b;

    public C6081y(C3006D packageFragment) {
        Intrinsics.checkNotNullParameter(packageFragment, "packageFragment");
        this.f23021b = packageFragment;
    }

    @Override // p141L8.InterfaceC1400h0
    /* JADX INFO: renamed from: a */
    public InterfaceC1402i0 mo5219a() {
        InterfaceC1402i0 NO_SOURCE_FILE = InterfaceC1402i0.f4612a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public String toString() {
        return this.f23021b + ": " + this.f23021b.m11623M0().keySet();
    }
}
