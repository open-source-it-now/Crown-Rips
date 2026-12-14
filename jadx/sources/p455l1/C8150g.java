package p455l1;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import com.facebook.C4322M;
import com.facebook.C5106z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p366e3.C6105A;
import p366e3.C6111G;
import p366e3.C6124U;
import p366e3.C6153w;
import p430j3.C7754a;
import p466m1.C8248a;
import p466m1.C8249b;
import p466m1.C8250c;
import p466m1.C8253f;
import p566u1.C9105h;

/* JADX INFO: renamed from: l1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8150g {

    /* JADX INFO: renamed from: f */
    public static final a f31001f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final String f31002g = C8150g.class.getCanonicalName();

    /* JADX INFO: renamed from: h */
    private static C8150g f31003h;

    /* JADX INFO: renamed from: a */
    private final Handler f31004a;

    /* JADX INFO: renamed from: b */
    private final Set f31005b;

    /* JADX INFO: renamed from: c */
    private final Set f31006c;

    /* JADX INFO: renamed from: d */
    private HashSet f31007d;

    /* JADX INFO: renamed from: e */
    private final HashMap f31008e;

    /* JADX INFO: renamed from: l1.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final synchronized C8150g m35121a() {
            C8150g c8150gM35112b;
            try {
                if (C8150g.m35112b() == null) {
                    C8150g.m35114d(new C8150g(null));
                }
                c8150gM35112b = C8150g.m35112b();
                Intrinsics.m34620e(c8150gM35112b, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            } catch (Throwable th) {
                throw th;
            }
            return c8150gM35112b;
        }

        /* JADX INFO: renamed from: b */
        public final Bundle m35122b(C8248a c8248a, View rootView, View hostView) {
            List<C8249b> listM35308c;
            C8248a c8248a2;
            View view;
            List<b> listM35133a;
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            Bundle bundle = new Bundle();
            if (c8248a != null && (listM35308c = c8248a.m35308c()) != null) {
                for (C8249b c8249b : listM35308c) {
                    if (c8249b.m35317d() != null && c8249b.m35317d().length() > 0) {
                        bundle.putString(c8249b.m35314a(), c8249b.m35317d());
                    } else if (c8249b.m35315b().size() > 0) {
                        if (Intrinsics.m34617b(c8249b.m35316c(), "relative")) {
                            c.a aVar = c.f31011f;
                            List listM35315b = c8249b.m35315b();
                            String simpleName = hostView.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "hostView.javaClass.simpleName");
                            C8248a c8248a3 = c8248a;
                            listM35133a = aVar.m35133a(c8248a3, hostView, listM35315b, 0, -1, simpleName);
                            c8248a2 = c8248a3;
                            view = rootView;
                        } else {
                            c8248a2 = c8248a;
                            c.a aVar2 = c.f31011f;
                            List listM35315b2 = c8249b.m35315b();
                            String simpleName2 = rootView.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "rootView.javaClass.simpleName");
                            view = rootView;
                            listM35133a = aVar2.m35133a(c8248a2, view, listM35315b2, 0, -1, simpleName2);
                        }
                        for (b bVar : listM35133a) {
                            if (bVar.m35123a() != null) {
                                String strM35349k = C8253f.m35349k(bVar.m35123a());
                                if (strM35349k.length() > 0) {
                                    bundle.putString(c8249b.m35314a(), strM35349k);
                                    break;
                                }
                            }
                        }
                        c8248a = c8248a2;
                        rootView = view;
                    }
                }
            }
            return bundle;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: l1.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final WeakReference f31009a;

        /* JADX INFO: renamed from: b */
        private final String f31010b;

        public b(View view, String viewMapKey) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(viewMapKey, "viewMapKey");
            this.f31009a = new WeakReference(view);
            this.f31010b = viewMapKey;
        }

        /* JADX INFO: renamed from: a */
        public final View m35123a() {
            WeakReference weakReference = this.f31009a;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final String m35124b() {
            return this.f31010b;
        }
    }

    /* JADX INFO: renamed from: l1.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

        /* JADX INFO: renamed from: f */
        public static final a f31011f = new a(null);

        /* JADX INFO: renamed from: a */
        private final WeakReference f31012a;

        /* JADX INFO: renamed from: b */
        private List f31013b;

        /* JADX INFO: renamed from: c */
        private final Handler f31014c;

        /* JADX INFO: renamed from: d */
        private final HashSet f31015d;

        /* JADX INFO: renamed from: e */
        private final String f31016e;

        /* JADX INFO: renamed from: l1.g$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: b */
            private final List m35131b(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View child = viewGroup.getChildAt(i10);
                    if (child.getVisibility() == 0) {
                        Intrinsics.checkNotNullExpressionValue(child, "child");
                        arrayList.add(child);
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.m34617b(r9.getClass().getSimpleName(), (java.lang.String) r8.get(r8.size() - 1)) == false) goto L15;
             */
            /* JADX INFO: renamed from: c */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private final boolean m35132c(View view, C8250c c8250c, int i10) {
                if (c8250c.m35322e() != -1 && i10 != c8250c.m35322e()) {
                    return false;
                }
                if (!Intrinsics.m34617b(view.getClass().getCanonicalName(), c8250c.m35318a())) {
                    if (new Regex(".*android\\..*").m34834d(c8250c.m35318a())) {
                        List listSplit$default = StringsKt.split$default(c8250c.m35318a(), new String[]{"."}, false, 0, 6, null);
                        if (!listSplit$default.isEmpty()) {
                        }
                    }
                    return false;
                }
                if ((c8250c.m35323f() & C8250c.b.ID.m35327b()) > 0 && c8250c.m35321d() != view.getId()) {
                    return false;
                }
                if ((c8250c.m35323f() & C8250c.b.TEXT.m35327b()) > 0) {
                    String strM35325h = c8250c.m35325h();
                    String strM35349k = C8253f.m35349k(view);
                    String strM26102k = C6124U.m26102k(C6124U.m26063J0(strM35349k), "");
                    if (!Intrinsics.m34617b(strM35325h, strM35349k) && !Intrinsics.m34617b(strM35325h, strM26102k)) {
                        return false;
                    }
                }
                if ((c8250c.m35323f() & C8250c.b.DESCRIPTION.m35327b()) > 0) {
                    String strM35319b = c8250c.m35319b();
                    String string = view.getContentDescription() == null ? "" : view.getContentDescription().toString();
                    String strM26102k2 = C6124U.m26102k(C6124U.m26063J0(string), "");
                    if (!Intrinsics.m34617b(strM35319b, string) && !Intrinsics.m34617b(strM35319b, strM26102k2)) {
                        return false;
                    }
                }
                if ((c8250c.m35323f() & C8250c.b.HINT.m35327b()) > 0) {
                    String strM35320c = c8250c.m35320c();
                    String strM35347i = C8253f.m35347i(view);
                    String strM26102k3 = C6124U.m26102k(C6124U.m26063J0(strM35347i), "");
                    if (!Intrinsics.m34617b(strM35320c, strM35347i) && !Intrinsics.m34617b(strM35320c, strM26102k3)) {
                        return false;
                    }
                }
                if ((c8250c.m35323f() & C8250c.b.TAG.m35327b()) > 0) {
                    String strM35324g = c8250c.m35324g();
                    String string2 = view.getTag() == null ? "" : view.getTag().toString();
                    String strM26102k4 = C6124U.m26102k(C6124U.m26063J0(string2), "");
                    if (!Intrinsics.m34617b(strM35324g, string2) && !Intrinsics.m34617b(strM35324g, strM26102k4)) {
                        return false;
                    }
                }
                return true;
            }

            /* JADX INFO: renamed from: a */
            public final List m35133a(C8248a c8248a, View view, List path, int i10, int i11, String mapKey) {
                C8248a c8248a2;
                List list;
                a aVar;
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(mapKey, "mapKey");
                String str = mapKey + '.' + i11;
                ArrayList arrayList = new ArrayList();
                if (view != null) {
                    if (i10 >= path.size()) {
                        arrayList.add(new b(view, str));
                        c8248a2 = c8248a;
                        list = path;
                        aVar = this;
                    } else {
                        C8250c c8250c = (C8250c) path.get(i10);
                        if (Intrinsics.m34617b(c8250c.m35318a(), "..")) {
                            ViewParent parent = view.getParent();
                            if (parent instanceof ViewGroup) {
                                List listM35131b = m35131b((ViewGroup) parent);
                                int size = listM35131b.size();
                                int i12 = 0;
                                while (i12 < size) {
                                    a aVar2 = this;
                                    C8248a c8248a3 = c8248a;
                                    arrayList.addAll(aVar2.m35133a(c8248a3, (View) listM35131b.get(i12), path, i10 + 1, i12, str));
                                    i12++;
                                    this = aVar2;
                                    c8248a = c8248a3;
                                }
                            }
                        } else {
                            c8248a2 = c8248a;
                            list = path;
                            aVar = this;
                            if (Intrinsics.m34617b(c8250c.m35318a(), ".")) {
                                arrayList.add(new b(view, str));
                                return arrayList;
                            }
                            if (aVar.m35132c(view, c8250c, i11)) {
                                if (i10 == list.size() - 1) {
                                    arrayList.add(new b(view, str));
                                }
                            }
                        }
                    }
                    if (view instanceof ViewGroup) {
                        List listM35131b2 = aVar.m35131b((ViewGroup) view);
                        int size2 = listM35131b2.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            a aVar3 = aVar;
                            arrayList.addAll(aVar3.m35133a(c8248a2, (View) listM35131b2.get(i13), list, i10 + 1, i13, str));
                            i13++;
                            aVar = aVar3;
                        }
                    }
                }
                return arrayList;
            }

            private a() {
            }
        }

        public c(View view, Handler handler, HashSet listenerSet, String activityName) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(listenerSet, "listenerSet");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            this.f31012a = new WeakReference(view);
            this.f31014c = handler;
            this.f31015d = listenerSet;
            this.f31016e = activityName;
            handler.postDelayed(this, 200L);
        }

        /* JADX INFO: renamed from: a */
        private final void m35125a(b bVar, View view, C8248a c8248a) {
            if (c8248a == null) {
                return;
            }
            try {
                View viewM35123a = bVar.m35123a();
                if (viewM35123a == null) {
                    return;
                }
                View viewM35339a = C8253f.m35339a(viewM35123a);
                if (viewM35339a != null && C8253f.f31256a.m35357p(viewM35123a, viewM35339a)) {
                    m35128d(bVar, view, c8248a);
                    return;
                }
                String name = viewM35123a.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "view.javaClass.name");
                if (StringsKt.m35015K(name, "com.facebook.react", false, 2, null)) {
                    return;
                }
                if (!(viewM35123a instanceof AdapterView)) {
                    m35126b(bVar, view, c8248a);
                } else if (viewM35123a instanceof ListView) {
                    m35127c(bVar, view, c8248a);
                }
            } catch (Exception e10) {
                C6124U.m26103k0(C8150g.m35113c(), e10);
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX INFO: renamed from: b */
        private final void m35126b(b bVar, View view, C8248a c8248a) {
            boolean z10;
            View viewM35123a = bVar.m35123a();
            if (viewM35123a == null) {
                return;
            }
            String strM35124b = bVar.m35124b();
            View.OnClickListener onClickListenerM35345g = C8253f.m35345g(viewM35123a);
            if (onClickListenerM35345g instanceof C8145b.a) {
                Intrinsics.m34620e(onClickListenerM35345g, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
                if (((C8145b.a) onClickListenerM35345g).m35094a()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (this.f31015d.contains(strM35124b) || z10) {
                return;
            }
            viewM35123a.setOnClickListener(C8145b.m35089b(c8248a, view, viewM35123a));
            this.f31015d.add(strM35124b);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX INFO: renamed from: c */
        private final void m35127c(b bVar, View view, C8248a c8248a) {
            boolean z10;
            AdapterView adapterView = (AdapterView) bVar.m35123a();
            if (adapterView == null) {
                return;
            }
            String strM35124b = bVar.m35124b();
            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
            if (onItemClickListener instanceof C8145b.b) {
                Intrinsics.m34620e(onItemClickListener, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
                if (((C8145b.b) onItemClickListener).m35095a()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (this.f31015d.contains(strM35124b) || z10) {
                return;
            }
            adapterView.setOnItemClickListener(C8145b.m35090c(c8248a, view, adapterView));
            this.f31015d.add(strM35124b);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX INFO: renamed from: d */
        private final void m35128d(b bVar, View view, C8248a c8248a) {
            boolean z10;
            View viewM35123a = bVar.m35123a();
            if (viewM35123a == null) {
                return;
            }
            String strM35124b = bVar.m35124b();
            View.OnTouchListener onTouchListenerM35346h = C8253f.m35346h(viewM35123a);
            if (onTouchListenerM35346h instanceof C8151h.a) {
                Intrinsics.m34620e(onTouchListenerM35346h, "null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
                if (((C8151h.a) onTouchListenerM35346h).m35135a()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (this.f31015d.contains(strM35124b) || z10) {
                return;
            }
            viewM35123a.setOnTouchListener(C8151h.m35134a(c8248a, view, viewM35123a));
            this.f31015d.add(strM35124b);
        }

        /* JADX INFO: renamed from: e */
        private final void m35129e(C8248a c8248a, View view) {
            if (c8248a == null || view == null) {
                return;
            }
            String strM35306a = c8248a.m35306a();
            if (strM35306a == null || strM35306a.length() == 0 || Intrinsics.m34617b(c8248a.m35306a(), this.f31016e)) {
                List listM35309d = c8248a.m35309d();
                if (listM35309d.size() > 25) {
                    return;
                }
                Iterator it = f31011f.m35133a(c8248a, view, listM35309d, 0, -1, this.f31016e).iterator();
                while (it.hasNext()) {
                    m35125a((b) it.next(), view, c8248a);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        private final void m35130f() {
            List list = this.f31013b;
            if (list == null || this.f31012a.get() == null) {
                return;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                m35129e((C8248a) list.get(i10), (View) this.f31012a.get());
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            m35130f();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            m35130f();
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                if (C7754a.m33777c(this)) {
                    return;
                }
                try {
                    C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
                    if (c6153wM25899f != null && c6153wM25899f.m26340d()) {
                        List listM35312b = C8248a.f31214j.m35312b(c6153wM25899f.m26345i());
                        this.f31013b = listM35312b;
                        if (listM35312b != null && (view = (View) this.f31012a.get()) != null) {
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.addOnGlobalLayoutListener(this);
                                viewTreeObserver.addOnScrollChangedListener(this);
                            }
                            m35130f();
                        }
                    }
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                }
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
            }
        }
    }

    public /* synthetic */ C8150g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C8150g m35112b() {
        if (C7754a.m33777c(C8150g.class)) {
            return null;
        }
        try {
            return f31003h;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8150g.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ String m35113c() {
        if (C7754a.m33777c(C8150g.class)) {
            return null;
        }
        try {
            return f31002g;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8150g.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ void m35114d(C8150g c8150g) {
        if (C7754a.m33777c(C8150g.class)) {
            return;
        }
        try {
            f31003h = c8150g;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8150g.class);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m35115g() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            for (Activity activity : this.f31005b) {
                if (activity != null) {
                    View viewM39159d = C9105h.m39159d(activity);
                    String activityName = activity.getClass().getSimpleName();
                    Handler handler = this.f31004a;
                    HashSet hashSet = this.f31007d;
                    Intrinsics.checkNotNullExpressionValue(activityName, "activityName");
                    this.f31006c.add(new c(viewM39159d, handler, hashSet, activityName));
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m35116i() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                m35115g();
            } else {
                this.f31004a.post(new Runnable() { // from class: l1.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8150g.m35117j(this.f31000a);
                    }
                });
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m35117j(C8150g this$0) {
        if (C7754a.m33777c(C8150g.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.m35115g();
        } catch (Throwable th) {
            C7754a.m33776b(th, C8150g.class);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m35118e(Activity activity) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (C6111G.m25936b()) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new C5106z("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.f31005b.add(activity);
            this.f31007d.clear();
            HashSet hashSet = (HashSet) this.f31008e.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.f31007d = hashSet;
            }
            m35116i();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m35119f(Activity activity) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f31008e.remove(Integer.valueOf(activity.hashCode()));
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m35120h(Activity activity) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (C6111G.m25936b()) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new C5106z("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.f31005b.remove(activity);
            this.f31006c.clear();
            HashMap map = this.f31008e;
            Integer numValueOf = Integer.valueOf(activity.hashCode());
            Object objClone = this.f31007d.clone();
            Intrinsics.m34620e(objClone, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>{ kotlin.collections.TypeAliasesKt.HashSet<kotlin.String> }");
            map.put(numValueOf, (HashSet) objClone);
            this.f31007d.clear();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    private C8150g() {
        this.f31004a = new Handler(Looper.getMainLooper());
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(WeakHashMap())");
        this.f31005b = setNewSetFromMap;
        this.f31006c = new LinkedHashSet();
        this.f31007d = new HashSet();
        this.f31008e = new HashMap();
    }
}
