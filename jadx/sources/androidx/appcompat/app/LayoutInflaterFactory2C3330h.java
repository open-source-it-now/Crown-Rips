package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.AbstractC3347b;
import androidx.appcompat.view.AbstractWindowCallbackC3354i;
import androidx.appcompat.view.C3349d;
import androidx.appcompat.view.C3350e;
import androidx.appcompat.view.C3351f;
import androidx.appcompat.view.C3352g;
import androidx.appcompat.view.menu.C3359c;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.view.menu.InterfaceC3366j;
import androidx.appcompat.view.menu.InterfaceC3367k;
import androidx.appcompat.widget.AbstractC3433g0;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C3419Z;
import androidx.appcompat.widget.C3431f0;
import androidx.appcompat.widget.C3437k;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.InterfaceC3389F;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.collection.C3503q;
import androidx.core.app.AbstractC3537a;
import androidx.core.app.AbstractC3544h;
import androidx.core.widget.AbstractC3575h;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3752m;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import p012B.AbstractC0100k;
import p096I.C0903h;
import p156N.AbstractC1618W;
import p156N.AbstractC1637h0;
import p156N.AbstractC1658s;
import p156N.AbstractC1660t;
import p156N.C1633f0;
import p156N.C1669x0;
import p156N.InterfaceC1593F;
import p376f.AbstractC6390a;
import p376f.AbstractC6392c;
import p376f.AbstractC6395f;
import p376f.AbstractC6396g;
import p376f.AbstractC6398i;
import p376f.AbstractC6399j;
import p389g.AbstractC6628a;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: androidx.appcompat.app.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class LayoutInflaterFactory2C3330h extends AbstractC3328f implements C3361e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: p0 */
    private static final C3503q f11811p0 = new C3503q();

    /* JADX INFO: renamed from: q0 */
    private static final boolean f11812q0 = false;

    /* JADX INFO: renamed from: r0 */
    private static final int[] f11813r0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: s0 */
    private static final boolean f11814s0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A */
    AbstractC3347b f11815A;

    /* JADX INFO: renamed from: B */
    ActionBarContextView f11816B;

    /* JADX INFO: renamed from: C */
    PopupWindow f11817C;

    /* JADX INFO: renamed from: D */
    Runnable f11818D;

    /* JADX INFO: renamed from: E */
    C1633f0 f11819E;

    /* JADX INFO: renamed from: F */
    private boolean f11820F;

    /* JADX INFO: renamed from: G */
    private boolean f11821G;

    /* JADX INFO: renamed from: H */
    ViewGroup f11822H;

    /* JADX INFO: renamed from: I */
    private TextView f11823I;

    /* JADX INFO: renamed from: J */
    private View f11824J;

    /* JADX INFO: renamed from: K */
    private boolean f11825K;

    /* JADX INFO: renamed from: L */
    private boolean f11826L;

    /* JADX INFO: renamed from: M */
    boolean f11827M;

    /* JADX INFO: renamed from: N */
    boolean f11828N;

    /* JADX INFO: renamed from: O */
    boolean f11829O;

    /* JADX INFO: renamed from: P */
    boolean f11830P;

    /* JADX INFO: renamed from: Q */
    boolean f11831Q;

    /* JADX INFO: renamed from: R */
    private boolean f11832R;

    /* JADX INFO: renamed from: S */
    private q[] f11833S;

    /* JADX INFO: renamed from: T */
    private q f11834T;

    /* JADX INFO: renamed from: U */
    private boolean f11835U;

    /* JADX INFO: renamed from: V */
    private boolean f11836V;

    /* JADX INFO: renamed from: W */
    private boolean f11837W;

    /* JADX INFO: renamed from: X */
    boolean f11838X;

    /* JADX INFO: renamed from: Y */
    private Configuration f11839Y;

    /* JADX INFO: renamed from: Z */
    private int f11840Z;

    /* JADX INFO: renamed from: a0 */
    private int f11841a0;

    /* JADX INFO: renamed from: b0 */
    private int f11842b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f11843c0;

    /* JADX INFO: renamed from: d0 */
    private n f11844d0;

    /* JADX INFO: renamed from: e0 */
    private n f11845e0;

    /* JADX INFO: renamed from: f0 */
    boolean f11846f0;

    /* JADX INFO: renamed from: g0 */
    int f11847g0;

    /* JADX INFO: renamed from: h0 */
    private final Runnable f11848h0;

    /* JADX INFO: renamed from: i0 */
    private boolean f11849i0;

    /* JADX INFO: renamed from: j0 */
    private Rect f11850j0;

    /* JADX INFO: renamed from: k0 */
    private Rect f11851k0;

    /* JADX INFO: renamed from: l0 */
    private C3339q f11852l0;

    /* JADX INFO: renamed from: m0 */
    private C3341s f11853m0;

    /* JADX INFO: renamed from: n0 */
    private OnBackInvokedDispatcher f11854n0;

    /* JADX INFO: renamed from: o0 */
    private OnBackInvokedCallback f11855o0;

    /* JADX INFO: renamed from: p */
    final Object f11856p;

    /* JADX INFO: renamed from: q */
    final Context f11857q;

    /* JADX INFO: renamed from: r */
    Window f11858r;

    /* JADX INFO: renamed from: s */
    private l f11859s;

    /* JADX INFO: renamed from: t */
    final InterfaceC3326d f11860t;

    /* JADX INFO: renamed from: u */
    AbstractC3323a f11861u;

    /* JADX INFO: renamed from: v */
    MenuInflater f11862v;

    /* JADX INFO: renamed from: w */
    private CharSequence f11863w;

    /* JADX INFO: renamed from: x */
    private InterfaceC3389F f11864x;

    /* JADX INFO: renamed from: y */
    private f f11865y;

    /* JADX INFO: renamed from: z */
    private r f11866z;

    /* JADX INFO: renamed from: androidx.appcompat.app.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h = LayoutInflaterFactory2C3330h.this;
            if ((layoutInflaterFactory2C3330h.f11847g0 & 1) != 0) {
                layoutInflaterFactory2C3330h.m12926h0(0);
            }
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h2 = LayoutInflaterFactory2C3330h.this;
            if ((layoutInflaterFactory2C3330h2.f11847g0 & 4096) != 0) {
                layoutInflaterFactory2C3330h2.m12926h0(108);
            }
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h3 = LayoutInflaterFactory2C3330h.this;
            layoutInflaterFactory2C3330h3.f11846f0 = false;
            layoutInflaterFactory2C3330h3.f11847g0 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC1593F {
        b() {
        }

        @Override // p156N.InterfaceC1593F
        /* JADX INFO: renamed from: a */
        public C1669x0 mo1123a(View view, C1669x0 c1669x0) {
            int iM6406l = c1669x0.m6406l();
            int iM12923e1 = LayoutInflaterFactory2C3330h.this.m12923e1(c1669x0, null);
            if (iM6406l != iM12923e1) {
                c1669x0 = c1669x0.m6410q(c1669x0.m6404j(), iM12923e1, c1669x0.m6405k(), c1669x0.m6403i());
            }
            return AbstractC1618W.m6081U(view, c1669x0);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements Runnable {

        /* JADX INFO: renamed from: androidx.appcompat.app.h$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends AbstractC1637h0 {
            a() {
            }

            @Override // p156N.InterfaceC1635g0
            /* JADX INFO: renamed from: b */
            public void mo6293b(View view) {
                LayoutInflaterFactory2C3330h.this.f11816B.setAlpha(1.0f);
                LayoutInflaterFactory2C3330h.this.f11819E.m6286g(null);
                LayoutInflaterFactory2C3330h.this.f11819E = null;
            }

            @Override // p156N.AbstractC1637h0, p156N.InterfaceC1635g0
            /* JADX INFO: renamed from: c */
            public void mo6294c(View view) {
                LayoutInflaterFactory2C3330h.this.f11816B.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h = LayoutInflaterFactory2C3330h.this;
            layoutInflaterFactory2C3330h.f11817C.showAtLocation(layoutInflaterFactory2C3330h.f11816B, 55, 0, 0);
            LayoutInflaterFactory2C3330h.this.m12927i0();
            if (!LayoutInflaterFactory2C3330h.this.m12910T0()) {
                LayoutInflaterFactory2C3330h.this.f11816B.setAlpha(1.0f);
                LayoutInflaterFactory2C3330h.this.f11816B.setVisibility(0);
            } else {
                LayoutInflaterFactory2C3330h.this.f11816B.setAlpha(0.0f);
                LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h2 = LayoutInflaterFactory2C3330h.this;
                layoutInflaterFactory2C3330h2.f11819E = AbstractC1618W.m6095e(layoutInflaterFactory2C3330h2.f11816B).m6281b(1.0f);
                LayoutInflaterFactory2C3330h.this.f11819E.m6286g(new a());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends AbstractC1637h0 {
        e() {
        }

        @Override // p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: b */
        public void mo6293b(View view) {
            LayoutInflaterFactory2C3330h.this.f11816B.setAlpha(1.0f);
            LayoutInflaterFactory2C3330h.this.f11819E.m6286g(null);
            LayoutInflaterFactory2C3330h.this.f11819E = null;
        }

        @Override // p156N.AbstractC1637h0, p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: c */
        public void mo6294c(View view) {
            LayoutInflaterFactory2C3330h.this.f11816B.setVisibility(0);
            if (LayoutInflaterFactory2C3330h.this.f11816B.getParent() instanceof View) {
                AbstractC1618W.m6098f0((View) LayoutInflaterFactory2C3330h.this.f11816B.getParent());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class f implements InterfaceC3366j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
        /* JADX INFO: renamed from: b */
        public void mo12935b(C3361e c3361e, boolean z10) {
            LayoutInflaterFactory2C3330h.this.m12916Y(c3361e);
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
        /* JADX INFO: renamed from: c */
        public boolean mo12936c(C3361e c3361e) {
            Window.Callback callbackM12933u0 = LayoutInflaterFactory2C3330h.this.m12933u0();
            if (callbackM12933u0 == null) {
                return true;
            }
            callbackM12933u0.onMenuOpened(108, c3361e);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g implements AbstractC3347b.a {

        /* JADX INFO: renamed from: a */
        private AbstractC3347b.a f11874a;

        /* JADX INFO: renamed from: androidx.appcompat.app.h$g$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends AbstractC1637h0 {
            a() {
            }

            @Override // p156N.InterfaceC1635g0
            /* JADX INFO: renamed from: b */
            public void mo6293b(View view) {
                LayoutInflaterFactory2C3330h.this.f11816B.setVisibility(8);
                LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h = LayoutInflaterFactory2C3330h.this;
                PopupWindow popupWindow = layoutInflaterFactory2C3330h.f11817C;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C3330h.f11816B.getParent() instanceof View) {
                    AbstractC1618W.m6098f0((View) LayoutInflaterFactory2C3330h.this.f11816B.getParent());
                }
                LayoutInflaterFactory2C3330h.this.f11816B.m13272k();
                LayoutInflaterFactory2C3330h.this.f11819E.m6286g(null);
                LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h2 = LayoutInflaterFactory2C3330h.this;
                layoutInflaterFactory2C3330h2.f11819E = null;
                AbstractC1618W.m6098f0(layoutInflaterFactory2C3330h2.f11822H);
            }
        }

        public g(AbstractC3347b.a aVar) {
            this.f11874a = aVar;
        }

        @Override // androidx.appcompat.view.AbstractC3347b.a
        /* JADX INFO: renamed from: a */
        public void mo12937a(AbstractC3347b abstractC3347b) {
            this.f11874a.mo12937a(abstractC3347b);
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h = LayoutInflaterFactory2C3330h.this;
            if (layoutInflaterFactory2C3330h.f11817C != null) {
                layoutInflaterFactory2C3330h.f11858r.getDecorView().removeCallbacks(LayoutInflaterFactory2C3330h.this.f11818D);
            }
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h2 = LayoutInflaterFactory2C3330h.this;
            if (layoutInflaterFactory2C3330h2.f11816B != null) {
                layoutInflaterFactory2C3330h2.m12927i0();
                LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h3 = LayoutInflaterFactory2C3330h.this;
                layoutInflaterFactory2C3330h3.f11819E = AbstractC1618W.m6095e(layoutInflaterFactory2C3330h3.f11816B).m6281b(0.0f);
                LayoutInflaterFactory2C3330h.this.f11819E.m6286g(new a());
            }
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h4 = LayoutInflaterFactory2C3330h.this;
            InterfaceC3326d interfaceC3326d = layoutInflaterFactory2C3330h4.f11860t;
            if (interfaceC3326d != null) {
                interfaceC3326d.mo12808c(layoutInflaterFactory2C3330h4.f11815A);
            }
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h5 = LayoutInflaterFactory2C3330h.this;
            layoutInflaterFactory2C3330h5.f11815A = null;
            AbstractC1618W.m6098f0(layoutInflaterFactory2C3330h5.f11822H);
            LayoutInflaterFactory2C3330h.this.m12921c1();
        }

        @Override // androidx.appcompat.view.AbstractC3347b.a
        /* JADX INFO: renamed from: b */
        public boolean mo12938b(AbstractC3347b abstractC3347b, Menu menu) {
            return this.f11874a.mo12938b(abstractC3347b, menu);
        }

        @Override // androidx.appcompat.view.AbstractC3347b.a
        /* JADX INFO: renamed from: c */
        public boolean mo12939c(AbstractC3347b abstractC3347b, Menu menu) {
            AbstractC1618W.m6098f0(LayoutInflaterFactory2C3330h.this.f11822H);
            return this.f11874a.mo12939c(abstractC3347b, menu);
        }

        @Override // androidx.appcompat.view.AbstractC3347b.a
        /* JADX INFO: renamed from: d */
        public boolean mo12940d(AbstractC3347b abstractC3347b, MenuItem menuItem) {
            return this.f11874a.mo12940d(abstractC3347b, menuItem);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class h {
        /* JADX INFO: renamed from: a */
        static boolean m12941a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        /* JADX INFO: renamed from: b */
        static String m12942b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class i {
        /* JADX INFO: renamed from: a */
        static void m12943a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        /* JADX INFO: renamed from: b */
        static C0903h m12944b(Configuration configuration) {
            return C0903h.m3449b(configuration.getLocales().toLanguageTags());
        }

        /* JADX INFO: renamed from: c */
        public static void m12945c(C0903h c0903h) {
            LocaleList.setDefault(LocaleList.forLanguageTags(c0903h.m3455g()));
        }

        /* JADX INFO: renamed from: d */
        static void m12946d(Configuration configuration, C0903h c0903h) {
            configuration.setLocales(LocaleList.forLanguageTags(c0903h.m3455g()));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class j {
        /* JADX INFO: renamed from: a */
        static void m12947a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class k {
        /* JADX INFO: renamed from: a */
        static OnBackInvokedDispatcher m12948a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* JADX INFO: renamed from: b */
        static OnBackInvokedCallback m12949b(Object obj, final LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h) {
            Objects.requireNonNull(layoutInflaterFactory2C3330h);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.n
                public final void onBackInvoked() {
                    layoutInflaterFactory2C3330h.m12900C0();
                }
            };
            AbstractC3332j.m12966a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        /* JADX INFO: renamed from: c */
        static void m12950c(Object obj, Object obj2) {
            AbstractC3332j.m12966a(obj).unregisterOnBackInvokedCallback(AbstractC3331i.m12965a(obj2));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class l extends AbstractWindowCallbackC3354i {

        /* JADX INFO: renamed from: b */
        private boolean f11877b;

        /* JADX INFO: renamed from: c */
        private boolean f11878c;

        /* JADX INFO: renamed from: d */
        private boolean f11879d;

        l(Window.Callback callback) {
            super(callback);
        }

        /* JADX INFO: renamed from: b */
        public boolean m12951b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f11878c = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f11878c = false;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m12952c(Window.Callback callback) {
            try {
                this.f11877b = true;
                callback.onContentChanged();
            } finally {
                this.f11877b = false;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m12953d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f11879d = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f11879d = false;
            }
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f11878c) {
                return m13089a().dispatchKeyEvent(keyEvent);
            }
            return LayoutInflaterFactory2C3330h.this.m12925g0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || LayoutInflaterFactory2C3330h.this.m12902F0(keyEvent.getKeyCode(), keyEvent);
        }

        /* JADX INFO: renamed from: e */
        final ActionMode m12954e(ActionMode.Callback callback) {
            C3351f.a aVar = new C3351f.a(LayoutInflaterFactory2C3330h.this.f11857q, callback);
            AbstractC3347b abstractC3347bM12913W0 = LayoutInflaterFactory2C3330h.this.m12913W0(aVar);
            if (abstractC3347bM12913W0 != null) {
                return aVar.m13067e(abstractC3347bM12913W0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f11877b) {
                m13089a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof C3361e)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            return super.onCreatePanelView(i10);
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            LayoutInflaterFactory2C3330h.this.m12904I0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f11879d) {
                m13089a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                LayoutInflaterFactory2C3330h.this.m12905J0(i10);
            }
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            C3361e c3361e = menu instanceof C3361e ? (C3361e) menu : null;
            if (i10 == 0 && c3361e == null) {
                return false;
            }
            if (c3361e != null) {
                c3361e.m13192b0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            if (c3361e != null) {
                c3361e.m13192b0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i10) {
            C3361e c3361e;
            q qVarM12931s0 = LayoutInflaterFactory2C3330h.this.m12931s0(0, true);
            if (qVarM12931s0 == null || (c3361e = qVarM12931s0.f11898j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, c3361e, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.AbstractWindowCallbackC3354i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (LayoutInflaterFactory2C3330h.this.m12898A0() && i10 == 0) ? m12954e(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class m extends n {

        /* JADX INFO: renamed from: c */
        private final PowerManager f11881c;

        m(Context context) {
            super();
            this.f11881c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C3330h.n
        /* JADX INFO: renamed from: b */
        IntentFilter mo12955b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C3330h.n
        /* JADX INFO: renamed from: c */
        public int mo12956c() {
            return h.m12941a(this.f11881c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C3330h.n
        /* JADX INFO: renamed from: d */
        public void mo12957d() {
            LayoutInflaterFactory2C3330h.this.mo12847f();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    abstract class n {

        /* JADX INFO: renamed from: a */
        private BroadcastReceiver f11883a;

        /* JADX INFO: renamed from: androidx.appcompat.app.h$n$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                n.this.mo12957d();
            }
        }

        n() {
        }

        /* JADX INFO: renamed from: a */
        void m12958a() {
            BroadcastReceiver broadcastReceiver = this.f11883a;
            if (broadcastReceiver != null) {
                try {
                    LayoutInflaterFactory2C3330h.this.f11857q.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f11883a = null;
            }
        }

        /* JADX INFO: renamed from: b */
        abstract IntentFilter mo12955b();

        /* JADX INFO: renamed from: c */
        abstract int mo12956c();

        /* JADX INFO: renamed from: d */
        abstract void mo12957d();

        /* JADX INFO: renamed from: e */
        void m12959e() {
            m12958a();
            IntentFilter intentFilterMo12955b = mo12955b();
            if (intentFilterMo12955b == null || intentFilterMo12955b.countActions() == 0) {
                return;
            }
            if (this.f11883a == null) {
                this.f11883a = new a();
            }
            LayoutInflaterFactory2C3330h.this.f11857q.registerReceiver(this.f11883a, intentFilterMo12955b);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class o extends n {

        /* JADX INFO: renamed from: c */
        private final C3344v f11886c;

        o(C3344v c3344v) {
            super();
            this.f11886c = c3344v;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C3330h.n
        /* JADX INFO: renamed from: b */
        IntentFilter mo12955b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C3330h.n
        /* JADX INFO: renamed from: c */
        public int mo12956c() {
            return this.f11886c.m13012d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.LayoutInflaterFactory2C3330h.n
        /* JADX INFO: renamed from: d */
        public void mo12957d() {
            LayoutInflaterFactory2C3330h.this.mo12847f();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class p extends ContentFrameLayout {
        public p(Context context) {
            super(context);
        }

        /* JADX INFO: renamed from: b */
        private boolean m12960b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflaterFactory2C3330h.this.m12925g0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m12960b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            LayoutInflaterFactory2C3330h.this.m12918a0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(AbstractC6628a.m29023b(getContext(), i10));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static final class q {

        /* JADX INFO: renamed from: a */
        int f11889a;

        /* JADX INFO: renamed from: b */
        int f11890b;

        /* JADX INFO: renamed from: c */
        int f11891c;

        /* JADX INFO: renamed from: d */
        int f11892d;

        /* JADX INFO: renamed from: e */
        int f11893e;

        /* JADX INFO: renamed from: f */
        int f11894f;

        /* JADX INFO: renamed from: g */
        ViewGroup f11895g;

        /* JADX INFO: renamed from: h */
        View f11896h;

        /* JADX INFO: renamed from: i */
        View f11897i;

        /* JADX INFO: renamed from: j */
        C3361e f11898j;

        /* JADX INFO: renamed from: k */
        C3359c f11899k;

        /* JADX INFO: renamed from: l */
        Context f11900l;

        /* JADX INFO: renamed from: m */
        boolean f11901m;

        /* JADX INFO: renamed from: n */
        boolean f11902n;

        /* JADX INFO: renamed from: o */
        boolean f11903o;

        /* JADX INFO: renamed from: p */
        public boolean f11904p;

        /* JADX INFO: renamed from: q */
        boolean f11905q = false;

        /* JADX INFO: renamed from: r */
        boolean f11906r;

        /* JADX INFO: renamed from: s */
        Bundle f11907s;

        q(int i10) {
            this.f11889a = i10;
        }

        /* JADX INFO: renamed from: a */
        InterfaceC3367k m12961a(InterfaceC3366j.a aVar) {
            if (this.f11898j == null) {
                return null;
            }
            if (this.f11899k == null) {
                C3359c c3359c = new C3359c(this.f11900l, AbstractC6396g.f24393j);
                this.f11899k = c3359c;
                c3359c.mo13117g(aVar);
                this.f11898j.m13191b(this.f11899k);
            }
            return this.f11899k.m13151i(this.f11895g);
        }

        /* JADX INFO: renamed from: b */
        public boolean m12962b() {
            if (this.f11896h == null) {
                return false;
            }
            return this.f11897i != null || this.f11899k.m13150a().getCount() > 0;
        }

        /* JADX INFO: renamed from: c */
        void m12963c(C3361e c3361e) {
            C3359c c3359c;
            C3361e c3361e2 = this.f11898j;
            if (c3361e == c3361e2) {
                return;
            }
            if (c3361e2 != null) {
                c3361e2.m13179P(this.f11899k);
            }
            this.f11898j = c3361e;
            if (c3361e == null || (c3359c = this.f11899k) == null) {
                return;
            }
            c3361e.m13191b(c3359c);
        }

        /* JADX INFO: renamed from: d */
        void m12964d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(AbstractC6390a.f24268a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(AbstractC6390a.f24259E, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(AbstractC6398i.f24415b, true);
            }
            C3349d c3349d = new C3349d(context, 0);
            c3349d.getTheme().setTo(themeNewTheme);
            this.f11900l = c3349d;
            TypedArray typedArrayObtainStyledAttributes = c3349d.obtainStyledAttributes(AbstractC6399j.f24651y0);
            this.f11890b = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24425B0, 0);
            this.f11894f = typedArrayObtainStyledAttributes.getResourceId(AbstractC6399j.f24420A0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class r implements InterfaceC3366j.a {
        r() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
        /* JADX INFO: renamed from: b */
        public void mo12935b(C3361e c3361e, boolean z10) {
            C3361e c3361eMo13168D = c3361e.mo13168D();
            boolean z11 = c3361eMo13168D != c3361e;
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h = LayoutInflaterFactory2C3330h.this;
            if (z11) {
                c3361e = c3361eMo13168D;
            }
            q qVarM12928l0 = layoutInflaterFactory2C3330h.m12928l0(c3361e);
            if (qVarM12928l0 != null) {
                if (!z11) {
                    LayoutInflaterFactory2C3330h.this.m12920b0(qVarM12928l0, z10);
                } else {
                    LayoutInflaterFactory2C3330h.this.m12914X(qVarM12928l0.f11889a, qVarM12928l0, c3361eMo13168D);
                    LayoutInflaterFactory2C3330h.this.m12920b0(qVarM12928l0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
        /* JADX INFO: renamed from: c */
        public boolean mo12936c(C3361e c3361e) {
            Window.Callback callbackM12933u0;
            if (c3361e != c3361e.mo13168D()) {
                return true;
            }
            LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h = LayoutInflaterFactory2C3330h.this;
            if (!layoutInflaterFactory2C3330h.f11827M || (callbackM12933u0 = layoutInflaterFactory2C3330h.m12933u0()) == null || LayoutInflaterFactory2C3330h.this.f11838X) {
                return true;
            }
            callbackM12933u0.onMenuOpened(108, c3361e);
            return true;
        }
    }

    LayoutInflaterFactory2C3330h(Activity activity, InterfaceC3326d interfaceC3326d) {
        this(activity, null, interfaceC3326d, activity);
    }

    /* JADX INFO: renamed from: E0 */
    private boolean m12865E0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        q qVarM12931s0 = m12931s0(i10, true);
        if (qVarM12931s0.f11903o) {
            return false;
        }
        return m12869O0(qVarM12931s0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX INFO: renamed from: H0 */
    private boolean m12866H0(int i10, KeyEvent keyEvent) {
        boolean zM12869O0;
        InterfaceC3389F interfaceC3389F;
        if (this.f11815A != null) {
            return false;
        }
        boolean zMo13289f = true;
        q qVarM12931s0 = m12931s0(i10, true);
        if (i10 != 0 || (interfaceC3389F = this.f11864x) == null || !interfaceC3389F.mo13287d() || ViewConfiguration.get(this.f11857q).hasPermanentMenuKey()) {
            boolean z10 = qVarM12931s0.f11903o;
            if (z10 || qVarM12931s0.f11902n) {
                m12920b0(qVarM12931s0, true);
                zMo13289f = z10;
            } else if (qVarM12931s0.f11901m) {
                if (qVarM12931s0.f11906r) {
                    qVarM12931s0.f11901m = false;
                    zM12869O0 = m12869O0(qVarM12931s0, keyEvent);
                } else {
                    zM12869O0 = true;
                }
                if (zM12869O0) {
                    m12867L0(qVarM12931s0, keyEvent);
                } else {
                    zMo13289f = false;
                }
            } else {
                zMo13289f = false;
            }
        } else if (this.f11864x.mo13285b()) {
            zMo13289f = this.f11864x.mo13289f();
        } else if (this.f11838X || !m12869O0(qVarM12931s0, keyEvent)) {
            zMo13289f = false;
        } else {
            zMo13289f = this.f11864x.mo13290g();
        }
        if (zMo13289f) {
            AudioManager audioManager = (AudioManager) this.f11857q.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zMo13289f;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zMo13289f;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: L0 */
    private void m12867L0(q qVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (qVar.f11903o || this.f11838X) {
            return;
        }
        if (qVar.f11889a == 0 && (this.f11857q.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackM12933u0 = m12933u0();
        if (callbackM12933u0 != null && !callbackM12933u0.onMenuOpened(qVar.f11889a, qVar.f11898j)) {
            m12920b0(qVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f11857q.getSystemService("window");
        if (windowManager != null && m12869O0(qVar, keyEvent)) {
            ViewGroup viewGroup = qVar.f11895g;
            if (viewGroup != null && !qVar.f11905q) {
                View view = qVar.f11897i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                qVar.f11902n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, qVar.f11892d, qVar.f11893e, 1002, 8519680, -3);
                layoutParams2.gravity = qVar.f11891c;
                layoutParams2.windowAnimations = qVar.f11894f;
                windowManager.addView(qVar.f11895g, layoutParams2);
                qVar.f11903o = true;
                if (qVar.f11889a == 0) {
                    m12921c1();
                }
            }
            if (viewGroup == null) {
                if (!m12895x0(qVar) || qVar.f11895g == null) {
                    return;
                }
            } else if (qVar.f11905q && viewGroup.getChildCount() > 0) {
                qVar.f11895g.removeAllViews();
            }
            if (!m12894w0(qVar) || !qVar.m12962b()) {
                qVar.f11905q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = qVar.f11896h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            qVar.f11895g.setBackgroundResource(qVar.f11890b);
            ViewParent parent = qVar.f11896h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(qVar.f11896h);
            }
            qVar.f11895g.addView(qVar.f11896h, layoutParams3);
            if (!qVar.f11896h.hasFocus()) {
                qVar.f11896h.requestFocus();
            }
            i10 = -2;
            qVar.f11902n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, qVar.f11892d, qVar.f11893e, 1002, 8519680, -3);
            layoutParams4.gravity = qVar.f11891c;
            layoutParams4.windowAnimations = qVar.f11894f;
            windowManager.addView(qVar.f11895g, layoutParams4);
            qVar.f11903o = true;
            if (qVar.f11889a == 0) {
                m12921c1();
            }
        }
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m12868N0(q qVar, int i10, KeyEvent keyEvent, int i11) {
        C3361e c3361e;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((qVar.f11901m || m12869O0(qVar, keyEvent)) && (c3361e = qVar.f11898j) != null) {
            zPerformShortcut = c3361e.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.f11864x == null) {
            m12920b0(qVar, true);
        }
        return zPerformShortcut;
    }

    /* JADX INFO: renamed from: O0 */
    private boolean m12869O0(q qVar, KeyEvent keyEvent) {
        InterfaceC3389F interfaceC3389F;
        InterfaceC3389F interfaceC3389F2;
        InterfaceC3389F interfaceC3389F3;
        if (this.f11838X) {
            return false;
        }
        if (qVar.f11901m) {
            return true;
        }
        q qVar2 = this.f11834T;
        if (qVar2 != null && qVar2 != qVar) {
            m12920b0(qVar2, false);
        }
        Window.Callback callbackM12933u0 = m12933u0();
        if (callbackM12933u0 != null) {
            qVar.f11897i = callbackM12933u0.onCreatePanelView(qVar.f11889a);
        }
        int i10 = qVar.f11889a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (interfaceC3389F3 = this.f11864x) != null) {
            interfaceC3389F3.mo13286c();
        }
        if (qVar.f11897i == null) {
            if (z10) {
                m12907M0();
            }
            C3361e c3361e = qVar.f11898j;
            if (c3361e == null || qVar.f11906r) {
                if (c3361e == null && (!m12896y0(qVar) || qVar.f11898j == null)) {
                    return false;
                }
                if (z10 && this.f11864x != null) {
                    if (this.f11865y == null) {
                        this.f11865y = new f();
                    }
                    this.f11864x.mo13284a(qVar.f11898j, this.f11865y);
                }
                qVar.f11898j.m13197e0();
                if (!callbackM12933u0.onCreatePanelMenu(qVar.f11889a, qVar.f11898j)) {
                    qVar.m12963c(null);
                    if (z10 && (interfaceC3389F = this.f11864x) != null) {
                        interfaceC3389F.mo13284a(null, this.f11865y);
                    }
                    return false;
                }
                qVar.f11906r = false;
            }
            qVar.f11898j.m13197e0();
            Bundle bundle = qVar.f11907s;
            if (bundle != null) {
                qVar.f11898j.m13180Q(bundle);
                qVar.f11907s = null;
            }
            if (!callbackM12933u0.onPreparePanel(0, qVar.f11897i, qVar.f11898j)) {
                if (z10 && (interfaceC3389F2 = this.f11864x) != null) {
                    interfaceC3389F2.mo13284a(null, this.f11865y);
                }
                qVar.f11898j.m13195d0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            qVar.f11904p = z11;
            qVar.f11898j.setQwertyMode(z11);
            qVar.f11898j.m13195d0();
        }
        qVar.f11901m = true;
        qVar.f11902n = false;
        this.f11834T = qVar;
        return true;
    }

    /* JADX INFO: renamed from: P0 */
    private void m12870P0(boolean z10) {
        InterfaceC3389F interfaceC3389F = this.f11864x;
        if (interfaceC3389F == null || !interfaceC3389F.mo13287d() || (ViewConfiguration.get(this.f11857q).hasPermanentMenuKey() && !this.f11864x.mo13288e())) {
            q qVarM12931s0 = m12931s0(0, true);
            qVarM12931s0.f11905q = true;
            m12920b0(qVarM12931s0, false);
            m12867L0(qVarM12931s0, null);
            return;
        }
        Window.Callback callbackM12933u0 = m12933u0();
        if (this.f11864x.mo13285b() && z10) {
            this.f11864x.mo13289f();
            if (this.f11838X) {
                return;
            }
            callbackM12933u0.onPanelClosed(108, m12931s0(0, true).f11898j);
            return;
        }
        if (callbackM12933u0 == null || this.f11838X) {
            return;
        }
        if (this.f11846f0 && (this.f11847g0 & 1) != 0) {
            this.f11858r.getDecorView().removeCallbacks(this.f11848h0);
            this.f11848h0.run();
        }
        q qVarM12931s1 = m12931s0(0, true);
        C3361e c3361e = qVarM12931s1.f11898j;
        if (c3361e == null || qVarM12931s1.f11906r || !callbackM12933u0.onPreparePanel(0, qVarM12931s1.f11897i, c3361e)) {
            return;
        }
        callbackM12933u0.onMenuOpened(108, qVarM12931s1.f11898j);
        this.f11864x.mo13290g();
    }

    /* JADX INFO: renamed from: Q0 */
    private int m12871Q0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    /* JADX INFO: renamed from: R */
    private boolean m12872R(boolean z10) {
        return m12873S(z10, true);
    }

    /* JADX INFO: renamed from: S */
    private boolean m12873S(boolean z10, boolean z11) {
        if (this.f11838X) {
            return false;
        }
        int iM12877W = m12877W();
        int iM12899B0 = m12899B0(this.f11857q, iM12877W);
        C0903h c0903hM12911V = Build.VERSION.SDK_INT < 33 ? m12911V(this.f11857q) : null;
        if (!z11 && c0903hM12911V != null) {
            c0903hM12911V = m12930r0(this.f11857q.getResources().getConfiguration());
        }
        boolean zM12882b1 = m12882b1(iM12899B0, c0903hM12911V, z10);
        if (iM12877W == 0) {
            m12892q0(this.f11857q).m12959e();
        } else {
            n nVar = this.f11844d0;
            if (nVar != null) {
                nVar.m12958a();
            }
        }
        if (iM12877W == 3) {
            m12891p0(this.f11857q).m12959e();
            return zM12882b1;
        }
        n nVar2 = this.f11845e0;
        if (nVar2 != null) {
            nVar2.m12958a();
        }
        return zM12882b1;
    }

    /* JADX INFO: renamed from: T */
    private void m12874T() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f11822H.findViewById(R.id.content);
        View decorView = this.f11858r.getDecorView();
        contentFrameLayout.m13384a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f11857q.obtainStyledAttributes(AbstractC6399j.f24651y0);
        typedArrayObtainStyledAttributes.getValue(AbstractC6399j.f24467K0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(AbstractC6399j.f24471L0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24459I0)) {
            typedArrayObtainStyledAttributes.getValue(AbstractC6399j.f24459I0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24463J0)) {
            typedArrayObtainStyledAttributes.getValue(AbstractC6399j.f24463J0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24450G0)) {
            typedArrayObtainStyledAttributes.getValue(AbstractC6399j.f24450G0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24455H0)) {
            typedArrayObtainStyledAttributes.getValue(AbstractC6399j.f24455H0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* JADX INFO: renamed from: U */
    private void m12875U(Window window) {
        if (this.f11858r != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof l) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        l lVar = new l(callback);
        this.f11859s = lVar;
        window.setCallback(lVar);
        C3419Z c3419zM13660u = C3419Z.m13660u(this.f11857q, null, f11813r0);
        Drawable drawableM13669h = c3419zM13660u.m13669h(0);
        if (drawableM13669h != null) {
            window.setBackgroundDrawable(drawableM13669h);
        }
        c3419zM13660u.m13682x();
        this.f11858r = window;
        if (Build.VERSION.SDK_INT < 33 || this.f11854n0 != null) {
            return;
        }
        mo12843M(null);
    }

    /* JADX INFO: renamed from: U0 */
    private boolean m12876U0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f11858r.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* JADX INFO: renamed from: W */
    private int m12877W() {
        int i10 = this.f11840Z;
        return i10 != -100 ? i10 : AbstractC3328f.m12830o();
    }

    /* JADX INFO: renamed from: Y0 */
    private void m12878Y0() {
        if (this.f11821G) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m12879Z() {
        n nVar = this.f11844d0;
        if (nVar != null) {
            nVar.m12958a();
        }
        n nVar2 = this.f11845e0;
        if (nVar2 != null) {
            nVar2.m12958a();
        }
    }

    /* JADX INFO: renamed from: Z0 */
    private AbstractActivityC3325c m12880Z0() {
        for (Context baseContext = this.f11857q; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AbstractActivityC3325c) {
                return (AbstractActivityC3325c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a1 */
    private void m12881a1(Configuration configuration) {
        Activity activity = (Activity) this.f11856p;
        if (activity instanceof InterfaceC3752m) {
            if (((InterfaceC3752m) activity).getLifecycle().mo16259b().m16270b(AbstractC3745f.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f11837W || this.f11838X) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX INFO: renamed from: b1 */
    private boolean m12882b1(int i10, C0903h c0903h, boolean z10) {
        boolean z11;
        Configuration configurationM12883c0 = m12883c0(this.f11857q, i10, c0903h, null, false);
        int iM12890o0 = m12890o0(this.f11857q);
        Configuration configuration = this.f11839Y;
        if (configuration == null) {
            configuration = this.f11857q.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationM12883c0.uiMode & 48;
        C0903h c0903hM12930r0 = m12930r0(configuration);
        C0903h c0903hM12930r1 = c0903h == null ? null : m12930r0(configurationM12883c0);
        int i13 = i11 != i12 ? UserVerificationMethods.USER_VERIFY_NONE : 0;
        if (c0903hM12930r1 != null && !c0903hM12930r0.equals(c0903hM12930r1)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iM12890o0) & i13) != 0 && z10 && this.f11836V && (f11814s0 || this.f11837W)) {
            Object obj = this.f11856p;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i13 & 8192) != 0) {
                    ((Activity) this.f11856p).getWindow().getDecorView().setLayoutDirection(configurationM12883c0.getLayoutDirection());
                }
                AbstractC3537a.m14454u((Activity) this.f11856p);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            m12885d1(i12, c0903hM12930r1, (i13 & iM12890o0) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f11856p;
            if (obj2 instanceof AbstractActivityC3325c) {
                if ((i13 & UserVerificationMethods.USER_VERIFY_NONE) != 0) {
                    ((AbstractActivityC3325c) obj2).m12815w(i10);
                }
                if ((i13 & 4) != 0) {
                    ((AbstractActivityC3325c) this.f11856p).m12814v(c0903h);
                }
            }
        }
        if (c0903hM12930r1 != null) {
            m12909S0(m12930r0(this.f11857q.getResources().getConfiguration()));
        }
        return z12;
    }

    /* JADX INFO: renamed from: c0 */
    private Configuration m12883c0(Context context, int i10, C0903h c0903h, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (c0903h != null) {
            m12908R0(configuration2, c0903h);
        }
        return configuration2;
    }

    /* JADX INFO: renamed from: d0 */
    private ViewGroup m12884d0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f11857q.obtainStyledAttributes(AbstractC6399j.f24651y0);
        if (!typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24435D0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24475M0, false)) {
            mo12839H(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24435D0, false)) {
            mo12839H(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24440E0, false)) {
            mo12839H(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24445F0, false)) {
            mo12839H(10);
        }
        this.f11830P = typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24656z0, false);
        typedArrayObtainStyledAttributes.recycle();
        m12888k0();
        this.f11858r.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f11857q);
        if (this.f11831Q) {
            viewGroup = this.f11829O ? (ViewGroup) layoutInflaterFrom.inflate(AbstractC6396g.f24398o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(AbstractC6396g.f24397n, (ViewGroup) null);
        } else if (this.f11830P) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(AbstractC6396g.f24389f, (ViewGroup) null);
            this.f11828N = false;
            this.f11827M = false;
        } else if (this.f11827M) {
            TypedValue typedValue = new TypedValue();
            this.f11857q.getTheme().resolveAttribute(AbstractC6390a.f24271d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C3349d(this.f11857q, typedValue.resourceId) : this.f11857q).inflate(AbstractC6396g.f24399p, (ViewGroup) null);
            InterfaceC3389F interfaceC3389F = (InterfaceC3389F) viewGroup.findViewById(AbstractC6395f.f24373p);
            this.f11864x = interfaceC3389F;
            interfaceC3389F.setWindowCallback(m12933u0());
            if (this.f11828N) {
                this.f11864x.mo13291h(109);
            }
            if (this.f11825K) {
                this.f11864x.mo13291h(2);
            }
            if (this.f11826L) {
                this.f11864x.mo13291h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f11827M + ", windowActionBarOverlay: " + this.f11828N + ", android:windowIsFloating: " + this.f11830P + ", windowActionModeOverlay: " + this.f11829O + ", windowNoTitle: " + this.f11831Q + " }");
        }
        AbstractC1618W.m6128u0(viewGroup, new b());
        if (this.f11864x == null) {
            this.f11823I = (TextView) viewGroup.findViewById(AbstractC6395f.f24354B);
        }
        AbstractC3433g0.m13741c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(AbstractC6395f.f24359b);
        ViewGroup viewGroup2 = (ViewGroup) this.f11858r.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f11858r.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    /* JADX INFO: renamed from: d1 */
    private void m12885d1(int i10, C0903h c0903h, boolean z10, Configuration configuration) {
        Resources resources = this.f11857q.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (c0903h != null) {
            m12908R0(configuration2, c0903h);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = this.f11841a0;
        if (i11 != 0) {
            this.f11857q.setTheme(i11);
            this.f11857q.getTheme().applyStyle(this.f11841a0, true);
        }
        if (z10 && (this.f11856p instanceof Activity)) {
            m12881a1(configuration2);
        }
    }

    /* JADX INFO: renamed from: f1 */
    private void m12886f1(View view) {
        view.setBackgroundColor((AbstractC1618W.m6069I(view) & 8192) != 0 ? AbstractC9471b.m40255d(this.f11857q, AbstractC6392c.f24296b) : AbstractC9471b.m40255d(this.f11857q, AbstractC6392c.f24295a));
    }

    /* JADX INFO: renamed from: j0 */
    private void m12887j0() {
        if (this.f11821G) {
            return;
        }
        this.f11822H = m12884d0();
        CharSequence charSequenceM12932t0 = m12932t0();
        if (!TextUtils.isEmpty(charSequenceM12932t0)) {
            InterfaceC3389F interfaceC3389F = this.f11864x;
            if (interfaceC3389F != null) {
                interfaceC3389F.setWindowTitle(charSequenceM12932t0);
            } else if (m12907M0() != null) {
                m12907M0().mo12785s(charSequenceM12932t0);
            } else {
                TextView textView = this.f11823I;
                if (textView != null) {
                    textView.setText(charSequenceM12932t0);
                }
            }
        }
        m12874T();
        m12906K0(this.f11822H);
        this.f11821G = true;
        q qVarM12931s0 = m12931s0(0, false);
        if (this.f11838X) {
            return;
        }
        if (qVarM12931s0 == null || qVarM12931s0.f11898j == null) {
            m12897z0(108);
        }
    }

    /* JADX INFO: renamed from: k0 */
    private void m12888k0() {
        if (this.f11858r == null) {
            Object obj = this.f11856p;
            if (obj instanceof Activity) {
                m12875U(((Activity) obj).getWindow());
            }
        }
        if (this.f11858r == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* JADX INFO: renamed from: m0 */
    private static Configuration m12889m0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            i.m12943a(configuration, configuration2, configuration3);
            int i14 = configuration.touchscreen;
            int i15 = configuration2.touchscreen;
            if (i14 != i15) {
                configuration3.touchscreen = i15;
            }
            int i16 = configuration.keyboard;
            int i17 = configuration2.keyboard;
            if (i16 != i17) {
                configuration3.keyboard = i17;
            }
            int i18 = configuration.keyboardHidden;
            int i19 = configuration2.keyboardHidden;
            if (i18 != i19) {
                configuration3.keyboardHidden = i19;
            }
            int i20 = configuration.navigation;
            int i21 = configuration2.navigation;
            if (i20 != i21) {
                configuration3.navigation = i21;
            }
            int i22 = configuration.navigationHidden;
            int i23 = configuration2.navigationHidden;
            if (i22 != i23) {
                configuration3.navigationHidden = i23;
            }
            int i24 = configuration.orientation;
            int i25 = configuration2.orientation;
            if (i24 != i25) {
                configuration3.orientation = i25;
            }
            int i26 = configuration.screenLayout & 15;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 15)) {
                configuration3.screenLayout |= i27 & 15;
            }
            int i28 = configuration.screenLayout & JfifUtil.MARKER_SOFn;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & JfifUtil.MARKER_SOFn)) {
                configuration3.screenLayout |= i29 & JfifUtil.MARKER_SOFn;
            }
            int i30 = configuration.screenLayout & 48;
            int i31 = configuration2.screenLayout;
            if (i30 != (i31 & 48)) {
                configuration3.screenLayout |= i31 & 48;
            }
            int i32 = configuration.screenLayout & 768;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & 768)) {
                configuration3.screenLayout |= i33 & 768;
            }
            j.m12947a(configuration, configuration2, configuration3);
            int i34 = configuration.uiMode & 15;
            int i35 = configuration2.uiMode;
            if (i34 != (i35 & 15)) {
                configuration3.uiMode |= i35 & 15;
            }
            int i36 = configuration.uiMode & 48;
            int i37 = configuration2.uiMode;
            if (i36 != (i37 & 48)) {
                configuration3.uiMode |= i37 & 48;
            }
            int i38 = configuration.screenWidthDp;
            int i39 = configuration2.screenWidthDp;
            if (i38 != i39) {
                configuration3.screenWidthDp = i39;
            }
            int i40 = configuration.screenHeightDp;
            int i41 = configuration2.screenHeightDp;
            if (i40 != i41) {
                configuration3.screenHeightDp = i41;
            }
            int i42 = configuration.smallestScreenWidthDp;
            int i43 = configuration2.smallestScreenWidthDp;
            if (i42 != i43) {
                configuration3.smallestScreenWidthDp = i43;
            }
            int i44 = configuration.densityDpi;
            int i45 = configuration2.densityDpi;
            if (i44 != i45) {
                configuration3.densityDpi = i45;
            }
        }
        return configuration3;
    }

    /* JADX INFO: renamed from: o0 */
    private int m12890o0(Context context) {
        if (!this.f11843c0 && (this.f11856p instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f11856p.getClass()), 269221888);
                if (activityInfo != null) {
                    this.f11842b0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f11842b0 = 0;
            }
        }
        this.f11843c0 = true;
        return this.f11842b0;
    }

    /* JADX INFO: renamed from: p0 */
    private n m12891p0(Context context) {
        if (this.f11845e0 == null) {
            this.f11845e0 = new m(context);
        }
        return this.f11845e0;
    }

    /* JADX INFO: renamed from: q0 */
    private n m12892q0(Context context) {
        if (this.f11844d0 == null) {
            this.f11844d0 = new o(C3344v.m13007a(context));
        }
        return this.f11844d0;
    }

    /* JADX INFO: renamed from: v0 */
    private void m12893v0() {
        m12887j0();
        if (this.f11827M && this.f11861u == null) {
            Object obj = this.f11856p;
            if (obj instanceof Activity) {
                this.f11861u = new C3345w((Activity) this.f11856p, this.f11828N);
            } else if (obj instanceof Dialog) {
                this.f11861u = new C3345w((Dialog) this.f11856p);
            }
            AbstractC3323a abstractC3323a = this.f11861u;
            if (abstractC3323a != null) {
                abstractC3323a.mo12783q(this.f11849i0);
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    private boolean m12894w0(q qVar) {
        View view = qVar.f11897i;
        if (view != null) {
            qVar.f11896h = view;
            return true;
        }
        if (qVar.f11898j == null) {
            return false;
        }
        if (this.f11866z == null) {
            this.f11866z = new r();
        }
        View view2 = (View) qVar.m12961a(this.f11866z);
        qVar.f11896h = view2;
        return view2 != null;
    }

    /* JADX INFO: renamed from: x0 */
    private boolean m12895x0(q qVar) {
        qVar.m12964d(m12929n0());
        qVar.f11895g = new p(qVar.f11900l);
        qVar.f11891c = 81;
        return true;
    }

    /* JADX INFO: renamed from: y0 */
    private boolean m12896y0(q qVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f11857q;
        int i10 = qVar.f11889a;
        if ((i10 == 0 || i10 == 108) && this.f11864x != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(AbstractC6390a.f24271d, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(AbstractC6390a.f24272e, typedValue, true);
            } else {
                theme.resolveAttribute(AbstractC6390a.f24272e, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                C3349d c3349d = new C3349d(context, 0);
                c3349d.getTheme().setTo(themeNewTheme);
                context = c3349d;
            }
        }
        C3361e c3361e = new C3361e(context);
        c3361e.mo13182S(this);
        qVar.m12963c(c3361e);
        return true;
    }

    /* JADX INFO: renamed from: z0 */
    private void m12897z0(int i10) {
        this.f11847g0 = (1 << i10) | this.f11847g0;
        if (this.f11846f0) {
            return;
        }
        AbstractC1618W.m6088a0(this.f11858r.getDecorView(), this.f11848h0);
        this.f11846f0 = true;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: A */
    public void mo12834A(Bundle bundle) {
        m12887j0();
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m12898A0() {
        return this.f11820F;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: B */
    public void mo12835B() {
        AbstractC3323a abstractC3323aMo12854t = mo12854t();
        if (abstractC3323aMo12854t != null) {
            abstractC3323aMo12854t.mo12784r(true);
        }
    }

    /* JADX INFO: renamed from: B0 */
    int m12899B0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return m12892q0(context).mo12956c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return m12891p0(context).mo12956c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: C0 */
    boolean m12900C0() {
        boolean z10 = this.f11835U;
        this.f11835U = false;
        q qVarM12931s0 = m12931s0(0, false);
        if (qVarM12931s0 != null && qVarM12931s0.f11903o) {
            if (!z10) {
                m12920b0(qVarM12931s0, true);
            }
            return true;
        }
        AbstractC3347b abstractC3347b = this.f11815A;
        if (abstractC3347b != null) {
            abstractC3347b.mo13036c();
            return true;
        }
        AbstractC3323a abstractC3323aMo12854t = mo12854t();
        return abstractC3323aMo12854t != null && abstractC3323aMo12854t.mo12773g();
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: D */
    public void mo12837D() {
        m12873S(true, false);
    }

    /* JADX INFO: renamed from: D0 */
    boolean m12901D0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.f11835U = (keyEvent.getFlags() & 128) != 0;
        } else if (i10 == 82) {
            m12865E0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: E */
    public void mo12838E() {
        AbstractC3323a abstractC3323aMo12854t = mo12854t();
        if (abstractC3323aMo12854t != null) {
            abstractC3323aMo12854t.mo12784r(false);
        }
    }

    /* JADX INFO: renamed from: F0 */
    boolean m12902F0(int i10, KeyEvent keyEvent) {
        AbstractC3323a abstractC3323aMo12854t = mo12854t();
        if (abstractC3323aMo12854t != null && abstractC3323aMo12854t.mo12780n(i10, keyEvent)) {
            return true;
        }
        q qVar = this.f11834T;
        if (qVar != null && m12868N0(qVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            q qVar2 = this.f11834T;
            if (qVar2 != null) {
                qVar2.f11902n = true;
            }
            return true;
        }
        if (this.f11834T == null) {
            q qVarM12931s0 = m12931s0(0, true);
            m12869O0(qVarM12931s0, keyEvent);
            boolean zM12868N0 = m12868N0(qVarM12931s0, keyEvent.getKeyCode(), keyEvent, 1);
            qVarM12931s0.f11901m = false;
            if (zM12868N0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G0 */
    boolean m12903G0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                m12866H0(0, keyEvent);
                return true;
            }
        } else if (m12900C0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: H */
    public boolean mo12839H(int i10) {
        int iM12871Q0 = m12871Q0(i10);
        if (this.f11831Q && iM12871Q0 == 108) {
            return false;
        }
        if (this.f11827M && iM12871Q0 == 1) {
            this.f11827M = false;
        }
        if (iM12871Q0 == 1) {
            m12878Y0();
            this.f11831Q = true;
            return true;
        }
        if (iM12871Q0 == 2) {
            m12878Y0();
            this.f11825K = true;
            return true;
        }
        if (iM12871Q0 == 5) {
            m12878Y0();
            this.f11826L = true;
            return true;
        }
        if (iM12871Q0 == 10) {
            m12878Y0();
            this.f11829O = true;
            return true;
        }
        if (iM12871Q0 == 108) {
            m12878Y0();
            this.f11827M = true;
            return true;
        }
        if (iM12871Q0 != 109) {
            return this.f11858r.requestFeature(iM12871Q0);
        }
        m12878Y0();
        this.f11828N = true;
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: I */
    public void mo12840I(int i10) {
        m12887j0();
        ViewGroup viewGroup = (ViewGroup) this.f11822H.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f11857q).inflate(i10, viewGroup);
        this.f11859s.m12952c(this.f11858r.getCallback());
    }

    /* JADX INFO: renamed from: I0 */
    void m12904I0(int i10) {
        AbstractC3323a abstractC3323aMo12854t;
        if (i10 != 108 || (abstractC3323aMo12854t = mo12854t()) == null) {
            return;
        }
        abstractC3323aMo12854t.mo12774h(true);
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: J */
    public void mo12841J(View view) {
        m12887j0();
        ViewGroup viewGroup = (ViewGroup) this.f11822H.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f11859s.m12952c(this.f11858r.getCallback());
    }

    /* JADX INFO: renamed from: J0 */
    void m12905J0(int i10) {
        if (i10 == 108) {
            AbstractC3323a abstractC3323aMo12854t = mo12854t();
            if (abstractC3323aMo12854t != null) {
                abstractC3323aMo12854t.mo12774h(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            q qVarM12931s0 = m12931s0(i10, true);
            if (qVarM12931s0.f11903o) {
                m12920b0(qVarM12931s0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: K */
    public void mo12842K(View view, ViewGroup.LayoutParams layoutParams) {
        m12887j0();
        ViewGroup viewGroup = (ViewGroup) this.f11822H.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f11859s.m12952c(this.f11858r.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: M */
    public void mo12843M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.mo12843M(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f11854n0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f11855o0) != null) {
            k.m12950c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f11855o0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f11856p;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f11854n0 = onBackInvokedDispatcher;
            } else {
                this.f11854n0 = k.m12948a((Activity) this.f11856p);
            }
        } else {
            this.f11854n0 = onBackInvokedDispatcher;
        }
        m12921c1();
    }

    /* JADX INFO: renamed from: M0 */
    final AbstractC3323a m12907M0() {
        return this.f11861u;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: N */
    public void mo12844N(int i10) {
        this.f11841a0 = i10;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: O */
    public final void mo12845O(CharSequence charSequence) {
        this.f11863w = charSequence;
        InterfaceC3389F interfaceC3389F = this.f11864x;
        if (interfaceC3389F != null) {
            interfaceC3389F.setWindowTitle(charSequence);
            return;
        }
        if (m12907M0() != null) {
            m12907M0().mo12785s(charSequence);
            return;
        }
        TextView textView = this.f11823I;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: R0 */
    void m12908R0(Configuration configuration, C0903h c0903h) {
        i.m12946d(configuration, c0903h);
    }

    /* JADX INFO: renamed from: S0 */
    void m12909S0(C0903h c0903h) {
        i.m12945c(c0903h);
    }

    /* JADX INFO: renamed from: T0 */
    final boolean m12910T0() {
        ViewGroup viewGroup;
        return this.f11821G && (viewGroup = this.f11822H) != null && viewGroup.isLaidOut();
    }

    /* JADX INFO: renamed from: V */
    C0903h m12911V(Context context) {
        C0903h c0903hM12832s;
        if (Build.VERSION.SDK_INT >= 33 || (c0903hM12832s = AbstractC3328f.m12832s()) == null) {
            return null;
        }
        C0903h c0903hM12930r0 = m12930r0(context.getApplicationContext().getResources().getConfiguration());
        C0903h c0903hM13004b = AbstractC3342t.m13004b(c0903hM12832s, c0903hM12930r0);
        return c0903hM13004b.m3453e() ? c0903hM12930r0 : c0903hM13004b;
    }

    /* JADX INFO: renamed from: V0 */
    boolean m12912V0() {
        if (this.f11854n0 == null) {
            return false;
        }
        q qVarM12931s0 = m12931s0(0, false);
        return (qVarM12931s0 != null && qVarM12931s0.f11903o) || this.f11815A != null;
    }

    /* JADX INFO: renamed from: W0 */
    public AbstractC3347b m12913W0(AbstractC3347b.a aVar) {
        InterfaceC3326d interfaceC3326d;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC3347b abstractC3347b = this.f11815A;
        if (abstractC3347b != null) {
            abstractC3347b.mo13036c();
        }
        g gVar = new g(aVar);
        AbstractC3323a abstractC3323aMo12854t = mo12854t();
        if (abstractC3323aMo12854t != null) {
            AbstractC3347b abstractC3347bMo12786t = abstractC3323aMo12854t.mo12786t(gVar);
            this.f11815A = abstractC3347bMo12786t;
            if (abstractC3347bMo12786t != null && (interfaceC3326d = this.f11860t) != null) {
                interfaceC3326d.mo12807b(abstractC3347bMo12786t);
            }
        }
        if (this.f11815A == null) {
            this.f11815A = m12915X0(gVar);
        }
        m12921c1();
        return this.f11815A;
    }

    /* JADX INFO: renamed from: X */
    void m12914X(int i10, q qVar, Menu menu) {
        if (menu == null) {
            if (qVar == null && i10 >= 0) {
                q[] qVarArr = this.f11833S;
                if (i10 < qVarArr.length) {
                    qVar = qVarArr[i10];
                }
            }
            if (qVar != null) {
                menu = qVar.f11898j;
            }
        }
        if ((qVar == null || qVar.f11903o) && !this.f11838X) {
            this.f11859s.m12953d(this.f11858r.getCallback(), i10, menu);
        }
    }

    /* JADX INFO: renamed from: X0 */
    AbstractC3347b m12915X0(AbstractC3347b.a aVar) {
        AbstractC3347b abstractC3347bMo12810e;
        Context c3349d;
        InterfaceC3326d interfaceC3326d;
        m12927i0();
        AbstractC3347b abstractC3347b = this.f11815A;
        if (abstractC3347b != null) {
            abstractC3347b.mo13036c();
        }
        if (!(aVar instanceof g)) {
            aVar = new g(aVar);
        }
        InterfaceC3326d interfaceC3326d2 = this.f11860t;
        if (interfaceC3326d2 == null || this.f11838X) {
            abstractC3347bMo12810e = null;
        } else {
            try {
                abstractC3347bMo12810e = interfaceC3326d2.mo12810e(aVar);
            } catch (AbstractMethodError unused) {
                abstractC3347bMo12810e = null;
            }
        }
        if (abstractC3347bMo12810e != null) {
            this.f11815A = abstractC3347bMo12810e;
        } else {
            if (this.f11816B == null) {
                if (this.f11830P) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f11857q.getTheme();
                    theme.resolveAttribute(AbstractC6390a.f24271d, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f11857q.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        c3349d = new C3349d(this.f11857q, 0);
                        c3349d.getTheme().setTo(themeNewTheme);
                    } else {
                        c3349d = this.f11857q;
                    }
                    this.f11816B = new ActionBarContextView(c3349d);
                    PopupWindow popupWindow = new PopupWindow(c3349d, (AttributeSet) null, AbstractC6390a.f24273f);
                    this.f11817C = popupWindow;
                    AbstractC3575h.m14768b(popupWindow, 2);
                    this.f11817C.setContentView(this.f11816B);
                    this.f11817C.setWidth(-1);
                    c3349d.getTheme().resolveAttribute(AbstractC6390a.f24269b, typedValue, true);
                    this.f11816B.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, c3349d.getResources().getDisplayMetrics()));
                    this.f11817C.setHeight(-2);
                    this.f11818D = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f11822H.findViewById(AbstractC6395f.f24365h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m12929n0()));
                        this.f11816B = (ActionBarContextView) viewStubCompat.m13655a();
                    }
                }
            }
            if (this.f11816B != null) {
                m12927i0();
                this.f11816B.m13272k();
                C3350e c3350e = new C3350e(this.f11816B.getContext(), this.f11816B, aVar, this.f11817C == null);
                if (aVar.mo12938b(c3350e, c3350e.mo13038e())) {
                    c3350e.mo13042k();
                    this.f11816B.m13270h(c3350e);
                    this.f11815A = c3350e;
                    if (m12910T0()) {
                        this.f11816B.setAlpha(0.0f);
                        C1633f0 c1633f0M6281b = AbstractC1618W.m6095e(this.f11816B).m6281b(1.0f);
                        this.f11819E = c1633f0M6281b;
                        c1633f0M6281b.m6286g(new e());
                    } else {
                        this.f11816B.setAlpha(1.0f);
                        this.f11816B.setVisibility(0);
                        if (this.f11816B.getParent() instanceof View) {
                            AbstractC1618W.m6098f0((View) this.f11816B.getParent());
                        }
                    }
                    if (this.f11817C != null) {
                        this.f11858r.getDecorView().post(this.f11818D);
                    }
                } else {
                    this.f11815A = null;
                }
            }
        }
        AbstractC3347b abstractC3347b2 = this.f11815A;
        if (abstractC3347b2 != null && (interfaceC3326d = this.f11860t) != null) {
            interfaceC3326d.mo12807b(abstractC3347b2);
        }
        m12921c1();
        return this.f11815A;
    }

    /* JADX INFO: renamed from: Y */
    void m12916Y(C3361e c3361e) {
        if (this.f11832R) {
            return;
        }
        this.f11832R = true;
        this.f11864x.mo13292i();
        Window.Callback callbackM12933u0 = m12933u0();
        if (callbackM12933u0 != null && !this.f11838X) {
            callbackM12933u0.onPanelClosed(108, c3361e);
        }
        this.f11832R = false;
    }

    @Override // androidx.appcompat.view.menu.C3361e.a
    /* JADX INFO: renamed from: a */
    public boolean mo12917a(C3361e c3361e, MenuItem menuItem) {
        q qVarM12928l0;
        Window.Callback callbackM12933u0 = m12933u0();
        if (callbackM12933u0 == null || this.f11838X || (qVarM12928l0 = m12928l0(c3361e.mo13168D())) == null) {
            return false;
        }
        return callbackM12933u0.onMenuItemSelected(qVarM12928l0.f11889a, menuItem);
    }

    /* JADX INFO: renamed from: a0 */
    void m12918a0(int i10) {
        m12920b0(m12931s0(i10, true), true);
    }

    @Override // androidx.appcompat.view.menu.C3361e.a
    /* JADX INFO: renamed from: b */
    public void mo12919b(C3361e c3361e) {
        m12870P0(true);
    }

    /* JADX INFO: renamed from: b0 */
    void m12920b0(q qVar, boolean z10) {
        ViewGroup viewGroup;
        InterfaceC3389F interfaceC3389F;
        if (z10 && qVar.f11889a == 0 && (interfaceC3389F = this.f11864x) != null && interfaceC3389F.mo13285b()) {
            m12916Y(qVar.f11898j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f11857q.getSystemService("window");
        if (windowManager != null && qVar.f11903o && (viewGroup = qVar.f11895g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                m12914X(qVar.f11889a, qVar, null);
            }
        }
        qVar.f11901m = false;
        qVar.f11902n = false;
        qVar.f11903o = false;
        qVar.f11896h = null;
        qVar.f11905q = true;
        if (this.f11834T == qVar) {
            this.f11834T = null;
        }
        if (qVar.f11889a == 0) {
            m12921c1();
        }
    }

    /* JADX INFO: renamed from: c1 */
    void m12921c1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zM12912V0 = m12912V0();
            if (zM12912V0 && this.f11855o0 == null) {
                this.f11855o0 = k.m12949b(this.f11854n0, this);
            } else {
                if (zM12912V0 || (onBackInvokedCallback = this.f11855o0) == null) {
                    return;
                }
                k.m12950c(this.f11854n0, onBackInvokedCallback);
                this.f11855o0 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: e */
    public void mo12846e(View view, ViewGroup.LayoutParams layoutParams) {
        m12887j0();
        ((ViewGroup) this.f11822H.findViewById(R.id.content)).addView(view, layoutParams);
        this.f11859s.m12952c(this.f11858r.getCallback());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e0 */
    public View m12922e0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        if (this.f11852l0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f11857q.obtainStyledAttributes(AbstractC6399j.f24651y0);
            String string = typedArrayObtainStyledAttributes.getString(AbstractC6399j.f24430C0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f11852l0 = new C3339q();
            } else {
                try {
                    this.f11852l0 = (C3339q) this.f11857q.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f11852l0 = new C3339q();
                }
            }
        }
        boolean z11 = f11812q0;
        boolean zM12876U0 = false;
        if (z11) {
            if (this.f11853m0 == null) {
                this.f11853m0 = new C3341s();
            }
            if (this.f11853m0.m13002a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zM12876U0 = m12876U0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zM12876U0 = true;
                }
                z10 = zM12876U0;
            }
        } else {
            z10 = zM12876U0;
        }
        return this.f11852l0.m12995r(view, str, context, attributeSet, z10, z11, true, C3431f0.m13738c());
    }

    /* JADX INFO: renamed from: e1 */
    final int m12923e1(C1669x0 c1669x0, Rect rect) {
        int iM6406l;
        boolean z10;
        boolean z11;
        if (c1669x0 != null) {
            iM6406l = c1669x0.m6406l();
        } else {
            iM6406l = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f11816B;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11816B.getLayoutParams();
            boolean z12 = true;
            if (this.f11816B.isShown()) {
                if (this.f11850j0 == null) {
                    this.f11850j0 = new Rect();
                    this.f11851k0 = new Rect();
                }
                Rect rect2 = this.f11850j0;
                Rect rect3 = this.f11851k0;
                if (c1669x0 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c1669x0.m6404j(), c1669x0.m6406l(), c1669x0.m6405k(), c1669x0.m6403i());
                }
                AbstractC3433g0.m13739a(this.f11822H, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                C1669x0 c1669x0M6064D = AbstractC1618W.m6064D(this.f11822H);
                int iM6404j = c1669x0M6064D == null ? 0 : c1669x0M6064D.m6404j();
                int iM6405k = c1669x0M6064D == null ? 0 : c1669x0M6064D.m6405k();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.f11824J != null) {
                    View view = this.f11824J;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iM6404j || marginLayoutParams2.rightMargin != iM6405k) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iM6404j;
                            marginLayoutParams2.rightMargin = iM6405k;
                            this.f11824J.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f11857q);
                    this.f11824J = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM6404j;
                    layoutParams.rightMargin = iM6405k;
                    this.f11822H.addView(this.f11824J, -1, layoutParams);
                }
                View view3 = this.f11824J;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    m12886f1(this.f11824J);
                }
                if (!this.f11829O && z12) {
                    iM6406l = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f11816B.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f11824J;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iM6406l;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: f */
    public boolean mo12847f() {
        return m12872R(true);
    }

    /* JADX INFO: renamed from: f0 */
    void m12924f0() {
        C3361e c3361e;
        InterfaceC3389F interfaceC3389F = this.f11864x;
        if (interfaceC3389F != null) {
            interfaceC3389F.mo13292i();
        }
        if (this.f11817C != null) {
            this.f11858r.getDecorView().removeCallbacks(this.f11818D);
            if (this.f11817C.isShowing()) {
                try {
                    this.f11817C.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f11817C = null;
        }
        m12927i0();
        q qVarM12931s0 = m12931s0(0, false);
        if (qVarM12931s0 == null || (c3361e = qVarM12931s0.f11898j) == null) {
            return;
        }
        c3361e.close();
    }

    /* JADX INFO: renamed from: g0 */
    boolean m12925g0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f11856p;
        if (((obj instanceof AbstractC1658s.a) || (obj instanceof AbstractDialogC3338p)) && (decorView = this.f11858r.getDecorView()) != null && AbstractC1658s.m6372a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f11859s.m12951b(this.f11858r.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m12901D0(keyCode, keyEvent) : m12903G0(keyCode, keyEvent);
    }

    /* JADX INFO: renamed from: h0 */
    void m12926h0(int i10) {
        q qVarM12931s0;
        q qVarM12931s1 = m12931s0(i10, true);
        if (qVarM12931s1.f11898j != null) {
            Bundle bundle = new Bundle();
            qVarM12931s1.f11898j.m13181R(bundle);
            if (bundle.size() > 0) {
                qVarM12931s1.f11907s = bundle;
            }
            qVarM12931s1.f11898j.m13197e0();
            qVarM12931s1.f11898j.clear();
        }
        qVarM12931s1.f11906r = true;
        qVarM12931s1.f11905q = true;
        if ((i10 != 108 && i10 != 0) || this.f11864x == null || (qVarM12931s0 = m12931s0(0, false)) == null) {
            return;
        }
        qVarM12931s0.f11901m = false;
        m12869O0(qVarM12931s0, null);
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: i */
    public Context mo12849i(Context context) {
        LayoutInflaterFactory2C3330h layoutInflaterFactory2C3330h;
        Context context2;
        this.f11836V = true;
        int iM12899B0 = m12899B0(context, m12877W());
        if (AbstractC3328f.m12833w(context)) {
            AbstractC3328f.m12823Q(context);
        }
        C0903h c0903hM12911V = m12911V(context);
        if (context instanceof ContextThemeWrapper) {
            layoutInflaterFactory2C3330h = this;
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(layoutInflaterFactory2C3330h.m12883c0(context2, iM12899B0, c0903hM12911V, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            layoutInflaterFactory2C3330h = this;
            context2 = context;
        }
        if (context2 instanceof C3349d) {
            try {
                ((C3349d) context2).m13063a(layoutInflaterFactory2C3330h.m12883c0(context2, iM12899B0, c0903hM12911V, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f11814s0) {
            return super.mo12849i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationM12883c0 = layoutInflaterFactory2C3330h.m12883c0(context2, iM12899B0, c0903hM12911V, !configuration2.equals(configuration3) ? m12889m0(configuration2, configuration3) : null, true);
        C3349d c3349d = new C3349d(context2, AbstractC6398i.f24416c);
        c3349d.m13063a(configurationM12883c0);
        try {
            if (context2.getTheme() != null) {
                AbstractC0100k.f.m457a(c3349d.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.mo12849i(c3349d);
    }

    /* JADX INFO: renamed from: i0 */
    void m12927i0() {
        C1633f0 c1633f0 = this.f11819E;
        if (c1633f0 != null) {
            c1633f0.m6282c();
        }
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: l */
    public View mo12850l(int i10) {
        m12887j0();
        return this.f11858r.findViewById(i10);
    }

    /* JADX INFO: renamed from: l0 */
    q m12928l0(Menu menu) {
        q[] qVarArr = this.f11833S;
        int length = qVarArr != null ? qVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            q qVar = qVarArr[i10];
            if (qVar != null && qVar.f11898j == menu) {
                return qVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: n */
    public Context mo12851n() {
        return this.f11857q;
    }

    /* JADX INFO: renamed from: n0 */
    final Context m12929n0() {
        AbstractC3323a abstractC3323aMo12854t = mo12854t();
        Context contextMo12776j = abstractC3323aMo12854t != null ? abstractC3323aMo12854t.mo12776j() : null;
        return contextMo12776j == null ? this.f11857q : contextMo12776j;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m12922e0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: p */
    public int mo12852p() {
        return this.f11840Z;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: r */
    public MenuInflater mo12853r() {
        if (this.f11862v == null) {
            m12893v0();
            AbstractC3323a abstractC3323a = this.f11861u;
            this.f11862v = new C3352g(abstractC3323a != null ? abstractC3323a.mo12776j() : this.f11857q);
        }
        return this.f11862v;
    }

    /* JADX INFO: renamed from: r0 */
    C0903h m12930r0(Configuration configuration) {
        return i.m12944b(configuration);
    }

    /* JADX INFO: renamed from: s0 */
    protected q m12931s0(int i10, boolean z10) {
        q[] qVarArr = this.f11833S;
        if (qVarArr == null || qVarArr.length <= i10) {
            q[] qVarArr2 = new q[i10 + 1];
            if (qVarArr != null) {
                System.arraycopy(qVarArr, 0, qVarArr2, 0, qVarArr.length);
            }
            this.f11833S = qVarArr2;
            qVarArr = qVarArr2;
        }
        q qVar = qVarArr[i10];
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(i10);
        qVarArr[i10] = qVar2;
        return qVar2;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: t */
    public AbstractC3323a mo12854t() {
        m12893v0();
        return this.f11861u;
    }

    /* JADX INFO: renamed from: t0 */
    final CharSequence m12932t0() {
        Object obj = this.f11856p;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f11863w;
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: u */
    public void mo12855u() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f11857q);
        if (layoutInflaterFrom.getFactory() == null) {
            AbstractC1660t.m6375a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C3330h) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX INFO: renamed from: u0 */
    final Window.Callback m12933u0() {
        return this.f11858r.getCallback();
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: v */
    public void mo12856v() {
        if (m12907M0() == null || mo12854t().m12777k()) {
            return;
        }
        m12897z0(0);
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: x */
    public void mo12857x(Configuration configuration) {
        AbstractC3323a abstractC3323aMo12854t;
        if (this.f11827M && this.f11821G && (abstractC3323aMo12854t = mo12854t()) != null) {
            abstractC3323aMo12854t.mo12778l(configuration);
        }
        C3437k.m13758b().m13765g(this.f11857q);
        this.f11839Y = new Configuration(this.f11857q.getResources().getConfiguration());
        m12873S(false, false);
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: y */
    public void mo12858y(Bundle bundle) {
        String strM14485c;
        this.f11836V = true;
        m12872R(false);
        m12888k0();
        Object obj = this.f11856p;
        if (obj instanceof Activity) {
            try {
                strM14485c = AbstractC3544h.m14485c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strM14485c = null;
            }
            if (strM14485c != null) {
                AbstractC3323a abstractC3323aM12907M0 = m12907M0();
                if (abstractC3323aM12907M0 == null) {
                    this.f11849i0 = true;
                } else {
                    abstractC3323aM12907M0.mo12783q(true);
                }
            }
            AbstractC3328f.m12825d(this);
        }
        this.f11839Y = new Configuration(this.f11857q.getResources().getConfiguration());
        this.f11837W = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: z */
    public void mo12859z() {
        if (this.f11856p instanceof Activity) {
            AbstractC3328f.m12819F(this);
        }
        if (this.f11846f0) {
            this.f11858r.getDecorView().removeCallbacks(this.f11848h0);
        }
        this.f11838X = true;
        if (this.f11840Z != -100) {
            Object obj = this.f11856p;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f11811p0.put(this.f11856p.getClass().getName(), Integer.valueOf(this.f11840Z));
            } else {
                f11811p0.remove(this.f11856p.getClass().getName());
            }
        } else {
            f11811p0.remove(this.f11856p.getClass().getName());
        }
        AbstractC3323a abstractC3323a = this.f11861u;
        if (abstractC3323a != null) {
            abstractC3323a.m12779m();
        }
        m12879Z();
    }

    LayoutInflaterFactory2C3330h(Dialog dialog, InterfaceC3326d interfaceC3326d) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC3326d, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private LayoutInflaterFactory2C3330h(Context context, Window window, InterfaceC3326d interfaceC3326d, Object obj) {
        AbstractActivityC3325c abstractActivityC3325cM12880Z0;
        this.f11819E = null;
        this.f11820F = true;
        this.f11840Z = -100;
        this.f11848h0 = new a();
        this.f11857q = context;
        this.f11860t = interfaceC3326d;
        this.f11856p = obj;
        if (this.f11840Z == -100 && (obj instanceof Dialog) && (abstractActivityC3325cM12880Z0 = m12880Z0()) != null) {
            this.f11840Z = abstractActivityC3325cM12880Z0.m12811r().mo12852p();
        }
        if (this.f11840Z == -100) {
            C3503q c3503q = f11811p0;
            Integer num = (Integer) c3503q.get(obj.getClass().getName());
            if (num != null) {
                this.f11840Z = num.intValue();
                c3503q.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            m12875U(window);
        }
        C3437k.m13760h();
    }

    @Override // androidx.appcompat.app.AbstractC3328f
    /* JADX INFO: renamed from: C */
    public void mo12836C(Bundle bundle) {
    }

    /* JADX INFO: renamed from: K0 */
    void m12906K0(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements ContentFrameLayout.InterfaceC3386a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC3386a
        public void onDetachedFromWindow() {
            LayoutInflaterFactory2C3330h.this.m12924f0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC3386a
        /* JADX INFO: renamed from: a */
        public void mo12934a() {
        }
    }
}
