package p492o3;

import com.facebook.C4335a;
import com.facebook.C4469n;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o3.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8406G {

    /* JADX INFO: renamed from: a */
    private final C4335a f31855a;

    /* JADX INFO: renamed from: b */
    private final C4469n f31856b;

    /* JADX INFO: renamed from: c */
    private final Set f31857c;

    /* JADX INFO: renamed from: d */
    private final Set f31858d;

    public C8406G(C4335a accessToken, C4469n c4469n, Set recentlyGrantedPermissions, Set recentlyDeniedPermissions) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(recentlyGrantedPermissions, "recentlyGrantedPermissions");
        Intrinsics.checkNotNullParameter(recentlyDeniedPermissions, "recentlyDeniedPermissions");
        this.f31855a = accessToken;
        this.f31856b = c4469n;
        this.f31857c = recentlyGrantedPermissions;
        this.f31858d = recentlyDeniedPermissions;
    }

    /* JADX INFO: renamed from: a */
    public final C4335a m36363a() {
        return this.f31855a;
    }

    /* JADX INFO: renamed from: b */
    public final Set m36364b() {
        return this.f31858d;
    }

    /* JADX INFO: renamed from: c */
    public final Set m36365c() {
        return this.f31857c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8406G)) {
            return false;
        }
        C8406G c8406g = (C8406G) obj;
        return Intrinsics.m34617b(this.f31855a, c8406g.f31855a) && Intrinsics.m34617b(this.f31856b, c8406g.f31856b) && Intrinsics.m34617b(this.f31857c, c8406g.f31857c) && Intrinsics.m34617b(this.f31858d, c8406g.f31858d);
    }

    public int hashCode() {
        int iHashCode = this.f31855a.hashCode() * 31;
        C4469n c4469n = this.f31856b;
        return ((((iHashCode + (c4469n == null ? 0 : c4469n.hashCode())) * 31) + this.f31857c.hashCode()) * 31) + this.f31858d.hashCode();
    }

    public String toString() {
        return "LoginResult(accessToken=" + this.f31855a + ", authenticationToken=" + this.f31856b + ", recentlyGrantedPermissions=" + this.f31857c + ", recentlyDeniedPermissions=" + this.f31858d + ')';
    }
}
