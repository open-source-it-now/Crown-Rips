package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7669B {

    /* JADX INFO: renamed from: a */
    private static final b f29825a = new b();

    /* JADX INFO: renamed from: io.sentry.util.B$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends ThreadLocal {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7709z initialValue() {
            return new C7709z();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7709z m33335a() {
        return (C7709z) f29825a.get();
    }
}
