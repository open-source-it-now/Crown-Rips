package p081G8;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0814h {

    /* JADX INFO: renamed from: G8.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m3230a(InterfaceC0814h interfaceC0814h, Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            if (AbstractC0816j.m3240a(interfaceC0814h) == args.length) {
                return;
            }
            throw new IllegalArgumentException("Callable expects " + AbstractC0816j.m3240a(interfaceC0814h) + " arguments, but " + args.length + " were provided.");
        }

        /* JADX INFO: renamed from: b */
        public static boolean m3231b(InterfaceC0814h interfaceC0814h) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    List mo3206a();

    /* JADX INFO: renamed from: b */
    Member mo3207b();

    /* JADX INFO: renamed from: c */
    boolean mo3208c();

    Object call(Object[] objArr);

    Type getReturnType();
}
