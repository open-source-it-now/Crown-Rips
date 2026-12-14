package p462l8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: l8.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8217v implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final a f31154b = new a(null);

    /* JADX INFO: renamed from: a */
    private final long f31155a;

    /* JADX INFO: renamed from: l8.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ C8217v(long j10) {
        this.f31155a = j10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C8217v m35260a(long j10) {
        return new C8217v(j10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m35262c(long j10, Object obj) {
        return (obj instanceof C8217v) && j10 == ((C8217v) obj).m35265f();
    }

    /* JADX INFO: renamed from: d */
    public static int m35263d(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: e */
    public static String m35264e(long j10) {
        return AbstractC8195A.m35222d(j10, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return AbstractC8195A.m35220b(m35265f(), ((C8217v) obj).m35265f());
    }

    public boolean equals(Object obj) {
        return m35262c(this.f31155a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m35265f() {
        return this.f31155a;
    }

    public int hashCode() {
        return m35263d(this.f31155a);
    }

    public String toString() {
        return m35264e(this.f31155a);
    }

    /* JADX INFO: renamed from: b */
    public static long m35261b(long j10) {
        return j10;
    }
}
