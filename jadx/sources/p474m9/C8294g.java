package p474m9;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: m9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8294g {

    /* JADX INFO: renamed from: b */
    private static final C8294g f31400b = new C8294g(true);

    /* JADX INFO: renamed from: a */
    private final Map f31401a;

    /* JADX INFO: renamed from: m9.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final Object f31402a;

        /* JADX INFO: renamed from: b */
        private final int f31403b;

        a(Object obj, int i10) {
            this.f31402a = obj;
            this.f31403b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f31402a == aVar.f31402a && this.f31403b == aVar.f31403b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f31402a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f31403b;
        }
    }

    C8294g() {
        this.f31401a = new HashMap();
    }

    /* JADX INFO: renamed from: c */
    public static C8294g m35658c() {
        return f31400b;
    }

    /* JADX INFO: renamed from: d */
    public static C8294g m35659d() {
        return new C8294g();
    }

    /* JADX INFO: renamed from: a */
    public final void m35660a(AbstractC8296i.f fVar) {
        this.f31401a.put(new a(fVar.m35720b(), fVar.m35722d()), fVar);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC8296i.f m35661b(InterfaceC8303p interfaceC8303p, int i10) {
        return (AbstractC8296i.f) this.f31401a.get(new a(interfaceC8303p, i10));
    }

    private C8294g(boolean z10) {
        this.f31401a = Collections.EMPTY_MAP;
    }
}
