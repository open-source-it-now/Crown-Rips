package p139L6;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1340h {

    /* JADX INFO: renamed from: L6.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1340h {

        /* JADX INFO: renamed from: a */
        public static final a f4371a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: L6.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1340h {

        /* JADX INFO: renamed from: a */
        private final List f4372a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List paths) {
            super(null);
            Intrinsics.checkNotNullParameter(paths, "paths");
            this.f4372a = paths;
        }

        /* JADX INFO: renamed from: a */
        public final List m4953a() {
            return this.f4372a;
        }
    }

    public /* synthetic */ AbstractC1340h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC1340h() {
    }
}
