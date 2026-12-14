package p428j1;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p415i1.C6797P;
import p430j3.C7754a;
import p566u1.C9105h;

/* JADX INFO: renamed from: j1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC7748f implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: e */
    public static final a f30046e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final Map f30047f = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Set f30048a;

    /* JADX INFO: renamed from: b */
    private final Handler f30049b;

    /* JADX INFO: renamed from: c */
    private final WeakReference f30050c;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f30051d;

    /* JADX INFO: renamed from: j1.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final String m33747c(String str, String str2) {
            return Intrinsics.m34617b("r2", str) ? new Regex("[^\\d.]").replace(str2, "") : str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:17:0x0043  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: d */
        public final void m33748d(Map map, String str, String str2) {
            switch (str.hashCode()) {
                case 3585:
                    if (str.equals("r3")) {
                        String str3 = "m";
                        if (!StringsKt.m35015K(str2, "m", false, 2, null) && !StringsKt.m35015K(str2, "b", false, 2, null) && !StringsKt.m35015K(str2, "ge", false, 2, null)) {
                            str3 = "f";
                        }
                        str2 = str3;
                    }
                    break;
                case 3586:
                    if (str.equals("r4")) {
                        str2 = new Regex("[^a-z]+").replace(str2, "");
                    }
                    break;
                case 3587:
                    if (str.equals("r5")) {
                        str2 = new Regex("[^a-z]+").replace(str2, "");
                    }
                    break;
                case 3588:
                    if (str.equals("r6") && StringsKt.m34864Q(str2, "-", false, 2, null)) {
                        str2 = ((String[]) new Regex("-").m34837g(str2, 0).toArray(new String[0]))[0];
                    }
                    break;
            }
            map.put(str, str2);
        }

        /* JADX INFO: renamed from: e */
        public final void m33749e(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapM33738b = ViewTreeObserverOnGlobalFocusChangeListenerC7748f.m33738b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object viewTreeObserverOnGlobalFocusChangeListenerC7748f = mapM33738b.get(numValueOf);
            if (viewTreeObserverOnGlobalFocusChangeListenerC7748f == null) {
                viewTreeObserverOnGlobalFocusChangeListenerC7748f = new ViewTreeObserverOnGlobalFocusChangeListenerC7748f(activity, null);
                mapM33738b.put(numValueOf, viewTreeObserverOnGlobalFocusChangeListenerC7748f);
            }
            ViewTreeObserverOnGlobalFocusChangeListenerC7748f.m33739c((ViewTreeObserverOnGlobalFocusChangeListenerC7748f) viewTreeObserverOnGlobalFocusChangeListenerC7748f);
        }

        private a() {
        }
    }

    public /* synthetic */ ViewTreeObserverOnGlobalFocusChangeListenerC7748f(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ Map m33738b() {
        if (C7754a.m33777c(ViewTreeObserverOnGlobalFocusChangeListenerC7748f.class)) {
            return null;
        }
        try {
            return f30047f;
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewTreeObserverOnGlobalFocusChangeListenerC7748f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m33739c(ViewTreeObserverOnGlobalFocusChangeListenerC7748f viewTreeObserverOnGlobalFocusChangeListenerC7748f) {
        if (C7754a.m33777c(ViewTreeObserverOnGlobalFocusChangeListenerC7748f.class)) {
            return;
        }
        try {
            viewTreeObserverOnGlobalFocusChangeListenerC7748f.m33744h();
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewTreeObserverOnGlobalFocusChangeListenerC7748f.class);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m33740d(final View view) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m33743g(new Runnable() { // from class: j1.e
                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserverOnGlobalFocusChangeListenerC7748f.m33741e(view, this);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m33741e(View view, ViewTreeObserverOnGlobalFocusChangeListenerC7748f this$0) {
        if (C7754a.m33777c(ViewTreeObserverOnGlobalFocusChangeListenerC7748f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "$view");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (view instanceof EditText) {
                this$0.m33742f(view);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, ViewTreeObserverOnGlobalFocusChangeListenerC7748f.class);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m33742f(View view) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.m34620e(view, "null cannot be cast to non-null type android.widget.EditText");
            String lowerCase = StringsKt.m34891d1(((EditText) view).getText().toString()).toString().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            if (lowerCase.length() != 0 && !this.f30048a.contains(lowerCase) && lowerCase.length() <= 100) {
                this.f30048a.add(lowerCase);
                HashMap map = new HashMap();
                List listM33724b = C7745c.m33724b(view);
                List listM33723a = null;
                for (C7746d c7746d : C7746d.f30039d.m33735c()) {
                    a aVar = f30046e;
                    String strM33747c = aVar.m33747c(c7746d.m33731c(), lowerCase);
                    if (c7746d.m33732d().length() <= 0 || C7745c.m33728f(strM33747c, c7746d.m33732d())) {
                        if (C7745c.m33727e(listM33724b, c7746d.m33730b())) {
                            aVar.m33748d(map, c7746d.m33731c(), strM33747c);
                        } else {
                            if (listM33723a == null) {
                                listM33723a = C7745c.m33723a(view);
                            }
                            if (C7745c.m33727e(listM33723a, c7746d.m33730b())) {
                                aVar.m33748d(map, c7746d.m33731c(), strM33747c);
                            }
                        }
                    }
                }
                C6797P.f26979b.m29732f(map);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m33743g(Runnable runnable) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.f30049b.post(runnable);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m33744h() {
        View viewM39159d;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (!this.f30051d.getAndSet(true) && (viewM39159d = C9105h.m39159d((Activity) this.f30050c.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewM39159d.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalFocusChangeListener(this);
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (C7754a.m33777c(this)) {
            return;
        }
        if (view != null) {
            try {
                m33740d(view);
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return;
            }
        }
        if (view2 != null) {
            m33740d(view2);
        }
    }

    private ViewTreeObserverOnGlobalFocusChangeListenerC7748f(Activity activity) {
        this.f30048a = new LinkedHashSet();
        this.f30049b = new Handler(Looper.getMainLooper());
        this.f30050c = new WeakReference(activity);
        this.f30051d = new AtomicBoolean(false);
    }
}
