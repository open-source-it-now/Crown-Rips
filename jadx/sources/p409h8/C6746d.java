package p409h8;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C6746d extends AbstractC6743a {

    /* JADX INFO: renamed from: a */
    private final a f26731a;

    /* JADX INFO: renamed from: h8.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends ClassValue {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function1 f26732a;

        a(Function1 function1) {
            this.f26732a = function1;
        }

        @Override // java.lang.ClassValue
        protected Object computeValue(Class type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return this.f26732a.invoke(type);
        }
    }

    public C6746d(Function1 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f26731a = new a(compute);
    }

    @Override // p409h8.AbstractC6743a
    /* JADX INFO: renamed from: a */
    public Object mo29587a(Class key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f26731a.get(key);
    }
}
