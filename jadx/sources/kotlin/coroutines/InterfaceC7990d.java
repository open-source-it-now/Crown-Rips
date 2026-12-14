package kotlin.coroutines;

import kotlin.jvm.internal.Intrinsics;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: kotlin.coroutines.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7990d extends CoroutineContext.Element {

    /* JADX INFO: renamed from: m */
    public static final b f30707m = b.f30708a;

    /* JADX INFO: renamed from: kotlin.coroutines.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static CoroutineContext.Element m34577a(InterfaceC7990d interfaceC7990d, CoroutineContext.InterfaceC7986b key) {
            CoroutineContext.Element elementM34569b;
            Intrinsics.checkNotNullParameter(key, "key");
            if (!(key instanceof AbstractC7988b)) {
                if (InterfaceC7990d.f30707m != key) {
                    return null;
                }
                Intrinsics.m34620e(interfaceC7990d, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return interfaceC7990d;
            }
            AbstractC7988b abstractC7988b = (AbstractC7988b) key;
            if (!abstractC7988b.m34568a(interfaceC7990d.getKey()) || (elementM34569b = abstractC7988b.m34569b(interfaceC7990d)) == null) {
                return null;
            }
            return elementM34569b;
        }

        /* JADX INFO: renamed from: b */
        public static CoroutineContext m34578b(InterfaceC7990d interfaceC7990d, CoroutineContext.InterfaceC7986b key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (!(key instanceof AbstractC7988b)) {
                return InterfaceC7990d.f30707m == key ? C7991e.f30709a : interfaceC7990d;
            }
            AbstractC7988b abstractC7988b = (AbstractC7988b) key;
            return (!abstractC7988b.m34568a(interfaceC7990d.getKey()) || abstractC7988b.m34569b(interfaceC7990d) == null) ? interfaceC7990d : C7991e.f30709a;
        }
    }

    /* JADX INFO: renamed from: kotlin.coroutines.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements CoroutineContext.InterfaceC7986b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ b f30708a = new b();

        private b() {
        }
    }

    /* JADX INFO: renamed from: h */
    void mo7643h(InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: v */
    InterfaceC8486c mo7644v(InterfaceC8486c interfaceC8486c);
}
