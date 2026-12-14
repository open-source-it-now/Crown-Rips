package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3267b;
import java.util.Collections;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3628m {

    /* JADX INFO: renamed from: b */
    private static volatile C3628m f14280b;

    /* JADX INFO: renamed from: c */
    static final C3628m f14281c = new C3628m(true);

    /* JADX INFO: renamed from: a */
    private final Map f14282a = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final Object f14283a;

        /* JADX INFO: renamed from: b */
        private final int f14284b;

        a(Object obj, int i10) {
            this.f14283a = obj;
            this.f14284b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f14283a == aVar.f14283a && this.f14284b == aVar.f14284b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f14283a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f14284b;
        }
    }

    C3628m(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    public static C3628m m15500b() {
        C3628m c3628mM15497a;
        if (C3598U.f14121d) {
            return f14281c;
        }
        C3628m c3628m = f14280b;
        if (c3628m != null) {
            return c3628m;
        }
        synchronized (C3628m.class) {
            try {
                c3628mM15497a = f14280b;
                if (c3628mM15497a == null) {
                    c3628mM15497a = AbstractC3626l.m15497a();
                    f14280b = c3628mM15497a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3628mM15497a;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3635t.c m15501a(InterfaceC3588J interfaceC3588J, int i10) {
        AbstractC3267b.m12643a(this.f14282a.get(new a(interfaceC3588J, i10)));
        return null;
    }
}
