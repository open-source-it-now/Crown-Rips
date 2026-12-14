package p616y1;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;
import p466m1.C8251d;
import p566u1.C9105h;

/* JADX INFO: renamed from: y1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC9383g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: d */
    public static final a f35215d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final Map f35216e = new HashMap();

    /* JADX INFO: renamed from: a */
    private final WeakReference f35217a;

    /* JADX INFO: renamed from: b */
    private final Handler f35218b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f35219c;

    /* JADX INFO: renamed from: y1.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m39995a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapM39988b = ViewTreeObserverOnGlobalLayoutListenerC9383g.m39988b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object viewTreeObserverOnGlobalLayoutListenerC9383g = mapM39988b.get(numValueOf);
            if (viewTreeObserverOnGlobalLayoutListenerC9383g == null) {
                viewTreeObserverOnGlobalLayoutListenerC9383g = new ViewTreeObserverOnGlobalLayoutListenerC9383g(activity, null);
                mapM39988b.put(numValueOf, viewTreeObserverOnGlobalLayoutListenerC9383g);
            }
            ViewTreeObserverOnGlobalLayoutListenerC9383g.m39989c((ViewTreeObserverOnGlobalLayoutListenerC9383g) viewTreeObserverOnGlobalLayoutListenerC9383g);
        }

        /* JADX INFO: renamed from: b */
        public final void m39996b(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ViewTreeObserverOnGlobalLayoutListenerC9383g viewTreeObserverOnGlobalLayoutListenerC9383g = (ViewTreeObserverOnGlobalLayoutListenerC9383g) ViewTreeObserverOnGlobalLayoutListenerC9383g.m39988b().remove(Integer.valueOf(activity.hashCode()));
            if (viewTreeObserverOnGlobalLayoutListenerC9383g != null) {
                ViewTreeObserverOnGlobalLayoutListenerC9383g.m39990d(viewTreeObserverOnGlobalLayoutListenerC9383g);
            }
        }

        private a() {
        }
    }

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC9383g(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ Map m39988b() {
        if (C7754a.m33777c(ViewTreeObserverOnGlobalLayoutListenerC9383g.class)) {
            return null;
        }
        try {
            return f35216e;
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewTreeObserverOnGlobalLayoutListenerC9383g.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m39989c(ViewTreeObserverOnGlobalLayoutListenerC9383g viewTreeObserverOnGlobalLayoutListenerC9383g) {
        if (C7754a.m33777c(ViewTreeObserverOnGlobalLayoutListenerC9383g.class)) {
            return;
        }
        try {
            viewTreeObserverOnGlobalLayoutListenerC9383g.m39993g();
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewTreeObserverOnGlobalLayoutListenerC9383g.class);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ void m39990d(ViewTreeObserverOnGlobalLayoutListenerC9383g viewTreeObserverOnGlobalLayoutListenerC9383g) {
        if (C7754a.m33777c(ViewTreeObserverOnGlobalLayoutListenerC9383g.class)) {
            return;
        }
        try {
            viewTreeObserverOnGlobalLayoutListenerC9383g.m39994h();
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewTreeObserverOnGlobalLayoutListenerC9383g.class);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m39991e() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Runnable runnable = new Runnable() { // from class: y1.f
                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserverOnGlobalLayoutListenerC9383g.m39992f(this.f35214a);
                }
            };
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.f35218b.post(runnable);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m39992f(ViewTreeObserverOnGlobalLayoutListenerC9383g this$0) {
        if (C7754a.m33777c(ViewTreeObserverOnGlobalLayoutListenerC9383g.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            try {
                View viewM39159d = C9105h.m39159d((Activity) this$0.f35217a.get());
                Activity activity = (Activity) this$0.f35217a.get();
                if (viewM39159d != null && activity != null) {
                    for (View view : C9379c.m39974a(viewM39159d)) {
                        if (!C8251d.m35334g(view)) {
                            String strM39977d = C9379c.m39977d(view);
                            if (strM39977d.length() > 0 && strM39977d.length() <= 300) {
                                ViewOnClickListenerC9386j.a aVar = ViewOnClickListenerC9386j.f35226e;
                                String localClassName = activity.getLocalClassName();
                                Intrinsics.checkNotNullExpressionValue(localClassName, "activity.localClassName");
                                aVar.m40009d(view, viewM39159d, localClassName);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewTreeObserverOnGlobalLayoutListenerC9383g.class);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m39993g() {
        View viewM39159d;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (!this.f35219c.getAndSet(true) && (viewM39159d = C9105h.m39159d((Activity) this.f35217a.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewM39159d.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    m39991e();
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m39994h() {
        View viewM39159d;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (this.f35219c.getAndSet(false) && (viewM39159d = C9105h.m39159d((Activity) this.f35217a.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewM39159d.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m39991e();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    private ViewTreeObserverOnGlobalLayoutListenerC9383g(Activity activity) {
        this.f35217a = new WeakReference(activity);
        this.f35218b = new Handler(Looper.getMainLooper());
        this.f35219c = new AtomicBoolean(false);
    }
}
