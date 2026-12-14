package p465m0;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* JADX INFO: renamed from: m0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8246b {

    /* JADX INFO: renamed from: a */
    public static final C8246b f31210a = new C8246b();

    /* JADX INFO: renamed from: m0.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f31211a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final int m35303a() {
            return SdkExtensions.getExtensionVersion(31);
        }
    }

    /* JADX INFO: renamed from: m0.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f31212a = new b();

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public final int m35304a() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    private C8246b() {
    }

    /* JADX INFO: renamed from: a */
    public final int m35301a() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.f31212a.m35304a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m35302b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 31 || i10 == 32) {
            return a.f31211a.m35303a();
        }
        return 0;
    }
}
