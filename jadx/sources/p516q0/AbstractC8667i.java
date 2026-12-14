package p516q0;

import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: q0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8667i extends AbstractC8682x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8667i(AbstractC8675q database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    /* JADX INFO: renamed from: i */
    protected abstract void mo6491i(InterfaceC9097k interfaceC9097k, Object obj);

    /* JADX INFO: renamed from: j */
    public final void m37288j(Object obj) {
        InterfaceC9097k interfaceC9097kM37368b = m37368b();
        try {
            mo6491i(interfaceC9097kM37368b, obj);
            interfaceC9097kM37368b.mo37274B1();
        } finally {
            m37370h(interfaceC9097kM37368b);
        }
    }

    /* JADX INFO: renamed from: k */
    public final long m37289k(Object obj) {
        InterfaceC9097k interfaceC9097kM37368b = m37368b();
        try {
            mo6491i(interfaceC9097kM37368b, obj);
            return interfaceC9097kM37368b.mo37274B1();
        } finally {
            m37370h(interfaceC9097kM37368b);
        }
    }
}
