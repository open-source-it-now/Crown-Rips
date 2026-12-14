package p359d9;

import kotlin.jvm.internal.Intrinsics;
import p010A9.EnumC0079r;
import p010A9.InterfaceC0080s;
import p141L8.InterfaceC1402i0;
import p624y9.C9464y;

/* JADX INFO: renamed from: d9.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6082z implements InterfaceC0080s {

    /* JADX INFO: renamed from: b */
    private final InterfaceC6080x f23022b;

    /* JADX INFO: renamed from: c */
    private final C9464y f23023c;

    /* JADX INFO: renamed from: d */
    private final boolean f23024d;

    /* JADX INFO: renamed from: e */
    private final EnumC0079r f23025e;

    public C6082z(InterfaceC6080x binaryClass, C9464y c9464y, boolean z10, EnumC0079r abiStability) {
        Intrinsics.checkNotNullParameter(binaryClass, "binaryClass");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        this.f23022b = binaryClass;
        this.f23023c = c9464y;
        this.f23024d = z10;
        this.f23025e = abiStability;
    }

    @Override // p141L8.InterfaceC1400h0
    /* JADX INFO: renamed from: a */
    public InterfaceC1402i0 mo5219a() {
        InterfaceC1402i0 NO_SOURCE_FILE = InterfaceC1402i0.f4612a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // p010A9.InterfaceC0080s
    /* JADX INFO: renamed from: c */
    public String mo283c() {
        return "Class '" + this.f23022b.mo8084g().m34135a().m34147a() + '\'';
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC6080x m25805d() {
        return this.f23022b;
    }

    public String toString() {
        return C6082z.class.getSimpleName() + ": " + this.f23022b;
    }
}
