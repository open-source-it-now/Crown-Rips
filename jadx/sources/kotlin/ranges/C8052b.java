package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.ranges.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8052b extends AbstractC8051a {

    /* JADX INFO: renamed from: e */
    public static final a f30766e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C8052b f30767f = new C8052b(1, 0);

    /* JADX INFO: renamed from: kotlin.ranges.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8052b(char c10, char c11) {
        super(c10, c11, 1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8052b)) {
            return false;
        }
        if (isEmpty() && ((C8052b) obj).isEmpty()) {
            return true;
        }
        C8052b c8052b = (C8052b) obj;
        return m34691a() == c8052b.m34691a() && m34692d() == c8052b.m34692d();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m34691a() * 31) + m34692d();
    }

    public boolean isEmpty() {
        return Intrinsics.m34621f(m34691a(), m34692d()) > 0;
    }

    public String toString() {
        return m34691a() + ".." + m34692d();
    }
}
