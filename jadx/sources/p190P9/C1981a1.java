package p190P9;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: P9.a1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1981a1 extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient InterfaceC1931B0 f6954a;

    public C1981a1(String str, InterfaceC1931B0 interfaceC1931B0) {
        super(str);
        this.f6954a = interfaceC1931B0;
    }

    public C1981a1(String str) {
        this(str, null);
    }
}
