package p240U;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2418J implements CoroutineContext.Element {

    /* JADX INFO: renamed from: c */
    public static final a f8305c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final String f8306d = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* JADX INFO: renamed from: a */
    private final C2418J f8307a;

    /* JADX INFO: renamed from: b */
    private final C2430k f8308b;

    /* JADX INFO: renamed from: U.J$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: U.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9534a implements CoroutineContext.InterfaceC7986b {

            /* JADX INFO: renamed from: a */
            public static final C9534a f8309a = new C9534a();

            private C9534a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2418J(C2418J c2418j, C2430k instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.f8307a = c2418j;
        this.f8308b = instance;
    }

    /* JADX INFO: renamed from: a */
    public final void m9373a(InterfaceC2428i candidate) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        if (this.f8308b == candidate) {
            throw new IllegalStateException(f8306d.toString());
        }
        C2418J c2418j = this.f8307a;
        if (c2418j != null) {
            c2418j.m9373a(candidate);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return CoroutineContext.Element.C7984a.m34561a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return CoroutineContext.Element.C7984a.m34562b(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.InterfaceC7986b getKey() {
        return a.C9534a.f8309a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return CoroutineContext.Element.C7984a.m34563c(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.C7984a.m34564d(this, coroutineContext);
    }
}
