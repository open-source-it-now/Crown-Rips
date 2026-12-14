package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C7966i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p144M.InterfaceC1450a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a */
    private final Runnable f11598a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1450a f11599b;

    /* JADX INFO: renamed from: c */
    private final C7966i f11600c;

    /* JADX INFO: renamed from: d */
    private AbstractC3303o f11601d;

    /* JADX INFO: renamed from: e */
    private OnBackInvokedCallback f11602e;

    /* JADX INFO: renamed from: f */
    private OnBackInvokedDispatcher f11603f;

    /* JADX INFO: renamed from: g */
    private boolean f11604g;

    /* JADX INFO: renamed from: h */
    private boolean f11605h;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m34231d2 = {"Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;", "Landroidx/lifecycle/i;", "Landroidx/activity/c;", "Landroidx/lifecycle/f;", "lifecycle", "Landroidx/activity/o;", "onBackPressedCallback", "<init>", "(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/f;Landroidx/activity/o;)V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/f$a;", "event", "", "a", "(Landroidx/lifecycle/m;Landroidx/lifecycle/f$a;)V", "cancel", "()V", "Landroidx/lifecycle/f;", "b", "Landroidx/activity/o;", "c", "Landroidx/activity/c;", "currentCancellable", "activity_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
    private final class LifecycleOnBackPressedCancellable implements InterfaceC3748i, InterfaceC3291c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final AbstractC3745f lifecycle;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final AbstractC3303o onBackPressedCallback;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private InterfaceC3291c currentCancellable;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ OnBackPressedDispatcher f11609d;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, AbstractC3745f lifecycle, AbstractC3303o onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f11609d = onBackPressedDispatcher;
            this.lifecycle = lifecycle;
            this.onBackPressedCallback = onBackPressedCallback;
            lifecycle.mo16258a(this);
        }

        @Override // androidx.lifecycle.InterfaceC3748i
        /* JADX INFO: renamed from: a */
        public void mo6378a(InterfaceC3752m source, AbstractC3745f.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == AbstractC3745f.a.ON_START) {
                this.currentCancellable = this.f11609d.m12668i(this.onBackPressedCallback);
                return;
            }
            if (event != AbstractC3745f.a.ON_STOP) {
                if (event == AbstractC3745f.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC3291c interfaceC3291c = this.currentCancellable;
                if (interfaceC3291c != null) {
                    interfaceC3291c.cancel();
                }
            }
        }

        @Override // androidx.activity.InterfaceC3291c
        public void cancel() {
            this.lifecycle.mo16261d(this);
            this.onBackPressedCallback.m12708i(this);
            InterfaceC3291c interfaceC3291c = this.currentCancellable;
            if (interfaceC3291c != null) {
                interfaceC3291c.cancel();
            }
            this.currentCancellable = null;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C3279a extends AbstractC8033o implements Function1 {
        C3279a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12671a(C3290b backEvent) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            OnBackPressedDispatcher.this.m12664m(backEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m12671a((C3290b) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C3280b extends AbstractC8033o implements Function1 {
        C3280b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12672a(C3290b backEvent) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            OnBackPressedDispatcher.this.m12663l(backEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m12672a((C3290b) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C3281c extends AbstractC8033o implements Function0 {
        C3281c() {
            super(0);
        }

        /* JADX INFO: renamed from: a */
        public final void m12673a() {
            OnBackPressedDispatcher.this.m12669k();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m12673a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C3282d extends AbstractC8033o implements Function0 {
        C3282d() {
            super(0);
        }

        /* JADX INFO: renamed from: a */
        public final void m12674a() {
            OnBackPressedDispatcher.this.m12662j();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m12674a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C3283e extends AbstractC8033o implements Function0 {
        C3283e() {
            super(0);
        }

        /* JADX INFO: renamed from: a */
        public final void m12675a() {
            OnBackPressedDispatcher.this.m12669k();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m12675a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C3284f {

        /* JADX INFO: renamed from: a */
        public static final C3284f f11615a = new C3284f();

        private C3284f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m12677c(Function0 onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "$onBackInvoked");
            onBackInvoked.invoke();
        }

        /* JADX INFO: renamed from: b */
        public final OnBackInvokedCallback m12678b(final Function0<Unit> onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.p
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.C3284f.m12677c(onBackInvoked);
                }
            };
        }

        /* JADX INFO: renamed from: d */
        public final void m12679d(Object dispatcher, int i10, Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) callback);
        }

        /* JADX INFO: renamed from: e */
        public final void m12680e(Object dispatcher, Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C3285g {

        /* JADX INFO: renamed from: a */
        public static final C3285g f11616a = new C3285g();

        /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$g$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Function1 f11617a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Function1 f11618b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Function0 f11619c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ Function0 f11620d;

            a(Function1 function1, Function1 function2, Function0 function0, Function0 function3) {
                this.f11617a = function1;
                this.f11618b = function2;
                this.f11619c = function0;
                this.f11620d = function3;
            }

            public void onBackCancelled() {
                this.f11620d.invoke();
            }

            public void onBackInvoked() {
                this.f11619c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f11618b.invoke(new C3290b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f11617a.invoke(new C3290b(backEvent));
            }
        }

        private C3285g() {
        }

        /* JADX INFO: renamed from: a */
        public final OnBackInvokedCallback m12681a(Function1<? super C3290b, Unit> onBackStarted, Function1<? super C3290b, Unit> onBackProgressed, Function0<Unit> onBackInvoked, Function0<Unit> onBackCancelled) {
            Intrinsics.checkNotNullParameter(onBackStarted, "onBackStarted");
            Intrinsics.checkNotNullParameter(onBackProgressed, "onBackProgressed");
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            Intrinsics.checkNotNullParameter(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class C3286h implements InterfaceC3291c {

        /* JADX INFO: renamed from: a */
        private final AbstractC3303o f11621a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ OnBackPressedDispatcher f11622b;

        public C3286h(OnBackPressedDispatcher onBackPressedDispatcher, AbstractC3303o onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f11622b = onBackPressedDispatcher;
            this.f11621a = onBackPressedCallback;
        }

        @Override // androidx.activity.InterfaceC3291c
        public void cancel() {
            this.f11622b.f11600c.remove(this.f11621a);
            if (Intrinsics.m34617b(this.f11622b.f11601d, this.f11621a)) {
                this.f11621a.m12702c();
                this.f11622b.f11601d = null;
            }
            this.f11621a.m12708i(this);
            Function0 function0M12701b = this.f11621a.m12701b();
            if (function0M12701b != null) {
                function0M12701b.invoke();
            }
            this.f11621a.m12710k(null);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class C3287i extends AbstractC8029k implements Function0 {
        C3287i(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12682b() {
            ((OnBackPressedDispatcher) this.receiver).m12666p();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m12682b();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class C3288j extends AbstractC8029k implements Function0 {
        C3288j(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12683b() {
            ((OnBackPressedDispatcher) this.receiver).m12666p();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m12683b();
            return Unit.f30640a;
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, InterfaceC1450a interfaceC1450a) {
        this.f11598a = runnable;
        this.f11599b = interfaceC1450a;
        this.f11600c = new C7966i();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f11602e = i10 >= 34 ? C3285g.f11616a.m12681a(new C3279a(), new C3280b(), new C3281c(), new C3282d()) : C3284f.f11615a.m12678b(new C3283e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m12662j() {
        Object objPrevious;
        C7966i c7966i = this.f11600c;
        ListIterator<E> listIterator = c7966i.listIterator(c7966i.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((AbstractC3303o) objPrevious).m12706g());
        AbstractC3303o abstractC3303o = (AbstractC3303o) objPrevious;
        this.f11601d = null;
        if (abstractC3303o != null) {
            abstractC3303o.m12702c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m12663l(C3290b c3290b) {
        Object objPrevious;
        C7966i c7966i = this.f11600c;
        ListIterator<E> listIterator = c7966i.listIterator(c7966i.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((AbstractC3303o) objPrevious).m12706g());
        AbstractC3303o abstractC3303o = (AbstractC3303o) objPrevious;
        if (abstractC3303o != null) {
            abstractC3303o.m12704e(c3290b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m12664m(C3290b c3290b) {
        Object objPrevious;
        C7966i c7966i = this.f11600c;
        ListIterator<E> listIterator = c7966i.listIterator(c7966i.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((AbstractC3303o) objPrevious).m12706g());
        AbstractC3303o abstractC3303o = (AbstractC3303o) objPrevious;
        this.f11601d = abstractC3303o;
        if (abstractC3303o != null) {
            abstractC3303o.m12705f(c3290b);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m12665o(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f11603f;
        OnBackInvokedCallback onBackInvokedCallback = this.f11602e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f11604g) {
            C3284f.f11615a.m12679d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f11604g = true;
        } else {
            if (z10 || !this.f11604g) {
                return;
            }
            C3284f.f11615a.m12680e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f11604g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m12666p() {
        boolean z10 = this.f11605h;
        C7966i c7966i = this.f11600c;
        boolean z11 = false;
        if (c7966i == null || !c7966i.isEmpty()) {
            Iterator<E> it = c7966i.iterator();
            while (it.hasNext()) {
                if (((AbstractC3303o) it.next()).m12706g()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f11605h = z11;
        if (z11 != z10) {
            InterfaceC1450a interfaceC1450a = this.f11599b;
            if (interfaceC1450a != null) {
                interfaceC1450a.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                m12665o(z11);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12667h(InterfaceC3752m owner, AbstractC3303o onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        AbstractC3745f lifecycle = owner.getLifecycle();
        if (lifecycle.mo16259b() == AbstractC3745f.b.DESTROYED) {
            return;
        }
        onBackPressedCallback.m12700a(new LifecycleOnBackPressedCancellable(this, lifecycle, onBackPressedCallback));
        m12666p();
        onBackPressedCallback.m12710k(new C3287i(this));
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC3291c m12668i(AbstractC3303o onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        this.f11600c.add(onBackPressedCallback);
        C3286h c3286h = new C3286h(this, onBackPressedCallback);
        onBackPressedCallback.m12700a(c3286h);
        m12666p();
        onBackPressedCallback.m12710k(new C3288j(this));
        return c3286h;
    }

    /* JADX INFO: renamed from: k */
    public final void m12669k() {
        Object objPrevious;
        C7966i c7966i = this.f11600c;
        ListIterator<E> listIterator = c7966i.listIterator(c7966i.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((AbstractC3303o) objPrevious).m12706g());
        AbstractC3303o abstractC3303o = (AbstractC3303o) objPrevious;
        this.f11601d = null;
        if (abstractC3303o != null) {
            abstractC3303o.mo12703d();
            return;
        }
        Runnable runnable = this.f11598a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m12670n(OnBackInvokedDispatcher invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        this.f11603f = invoker;
        m12665o(this.f11605h);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
