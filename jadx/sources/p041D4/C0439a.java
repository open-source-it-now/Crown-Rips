package p041D4;

import javax.inject.Provider;

/* JADX INFO: renamed from: D4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0439a implements Provider {

    /* JADX INFO: renamed from: c */
    private static final Object f1523c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile Provider f1524a;

    /* JADX INFO: renamed from: b */
    private volatile Object f1525b = f1523c;

    private C0439a(Provider provider) {
        this.f1524a = provider;
    }

    /* JADX INFO: renamed from: a */
    public static Provider m1701a(Provider provider) {
        AbstractC0442d.m1705b(provider);
        return provider instanceof C0439a ? provider : new C0439a(provider);
    }

    /* JADX INFO: renamed from: b */
    public static Object m1702b(Object obj, Object obj2) {
        if (obj == f1523c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj;
        Object obj2 = this.f1525b;
        Object obj3 = f1523c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f1525b;
                if (obj == obj3) {
                    obj = this.f1524a.get();
                    this.f1525b = m1702b(this.f1525b, obj);
                    this.f1524a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
