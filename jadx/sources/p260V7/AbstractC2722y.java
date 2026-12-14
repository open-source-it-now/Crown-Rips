package p260V7;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p284X7.InterfaceC2861q;

/* JADX INFO: renamed from: V7.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2722y {

    /* JADX INFO: renamed from: V7.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC2722y {

        /* JADX INFO: renamed from: a */
        private final AbstractC2720w f9725a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC2720w updateDirective) {
            super(null);
            Intrinsics.checkNotNullParameter(updateDirective, "updateDirective");
            this.f9725a = updateDirective;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC2720w m10601a() {
            return this.f9725a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m34617b(this.f9725a, ((a) obj).f9725a);
        }

        public int hashCode() {
            return this.f9725a.hashCode();
        }

        public String toString() {
            return "DirectiveUpdateResponsePart(updateDirective=" + this.f9725a + ")";
        }
    }

    /* JADX INFO: renamed from: V7.y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC2722y {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2861q f9726a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2861q update) {
            super(null);
            Intrinsics.checkNotNullParameter(update, "update");
            this.f9726a = update;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2861q m10602a() {
            return this.f9726a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m34617b(this.f9726a, ((b) obj).f9726a);
        }

        public int hashCode() {
            return this.f9726a.hashCode();
        }

        public String toString() {
            return "ManifestUpdateResponsePart(update=" + this.f9726a + ")";
        }
    }

    public /* synthetic */ AbstractC2722y(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC2722y() {
    }
}
