package p288Y;

import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2895f {

    /* JADX INFO: renamed from: Y.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f10381a;

        public a(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f10381a = name;
        }

        /* JADX INFO: renamed from: a */
        public final String m11328a() {
            return this.f10381a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Intrinsics.m34617b(this.f10381a, ((a) obj).f10381a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10381a.hashCode();
        }

        public String toString() {
            return this.f10381a;
        }
    }

    /* JADX INFO: renamed from: Y.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
    }

    /* JADX INFO: renamed from: a */
    public abstract Map mo11312a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo11313b(a aVar);

    /* JADX INFO: renamed from: c */
    public abstract Object mo11314c(a aVar);

    /* JADX INFO: renamed from: d */
    public final C2892c m11326d() {
        return new C2892c(AbstractC7944L.m34346v(mo11312a()), false);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC2895f m11327e() {
        return new C2892c(AbstractC7944L.m34346v(mo11312a()), true);
    }
}
