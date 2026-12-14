package p462l8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8219x implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final a f31157b = new a(null);

    /* JADX INFO: renamed from: a */
    private final short f31158a;

    /* JADX INFO: renamed from: l8.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ C8219x(short s10) {
        this.f31158a = s10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C8219x m35266a(short s10) {
        return new C8219x(s10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m35268c(short s10, Object obj) {
        return (obj instanceof C8219x) && s10 == ((C8219x) obj).m35271f();
    }

    /* JADX INFO: renamed from: d */
    public static int m35269d(short s10) {
        return Short.hashCode(s10);
    }

    /* JADX INFO: renamed from: e */
    public static String m35270e(short s10) {
        return String.valueOf(s10 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.m34621f(m35271f() & 65535, ((C8219x) obj).m35271f() & 65535);
    }

    public boolean equals(Object obj) {
        return m35268c(this.f31158a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ short m35271f() {
        return this.f31158a;
    }

    public int hashCode() {
        return m35269d(this.f31158a);
    }

    public String toString() {
        return m35270e(this.f31158a);
    }

    /* JADX INFO: renamed from: b */
    public static short m35267b(short s10) {
        return s10;
    }
}
