package p217S0;

import java.util.Arrays;

/* JADX INFO: renamed from: S0.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2258U {

    /* JADX INFO: renamed from: a */
    private final Object f7700a;

    /* JADX INFO: renamed from: b */
    private final Throwable f7701b;

    public C2258U(Object obj) {
        this.f7700a = obj;
        this.f7701b = null;
    }

    /* JADX INFO: renamed from: a */
    public Throwable m8817a() {
        return this.f7701b;
    }

    /* JADX INFO: renamed from: b */
    public Object m8818b() {
        return this.f7700a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2258U)) {
            return false;
        }
        C2258U c2258u = (C2258U) obj;
        if (m8818b() != null && m8818b().equals(c2258u.m8818b())) {
            return true;
        }
        if (m8817a() == null || c2258u.m8817a() == null) {
            return false;
        }
        return m8817a().toString().equals(m8817a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m8818b(), m8817a()});
    }

    public C2258U(Throwable th) {
        this.f7701b = th;
        this.f7700a = null;
    }
}
