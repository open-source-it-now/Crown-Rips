package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: kotlin.ranges.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8055e extends C8054d {

    /* JADX INFO: renamed from: e */
    public static final a f30776e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C8055e f30777f = new C8055e(1, 0);

    /* JADX INFO: renamed from: kotlin.ranges.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C8055e m34705a() {
            return C8055e.f30777f;
        }

        private a() {
        }
    }

    public C8055e(long j10, long j11) {
        super(j10, j11, 1L);
    }

    @Override // kotlin.ranges.C8054d
    public boolean equals(Object obj) {
        if (!(obj instanceof C8055e)) {
            return false;
        }
        if (isEmpty() && ((C8055e) obj).isEmpty()) {
            return true;
        }
        C8055e c8055e = (C8055e) obj;
        return m34699a() == c8055e.m34699a() && m34700d() == c8055e.m34700d();
    }

    @Override // kotlin.ranges.C8054d
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (m34699a() ^ (m34699a() >>> 32))) + (m34700d() ^ (m34700d() >>> 32)));
    }

    @Override // kotlin.ranges.C8054d
    public boolean isEmpty() {
        return m34699a() > m34700d();
    }

    @Override // kotlin.ranges.C8054d
    public String toString() {
        return m34699a() + ".." + m34700d();
    }
}
