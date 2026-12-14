package p242U1;

import kotlin.jvm.internal.Intrinsics;
import p230T1.C2356a;

/* JADX INFO: renamed from: U1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2467a implements InterfaceC2468b {

    /* JADX INFO: renamed from: a */
    public static final C2467a f8689a = new C2467a();

    private C2467a() {
    }

    @Override // p242U1.InterfaceC2468b
    /* JADX INFO: renamed from: a */
    public boolean mo9519a(C2356a tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return false;
    }

    @Override // p242U1.InterfaceC2468b
    /* JADX INFO: renamed from: b */
    public void mo9520b(C2356a tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // p242U1.InterfaceC2468b
    /* JADX INFO: renamed from: c */
    public void mo9521c(C2356a tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
