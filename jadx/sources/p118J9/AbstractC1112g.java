package p118J9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1112g {

    /* JADX INFO: renamed from: a */
    private final boolean f3569a;

    /* JADX INFO: renamed from: J9.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1112g {

        /* JADX INFO: renamed from: b */
        public static final a f3570b = new a();

        private a() {
            super(false, null);
        }
    }

    /* JADX INFO: renamed from: J9.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1112g {

        /* JADX INFO: renamed from: b */
        private final String f3571b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String error) {
            super(false, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.f3571b = error;
        }
    }

    /* JADX INFO: renamed from: J9.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC1112g {

        /* JADX INFO: renamed from: b */
        public static final c f3572b = new c();

        private c() {
            super(true, null);
        }
    }

    public /* synthetic */ AbstractC1112g(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4225a() {
        return this.f3569a;
    }

    private AbstractC1112g(boolean z10) {
        this.f3569a = z10;
    }
}
