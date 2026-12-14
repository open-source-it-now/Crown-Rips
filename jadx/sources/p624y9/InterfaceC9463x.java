package p624y9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p386f9.C6523r;

/* JADX INFO: renamed from: y9.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9463x {

    /* JADX INFO: renamed from: y9.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC9463x {

        /* JADX INFO: renamed from: a */
        public static final a f35427a = new a();

        private a() {
        }

        @Override // p624y9.InterfaceC9463x
        /* JADX INFO: renamed from: a */
        public AbstractC0367S mo25764a(C6523r proto, String flexibleId, AbstractC0382d0 lowerBound, AbstractC0382d0 upperBound) {
            Intrinsics.checkNotNullParameter(proto, "proto");
            Intrinsics.checkNotNullParameter(flexibleId, "flexibleId");
            Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
            Intrinsics.checkNotNullParameter(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    /* JADX INFO: renamed from: a */
    AbstractC0367S mo25764a(C6523r c6523r, String str, AbstractC0382d0 abstractC0382d0, AbstractC0382d0 abstractC0382d1);
}
