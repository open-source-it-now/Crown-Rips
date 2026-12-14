package p141L8;

import java.util.Collection;

/* JADX INFO: renamed from: L8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1387b extends InterfaceC1385a, InterfaceC1363D {

    /* JADX INFO: renamed from: L8.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        /* JADX INFO: renamed from: a */
        public boolean m5201a() {
            return this != FAKE_OVERRIDE;
        }
    }

    /* JADX INFO: renamed from: C0 */
    InterfaceC1387b mo2234C0(InterfaceC1409m interfaceC1409m, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, a aVar, boolean z10);

    @Override // p141L8.InterfaceC1385a, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: a */
    InterfaceC1387b mo2263a();

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: e */
    Collection mo2275e();

    /* JADX INFO: renamed from: i */
    a mo2280i();

    /* JADX INFO: renamed from: v0 */
    void mo2238v0(Collection collection);
}
