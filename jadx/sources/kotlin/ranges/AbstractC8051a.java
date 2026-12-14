package kotlin.ranges;

import kotlin.collections.AbstractC7974q;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p033C8.C0332a;
import p536r8.AbstractC8891c;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.ranges.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8051a implements Iterable, InterfaceC9409a {

    /* JADX INFO: renamed from: d */
    public static final a f30762d = new a(null);

    /* JADX INFO: renamed from: a */
    private final char f30763a;

    /* JADX INFO: renamed from: b */
    private final char f30764b;

    /* JADX INFO: renamed from: c */
    private final int f30765c;

    /* JADX INFO: renamed from: kotlin.ranges.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC8051a(char c10, char c11, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f30763a = c10;
        this.f30764b = (char) AbstractC8891c.m38021c(c10, c11, i10);
        this.f30765c = i10;
    }

    /* JADX INFO: renamed from: a */
    public final char m34691a() {
        return this.f30763a;
    }

    /* JADX INFO: renamed from: d */
    public final char m34692d() {
        return this.f30764b;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC7974q iterator() {
        return new C0332a(this.f30763a, this.f30764b, this.f30765c);
    }
}
