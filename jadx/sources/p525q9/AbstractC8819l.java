package p525q9;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p058E9.C0561i;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p141L8.InterfaceC1367H;

/* JADX INFO: renamed from: q9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8819l extends AbstractC8814g {

    /* JADX INFO: renamed from: b */
    public static final a f32990b = new a(null);

    /* JADX INFO: renamed from: q9.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC8819l m37712a(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new b(message);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: q9.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8819l {

        /* JADX INFO: renamed from: c */
        private final String f32991c;

        public b(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.f32991c = message;
        }

        @Override // p525q9.AbstractC8814g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C0561i mo37692a(InterfaceC1367H module) {
            Intrinsics.checkNotNullParameter(module, "module");
            return C0564l.m2302d(EnumC0563k.f1927o0, this.f32991c);
        }

        @Override // p525q9.AbstractC8814g
        public String toString() {
            return this.f32991c;
        }
    }

    public AbstractC8819l() {
        super(Unit.f30640a);
    }

    @Override // p525q9.AbstractC8814g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Unit mo37702b() {
        throw new UnsupportedOperationException();
    }
}
