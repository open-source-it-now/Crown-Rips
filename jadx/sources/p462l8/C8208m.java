package p462l8;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8208m implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final a f31136b = new a(null);

    /* JADX INFO: renamed from: a */
    private final Object f31137a;

    /* JADX INFO: renamed from: l8.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: l8.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: a */
        public final Throwable f31138a;

        public b(Throwable exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.f31138a = exception;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && Intrinsics.m34617b(this.f31138a, ((b) obj).f31138a);
        }

        public int hashCode() {
            return this.f31138a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f31138a + ')';
        }
    }

    private /* synthetic */ C8208m(Object obj) {
        this.f31137a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C8208m m35232a(Object obj) {
        return new C8208m(obj);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m35234c(Object obj, Object obj2) {
        return (obj2 instanceof C8208m) && Intrinsics.m34617b(obj, ((C8208m) obj2).m35240i());
    }

    /* JADX INFO: renamed from: d */
    public static final Throwable m35235d(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f31138a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static int m35236e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m35237f(Object obj) {
        return obj instanceof b;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m35238g(Object obj) {
        return !(obj instanceof b);
    }

    /* JADX INFO: renamed from: h */
    public static String m35239h(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m35234c(this.f31137a, obj);
    }

    public int hashCode() {
        return m35236e(this.f31137a);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object m35240i() {
        return this.f31137a;
    }

    public String toString() {
        return m35239h(this.f31137a);
    }

    /* JADX INFO: renamed from: b */
    public static Object m35233b(Object obj) {
        return obj;
    }
}
