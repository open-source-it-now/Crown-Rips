package p201Q8;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1402i0;
import p213R8.AbstractC2197u;
import p322a9.InterfaceC3239a;
import p322a9.InterfaceC3240b;
import p336b9.InterfaceC4024l;

/* JADX INFO: renamed from: Q8.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2091l implements InterfaceC3240b {

    /* JADX INFO: renamed from: a */
    public static final C2091l f7223a = new C2091l();

    /* JADX INFO: renamed from: Q8.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC3239a {

        /* JADX INFO: renamed from: b */
        private final AbstractC2197u f7224b;

        public a(AbstractC2197u javaElement) {
            Intrinsics.checkNotNullParameter(javaElement, "javaElement");
            this.f7224b = javaElement;
        }

        @Override // p141L8.InterfaceC1400h0
        /* JADX INFO: renamed from: a */
        public InterfaceC1402i0 mo5219a() {
            InterfaceC1402i0 NO_SOURCE_FILE = InterfaceC1402i0.f4612a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @Override // p322a9.InterfaceC3239a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public AbstractC2197u mo8100b() {
            return this.f7224b;
        }

        public String toString() {
            return a.class.getName() + ": " + mo8100b();
        }
    }

    private C2091l() {
    }

    @Override // p322a9.InterfaceC3240b
    /* JADX INFO: renamed from: a */
    public InterfaceC3239a mo8099a(InterfaceC4024l javaElement) {
        Intrinsics.checkNotNullParameter(javaElement, "javaElement");
        return new a((AbstractC2197u) javaElement);
    }
}
