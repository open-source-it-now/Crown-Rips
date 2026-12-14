package p024C;

import android.graphics.BlendMode;
import android.graphics.Paint;

/* JADX INFO: renamed from: C.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0227f {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f890a = new ThreadLocal();

    /* JADX INFO: renamed from: C.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static boolean m896a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    /* JADX INFO: renamed from: C.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static void m897a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m894a(Paint paint, String str) {
        return a.m896a(paint, str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m895b(Paint paint, EnumC0222a enumC0222a) {
        b.m897a(paint, enumC0222a != null ? AbstractC0224c.m876a(enumC0222a) : null);
        return true;
    }
}
