package p462l8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8215t implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final a f31150b = new a(null);

    /* JADX INFO: renamed from: a */
    private final byte f31151a;

    /* JADX INFO: renamed from: l8.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ C8215t(byte b10) {
        this.f31151a = b10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C8215t m35248a(byte b10) {
        return new C8215t(b10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m35250c(byte b10, Object obj) {
        return (obj instanceof C8215t) && b10 == ((C8215t) obj).m35253f();
    }

    /* JADX INFO: renamed from: d */
    public static int m35251d(byte b10) {
        return Byte.hashCode(b10);
    }

    /* JADX INFO: renamed from: e */
    public static String m35252e(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.m34621f(m35253f() & 255, ((C8215t) obj).m35253f() & 255);
    }

    public boolean equals(Object obj) {
        return m35250c(this.f31151a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ byte m35253f() {
        return this.f31151a;
    }

    public int hashCode() {
        return m35251d(this.f31151a);
    }

    public String toString() {
        return m35252e(this.f31151a);
    }

    /* JADX INFO: renamed from: b */
    public static byte m35249b(byte b10) {
        return b10;
    }
}
