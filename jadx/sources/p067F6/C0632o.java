package p067F6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F6.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0632o {

    /* JADX INFO: renamed from: a */
    public static final a f2148a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final ExecutorService f2149b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: F6.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m2572c(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: b */
    public final void m2573b(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        f2149b.execute(new Runnable() { // from class: F6.n
            @Override // java.lang.Runnable
            public final void run() {
                C0632o.m2572c(block);
            }
        });
    }
}
