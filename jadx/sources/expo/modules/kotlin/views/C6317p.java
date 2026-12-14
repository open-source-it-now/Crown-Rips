package expo.modules.kotlin.views;

import com.facebook.react.uimanager.InterfaceC4830W;
import expo.modules.kotlin.jni.fabric.NativeStatePropsGetter;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: expo.modules.kotlin.views.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6317p {

    /* JADX INFO: renamed from: a */
    private final WeakReference f23978a;

    /* JADX INFO: renamed from: b */
    private final NativeStatePropsGetter f23979b;

    /* JADX INFO: renamed from: c */
    private Function1 f23980c;

    /* JADX INFO: renamed from: d */
    private boolean f23981d;

    /* JADX INFO: renamed from: e */
    private final Runnable f23982e;

    public C6317p(AbstractC6310i expoView) {
        Intrinsics.checkNotNullParameter(expoView, "expoView");
        this.f23978a = new WeakReference(expoView);
        this.f23979b = new NativeStatePropsGetter();
        this.f23982e = new Runnable() { // from class: expo.modules.kotlin.views.o
            @Override // java.lang.Runnable
            public final void run() {
                C6317p.m26993c(this.f23977a);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    private final void m26992b() {
        InterfaceC4830W stateWrapper;
        Function1 function1 = this.f23980c;
        if (function1 == null) {
            return;
        }
        this.f23980c = null;
        AbstractC6310i abstractC6310i = (AbstractC6310i) this.f23978a.get();
        if (abstractC6310i == null || (stateWrapper = abstractC6310i.getStateWrapper()) == null) {
            return;
        }
        function1.invoke(stateWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m26993c(C6317p c6317p) {
        c6317p.f23981d = false;
        c6317p.m26992b();
    }
}
