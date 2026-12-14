package p007A6;

import java.util.Map;
import kotlin.collections.AbstractC7944L;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: A6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0029a {

    /* JADX INFO: renamed from: a */
    public static final C0029a f226a = new C0029a();

    /* JADX INFO: renamed from: b */
    private static final Map f227b = AbstractC7944L.m34336l(AbstractC8213r.m35247a("host.exp.exponent.experience.splashscreen.legacy.SplashScreenPackage", 11), AbstractC8213r.m35247a("expo.modules.updates.UpdatesPackage", 10));

    private C0029a() {
    }

    /* JADX INFO: renamed from: a */
    public final int m112a(String str) {
        Integer num;
        if (str == null || (num = (Integer) f227b.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
