package p421i7;

import kotlin.jvm.internal.Intrinsics;
import p370e7.C6186r;

/* JADX INFO: renamed from: i7.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6854l {

    /* JADX INFO: renamed from: a */
    private final String f27151a;

    /* JADX INFO: renamed from: b */
    private C6186r f27152b;

    /* JADX INFO: renamed from: c */
    private C6186r f27153c;

    public C6854l(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f27151a = name;
    }

    /* JADX INFO: renamed from: a */
    public final C6853k m29974a() {
        return new C6853k(this.f27151a, this.f27152b, this.f27153c);
    }

    /* JADX INFO: renamed from: b */
    public final void m29975b(C6186r c6186r) {
        this.f27152b = c6186r;
    }

    /* JADX INFO: renamed from: c */
    public final void m29976c(C6186r c6186r) {
        this.f27153c = c6186r;
    }
}
