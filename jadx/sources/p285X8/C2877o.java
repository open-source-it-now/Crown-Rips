package p285X8;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1393e;
import p336b9.InterfaceC4019g;
import p561t9.C9060c;

/* JADX INFO: renamed from: X8.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2877o implements InterfaceC2876n {

    /* JADX INFO: renamed from: a */
    public C9060c f10306a;

    @Override // p285X8.InterfaceC2876n
    /* JADX INFO: renamed from: a */
    public InterfaceC1393e mo11236a(InterfaceC4019g javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        return m11237b().m38813b(javaClass);
    }

    /* JADX INFO: renamed from: b */
    public final C9060c m11237b() {
        C9060c c9060c = this.f10306a;
        if (c9060c != null) {
            return c9060c;
        }
        Intrinsics.m34635t("resolver");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m11238c(C9060c c9060c) {
        Intrinsics.checkNotNullParameter(c9060c, "<set-?>");
        this.f10306a = c9060c;
    }
}
