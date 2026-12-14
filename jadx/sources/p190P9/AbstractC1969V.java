package p190P9;

import p250U9.AbstractC2572F;
import p250U9.AbstractC2606u;

/* JADX INFO: renamed from: P9.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1969V {

    /* JADX INFO: renamed from: a */
    private static final boolean f6948a = AbstractC2572F.m10007f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b */
    private static final InterfaceC1975Y f6949b = m7678b();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1975Y m7677a() {
        return f6949b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private static final InterfaceC1975Y m7678b() {
        if (!f6948a) {
            return RunnableC1967U.f6946o;
        }
        AbstractC1951L0 abstractC1951L0M7740c = C1995f0.m7740c();
        return (AbstractC2606u.m10133c(abstractC1951L0M7740c) || !(abstractC1951L0M7740c instanceof InterfaceC1975Y)) ? RunnableC1967U.f6946o : (InterfaceC1975Y) abstractC1951L0M7740c;
    }
}
