package p190P9;

import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.coroutines.AbstractC7988b;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: P9.s0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2024s0 extends AbstractC1948K implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: c */
    public static final a f7019c = new a(null);

    /* JADX INFO: renamed from: P9.s0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC7988b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final AbstractC2024s0 m7842d(CoroutineContext.Element element) {
            if (element instanceof AbstractC2024s0) {
                return (AbstractC2024s0) element;
            }
            return null;
        }

        private a() {
            super(AbstractC1948K.f6927b, new Function1() { // from class: P9.r0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC2024s0.a.m7842d((CoroutineContext.Element) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: k1 */
    public abstract Executor mo7840k1();
}
