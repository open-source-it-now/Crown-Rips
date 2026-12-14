package p098I1;

/* JADX INFO: renamed from: I1.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0929p {
    /* JADX INFO: renamed from: a */
    public static RuntimeException m3514a(Throwable th) throws Throwable {
        m3516c((Throwable) AbstractC0924k.m3502g(th));
        throw new RuntimeException(th);
    }

    /* JADX INFO: renamed from: b */
    public static void m3515b(Throwable th, Class cls) throws Throwable {
        if (th != null && cls.isInstance(th)) {
            throw ((Throwable) cls.cast(th));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3516c(Throwable th) throws Throwable {
        m3515b(th, Error.class);
        m3515b(th, RuntimeException.class);
    }
}
