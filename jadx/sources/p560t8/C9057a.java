package p560t8;

import kotlin.random.AbstractC8048d;
import p021B8.C0191a;
import p549s8.C9000a;

/* JADX INFO: renamed from: t8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9057a extends C9000a {

    /* JADX INFO: renamed from: t8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f33923a = new a();

        /* JADX INFO: renamed from: b */
        public static final Integer f33924b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f33924b = num2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m38797c(int i10) {
        Integer num = a.f33924b;
        return num == null || num.intValue() >= i10;
    }

    @Override // p536r8.C8889a
    /* JADX INFO: renamed from: b */
    public AbstractC8048d mo38018b() {
        return m38797c(34) ? new C0191a() : super.mo38018b();
    }
}
