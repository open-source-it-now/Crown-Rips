package p455l1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.C4322M;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p415i1.C6821p;
import p430j3.C7754a;
import p466m1.C8248a;
import p466m1.C8253f;
import p566u1.C9105h;

/* JADX INFO: renamed from: l1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8145b {

    /* JADX INFO: renamed from: a */
    public static final C8145b f30978a = new C8145b();

    /* JADX INFO: renamed from: l1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        private C8248a f30979a;

        /* JADX INFO: renamed from: b */
        private WeakReference f30980b;

        /* JADX INFO: renamed from: c */
        private WeakReference f30981c;

        /* JADX INFO: renamed from: d */
        private View.OnClickListener f30982d;

        /* JADX INFO: renamed from: e */
        private boolean f30983e;

        public a(C8248a mapping, View rootView, View hostView) {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.f30979a = mapping;
            this.f30980b = new WeakReference(hostView);
            this.f30981c = new WeakReference(rootView);
            this.f30982d = C8253f.m35345g(hostView);
            this.f30983e = true;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m35094a() {
            return this.f30983e;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                if (C7754a.m33777c(this)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(view, "view");
                    View.OnClickListener onClickListener = this.f30982d;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    View view2 = (View) this.f30981c.get();
                    View view3 = (View) this.f30980b.get();
                    if (view2 == null || view3 == null) {
                        return;
                    }
                    C8145b.m35091d(this.f30979a, view2, view3);
                    return;
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                    return;
                }
                C7754a.m33776b(th, this);
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
            }
        }
    }

    /* JADX INFO: renamed from: l1.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a */
        private C8248a f30984a;

        /* JADX INFO: renamed from: b */
        private WeakReference f30985b;

        /* JADX INFO: renamed from: c */
        private WeakReference f30986c;

        /* JADX INFO: renamed from: d */
        private AdapterView.OnItemClickListener f30987d;

        /* JADX INFO: renamed from: e */
        private boolean f30988e;

        public b(C8248a mapping, View rootView, AdapterView hostView) {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.f30984a = mapping;
            this.f30985b = new WeakReference(hostView);
            this.f30986c = new WeakReference(rootView);
            this.f30987d = hostView.getOnItemClickListener();
            this.f30988e = true;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m35095a() {
            return this.f30988e;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            Intrinsics.checkNotNullParameter(view, "view");
            AdapterView.OnItemClickListener onItemClickListener = this.f30987d;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i10, j10);
            }
            View view2 = (View) this.f30986c.get();
            AdapterView adapterView2 = (AdapterView) this.f30985b.get();
            if (view2 == null || adapterView2 == null) {
                return;
            }
            C8145b.m35091d(this.f30984a, view2, adapterView2);
        }
    }

    private C8145b() {
    }

    /* JADX INFO: renamed from: b */
    public static final a m35089b(C8248a mapping, View rootView, View hostView) {
        if (C7754a.m33777c(C8145b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            return new a(mapping, rootView, hostView);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8145b.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final b m35090c(C8248a mapping, View rootView, AdapterView hostView) {
        if (C7754a.m33777c(C8145b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            return new b(mapping, rootView, hostView);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8145b.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m35091d(C8248a mapping, View rootView, View hostView) {
        if (C7754a.m33777c(C8145b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            final String strM35307b = mapping.m35307b();
            final Bundle bundleM35122b = C8150g.f31001f.m35122b(mapping, rootView, hostView);
            f30978a.m35093f(bundleM35122b);
            C4322M.m19022u().execute(new Runnable() { // from class: l1.a
                @Override // java.lang.Runnable
                public final void run() {
                    C8145b.m35092e(strM35307b, bundleM35122b);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C8145b.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m35092e(String eventName, Bundle parameters) {
        if (C7754a.m33777c(C8145b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "$eventName");
            Intrinsics.checkNotNullParameter(parameters, "$parameters");
            C6821p.f27062b.m29841g(C4322M.m19014m()).m29831f(eventName, parameters);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8145b.class);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m35093f(Bundle parameters) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            String string = parameters.getString("_valueToSum");
            if (string != null) {
                parameters.putDouble("_valueToSum", C9105h.m39161f(string));
            }
            parameters.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
