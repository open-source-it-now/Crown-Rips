package p190P9;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2011m extends InterfaceC1959P0 {

    /* JADX INFO: renamed from: P9.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC2011m {

        /* JADX INFO: renamed from: a */
        private final Function1 f6999a;

        public a(Function1 function1) {
            this.f6999a = function1;
        }

        @Override // p190P9.InterfaceC2011m
        /* JADX INFO: renamed from: a */
        public void mo7728a(Throwable th) {
            this.f6999a.invoke(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + AbstractC1965T.m7664a(this.f6999a) + '@' + AbstractC1965T.m7665b(this) + ']';
        }
    }

    /* JADX INFO: renamed from: a */
    void mo7728a(Throwable th);
}
