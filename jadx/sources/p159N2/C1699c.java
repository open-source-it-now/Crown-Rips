package p159N2;

import com.facebook.imagepipeline.producers.C4424i0;
import com.facebook.imagepipeline.producers.InterfaceC4408a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p218S1.InterfaceC2295c;
import p231T2.InterfaceC2360d;

/* JADX INFO: renamed from: N2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1699c extends AbstractC1697a {

    /* JADX INFO: renamed from: j */
    public static final a f5582j = new a(null);

    /* JADX INFO: renamed from: N2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2295c m6574a(InterfaceC4408a0 producer, C4424i0 settableProducerContext, InterfaceC2360d listener) {
            Intrinsics.checkNotNullParameter(producer, "producer");
            Intrinsics.checkNotNullParameter(settableProducerContext, "settableProducerContext");
            Intrinsics.checkNotNullParameter(listener, "listener");
            return new C1699c(producer, settableProducerContext, listener, null);
        }

        private a() {
        }
    }

    public /* synthetic */ C1699c(InterfaceC4408a0 interfaceC4408a0, C4424i0 c4424i0, InterfaceC2360d interfaceC2360d, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC4408a0, c4424i0, interfaceC2360d);
    }

    private C1699c(InterfaceC4408a0 interfaceC4408a0, C4424i0 c4424i0, InterfaceC2360d interfaceC2360d) {
        super(interfaceC4408a0, c4424i0, interfaceC2360d);
    }
}
