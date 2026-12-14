package p214R9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2213k {

    /* JADX INFO: renamed from: a */
    public static final b f7447a = new b(null);

    /* JADX INFO: renamed from: b */
    private static final c f7448b = new c();

    /* JADX INFO: renamed from: R9.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends c {

        /* JADX INFO: renamed from: a */
        public final Throwable f7449a;

        public a(Throwable th) {
            this.f7449a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.m34617b(this.f7449a, ((a) obj).f7449a);
        }

        public int hashCode() {
            Throwable th = this.f7449a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // p214R9.AbstractC2213k.c
        public String toString() {
            return "Closed(" + this.f7449a + ')';
        }
    }

    /* JADX INFO: renamed from: R9.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Object m8511a(Throwable th) {
            return AbstractC2213k.m8506b(new a(th));
        }

        /* JADX INFO: renamed from: b */
        public final Object m8512b() {
            return AbstractC2213k.m8506b(AbstractC2213k.f7448b);
        }

        /* JADX INFO: renamed from: c */
        public final Object m8513c(Object obj) {
            return AbstractC2213k.m8506b(obj);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: R9.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Throwable m8507c(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f7449a;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m8508d(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m8509e(Object obj) {
        return obj instanceof a;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m8510f(Object obj) {
        return !(obj instanceof c);
    }

    /* JADX INFO: renamed from: b */
    public static Object m8506b(Object obj) {
        return obj;
    }
}
