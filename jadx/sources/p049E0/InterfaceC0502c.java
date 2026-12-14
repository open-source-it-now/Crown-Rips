package p049E0;

import android.app.Activity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0502c {

    /* JADX INFO: renamed from: a */
    public static final a f1636a = a.f1637a;

    /* JADX INFO: renamed from: E0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f1637a = new a();

        /* JADX INFO: renamed from: b */
        private static Function1 f1638b = new Function1() { // from class: E0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InterfaceC0502c.a.m2032b((InterfaceC0502c) obj);
            }
        };

        /* JADX INFO: renamed from: c */
        private static final C0503d f1639c = new C0503d(null, 1, null);

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final InterfaceC0502c m2032b(InterfaceC0502c it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC0502c m2033c() {
            return (InterfaceC0502c) f1638b.invoke(f1639c);
        }
    }

    /* JADX INFO: renamed from: a */
    C0500a mo2030a(Activity activity);
}
