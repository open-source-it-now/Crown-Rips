package kotlin.ranges;

import kotlin.collections.AbstractC7942J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p033C8.C0334c;
import p536r8.AbstractC8891c;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.ranges.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8054d implements Iterable, InterfaceC9409a {

    /* JADX INFO: renamed from: d */
    public static final a f30772d = new a(null);

    /* JADX INFO: renamed from: a */
    private final long f30773a;

    /* JADX INFO: renamed from: b */
    private final long f30774b;

    /* JADX INFO: renamed from: c */
    private final long f30775c;

    /* JADX INFO: renamed from: kotlin.ranges.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C8054d m34703a(long j10, long j11, long j12) {
            return new C8054d(j10, j11, j12);
        }

        private a() {
        }
    }

    public C8054d(long j10, long j11, long j12) {
        if (j12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j12 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f30773a = j10;
        this.f30774b = AbstractC8891c.m38022d(j10, j11, j12);
        this.f30775c = j12;
    }

    /* JADX INFO: renamed from: a */
    public final long m34699a() {
        return this.f30773a;
    }

    /* JADX INFO: renamed from: d */
    public final long m34700d() {
        return this.f30774b;
    }

    /* JADX INFO: renamed from: e */
    public final long m34701e() {
        return this.f30775c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8054d)) {
            return false;
        }
        if (isEmpty() && ((C8054d) obj).isEmpty()) {
            return true;
        }
        C8054d c8054d = (C8054d) obj;
        return this.f30773a == c8054d.f30773a && this.f30774b == c8054d.f30774b && this.f30775c == c8054d.f30775c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC7942J iterator() {
        return new C0334c(this.f30773a, this.f30774b, this.f30775c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = 31;
        long j11 = this.f30773a;
        long j12 = this.f30774b;
        long j13 = j10 * (((j11 ^ (j11 >>> 32)) * j10) + (j12 ^ (j12 >>> 32)));
        long j14 = this.f30775c;
        return (int) (j13 + (j14 ^ (j14 >>> 32)));
    }

    public boolean isEmpty() {
        long j10 = this.f30775c;
        long j11 = this.f30773a;
        long j12 = this.f30774b;
        if (j10 > 0) {
            return j11 > j12;
        }
        return j11 < j12;
    }

    public String toString() {
        StringBuilder sb2;
        long j10;
        if (this.f30775c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f30773a);
            sb2.append("..");
            sb2.append(this.f30774b);
            sb2.append(" step ");
            j10 = this.f30775c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f30773a);
            sb2.append(" downTo ");
            sb2.append(this.f30774b);
            sb2.append(" step ");
            j10 = -this.f30775c;
        }
        sb2.append(j10);
        return sb2.toString();
    }
}
