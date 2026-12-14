package p240U;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC2033x;

/* JADX INFO: renamed from: U.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2442w {

    /* JADX INFO: renamed from: U.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC2442w {

        /* JADX INFO: renamed from: a */
        private final Function2 f8525a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC2033x f8526b;

        /* JADX INFO: renamed from: c */
        private final AbstractC2412D f8527c;

        /* JADX INFO: renamed from: d */
        private final CoroutineContext f8528d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function2 transform, InterfaceC2033x ack, AbstractC2412D abstractC2412D, CoroutineContext callerContext) {
            super(null);
            Intrinsics.checkNotNullParameter(transform, "transform");
            Intrinsics.checkNotNullParameter(ack, "ack");
            Intrinsics.checkNotNullParameter(callerContext, "callerContext");
            this.f8525a = transform;
            this.f8526b = ack;
            this.f8527c = abstractC2412D;
            this.f8528d = callerContext;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2033x m9464a() {
            return this.f8526b;
        }

        /* JADX INFO: renamed from: b */
        public final CoroutineContext m9465b() {
            return this.f8528d;
        }

        /* JADX INFO: renamed from: c */
        public AbstractC2412D m9466c() {
            return this.f8527c;
        }

        /* JADX INFO: renamed from: d */
        public final Function2 m9467d() {
            return this.f8525a;
        }
    }

    public /* synthetic */ AbstractC2442w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC2442w() {
    }
}
