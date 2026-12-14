package androidx.work;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: androidx.work.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3925d {

    /* JADX INFO: renamed from: a */
    private final Set f16072a = new HashSet();

    /* JADX INFO: renamed from: androidx.work.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Uri f16073a;

        /* JADX INFO: renamed from: b */
        private final boolean f16074b;

        a(Uri uri, boolean z10) {
            this.f16073a = uri;
            this.f16074b = z10;
        }

        /* JADX INFO: renamed from: a */
        public Uri m17831a() {
            return this.f16073a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m17832b() {
            return this.f16074b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f16074b == aVar.f16074b && this.f16073a.equals(aVar.f16073a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f16073a.hashCode() * 31) + (this.f16074b ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17828a(Uri uri, boolean z10) {
        this.f16072a.add(new a(uri, z10));
    }

    /* JADX INFO: renamed from: b */
    public Set m17829b() {
        return this.f16072a;
    }

    /* JADX INFO: renamed from: c */
    public int m17830c() {
        return this.f16072a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3925d.class != obj.getClass()) {
            return false;
        }
        return this.f16072a.equals(((C3925d) obj).f16072a);
    }

    public int hashCode() {
        return this.f16072a.hashCode();
    }
}
