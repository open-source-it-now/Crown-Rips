package p141L8;

import kotlin.jvm.internal.Intrinsics;
import p598w9.InterfaceC9311g;

/* JADX INFO: renamed from: L8.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1425u {
    protected AbstractC1425u() {
    }

    /* JADX INFO: renamed from: a */
    public final Integer m5281a(AbstractC1425u visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return mo5246b().mo5286a(visibility.mo5246b());
    }

    /* JADX INFO: renamed from: b */
    public abstract AbstractC1432x0 mo5246b();

    /* JADX INFO: renamed from: c */
    public abstract String mo5247c();

    /* JADX INFO: renamed from: d */
    public final boolean m5282d() {
        return mo5246b().m5287c();
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10);

    /* JADX INFO: renamed from: f */
    public abstract AbstractC1425u mo5248f();

    public final String toString() {
        return mo5246b().toString();
    }
}
