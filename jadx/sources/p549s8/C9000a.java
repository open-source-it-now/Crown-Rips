package p549s8;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import p536r8.C8889a;

/* JADX INFO: renamed from: s8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9000a extends C8889a {

    /* JADX INFO: renamed from: s8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f33777a = new a();

        /* JADX INFO: renamed from: b */
        public static final Integer f33778b;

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
            f33778b = num2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m38580c(int i10) {
        Integer num = a.f33778b;
        return num == null || num.intValue() >= i10;
    }

    @Override // p536r8.C8889a
    /* JADX INFO: renamed from: a */
    public void mo38017a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (m38580c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.mo38017a(cause, exception);
        }
    }
}
