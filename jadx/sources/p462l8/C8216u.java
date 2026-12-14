package p462l8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: l8.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8216u implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final a f31152b = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f31153a;

    /* JADX INFO: renamed from: l8.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ C8216u(int i10) {
        this.f31153a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C8216u m35254a(int i10) {
        return new C8216u(i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m35256c(int i10, Object obj) {
        return (obj instanceof C8216u) && i10 == ((C8216u) obj).m35259f();
    }

    /* JADX INFO: renamed from: d */
    public static int m35257d(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: e */
    public static String m35258e(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return AbstractC8195A.m35219a(m35259f(), ((C8216u) obj).m35259f());
    }

    public boolean equals(Object obj) {
        return m35256c(this.f31153a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int m35259f() {
        return this.f31153a;
    }

    public int hashCode() {
        return m35257d(this.f31153a);
    }

    public String toString() {
        return m35258e(this.f31153a);
    }

    /* JADX INFO: renamed from: b */
    public static int m35255b(int i10) {
        return i10;
    }
}
