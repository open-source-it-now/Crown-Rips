package p141L8;

import android.support.v4.media.session.AbstractC3267b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L8.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1362C {

    /* JADX INFO: renamed from: a */
    private static final C1366G f4557a = new C1366G("InvalidModuleNotifier");

    /* JADX INFO: renamed from: a */
    public static final void m5163a(InterfaceC1367H interfaceC1367H) {
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        AbstractC3267b.m12643a(interfaceC1367H.mo2269u0(f4557a));
        throw new C1361B("Accessing invalid module descriptor " + interfaceC1367H);
    }
}
