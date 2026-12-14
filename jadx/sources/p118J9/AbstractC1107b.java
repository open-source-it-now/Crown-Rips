package p118J9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1434z;

/* JADX INFO: renamed from: J9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1107b {
    /* JADX INFO: renamed from: a */
    public final AbstractC1112g m4216a(InterfaceC1434z functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        for (C1113h c1113h : mo4217b()) {
            if (c1113h.m4227b(functionDescriptor)) {
                return c1113h.m4226a(functionDescriptor);
            }
        }
        return AbstractC1112g.a.f3570b;
    }

    /* JADX INFO: renamed from: b */
    public abstract List mo4217b();
}
