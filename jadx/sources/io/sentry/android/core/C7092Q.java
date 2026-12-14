package io.sentry.android.core;

import io.sentry.C7725w3;
import io.sentry.InterfaceC6975M;
import io.sentry.transport.InterfaceC7653q;

/* JADX INFO: renamed from: io.sentry.android.core.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7092Q implements InterfaceC7653q {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f27994a;

    /* JADX INFO: renamed from: io.sentry.android.core.Q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f27995a;

        static {
            int[] iArr = new int[InterfaceC6975M.a.values().length];
            f27995a = iArr;
            try {
                iArr[InterfaceC6975M.a.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27995a[InterfaceC6975M.a.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27995a[InterfaceC6975M.a.NO_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    C7092Q(C7725w3 c7725w3) {
        this.f27994a = c7725w3;
    }

    /* JADX INFO: renamed from: a */
    boolean m31007a(InterfaceC6975M.a aVar) {
        int i10 = a.f27995a[aVar.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }

    @Override // io.sentry.transport.InterfaceC7653q
    public boolean isConnected() {
        return m31007a(this.f27994a.getConnectionStatusProvider().mo30469O0());
    }
}
