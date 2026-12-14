package com.facebook.login.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.activity.result.AbstractC3314c;
import androidx.activity.result.InterfaceC3313b;
import androidx.activity.result.InterfaceC3315d;
import androidx.fragment.app.Fragment;
import com.facebook.AbstractC4468m;
import com.facebook.AbstractC5077u;
import com.facebook.C4322M;
import com.facebook.C4335a;
import com.facebook.C4336a0;
import com.facebook.InterfaceC4473r;
import com.facebook.InterfaceC5078v;
import com.facebook.imageutils.JfifUtil;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p050E1.AbstractC0504a;
import p050E1.AbstractC0505b;
import p362e.AbstractC6087a;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6135e;
import p366e3.C6153w;
import p389g.AbstractC6628a;
import p415i1.C6797P;
import p430j3.C7754a;
import p462l8.AbstractC8202g;
import p492o3.AbstractC8415P;
import p492o3.AbstractC8416Q;
import p492o3.AbstractC8417S;
import p492o3.C8404E;
import p492o3.EnumC8407H;
import p492o3.EnumC8425e;
import p492o3.EnumC8441u;

/* JADX INFO: renamed from: com.facebook.login.widget.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4462d extends AbstractC5077u {

    /* JADX INFO: renamed from: F */
    public static final a f18075F = new a(null);

    /* JADX INFO: renamed from: G */
    private static final String f18076G = AbstractC4462d.class.getName();

    /* JADX INFO: renamed from: A */
    private Float f18077A;

    /* JADX INFO: renamed from: B */
    private int f18078B;

    /* JADX INFO: renamed from: C */
    private final String f18079C;

    /* JADX INFO: renamed from: D */
    private InterfaceC4473r f18080D;

    /* JADX INFO: renamed from: E */
    private AbstractC3314c f18081E;

    /* JADX INFO: renamed from: p */
    private boolean f18082p;

    /* JADX INFO: renamed from: q */
    private String f18083q;

    /* JADX INFO: renamed from: r */
    private String f18084r;

    /* JADX INFO: renamed from: s */
    private final b f18085s;

    /* JADX INFO: renamed from: t */
    private boolean f18086t;

    /* JADX INFO: renamed from: u */
    private C4467i.c f18087u;

    /* JADX INFO: renamed from: v */
    private d f18088v;

    /* JADX INFO: renamed from: w */
    private long f18089w;

    /* JADX INFO: renamed from: x */
    private C4467i f18090x;

    /* JADX INFO: renamed from: y */
    private AbstractC4468m f18091y;

    /* JADX INFO: renamed from: z */
    private Lazy f18092z;

    /* JADX INFO: renamed from: com.facebook.login.widget.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.login.widget.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private EnumC8425e f18093a = EnumC8425e.FRIENDS;

        /* JADX INFO: renamed from: b */
        private List f18094b = CollectionsKt.m34527m();

        /* JADX INFO: renamed from: c */
        private EnumC8441u f18095c = EnumC8441u.NATIVE_WITH_FALLBACK;

        /* JADX INFO: renamed from: d */
        private String f18096d = "rerequest";

        /* JADX INFO: renamed from: e */
        private EnumC8407H f18097e = EnumC8407H.FACEBOOK;

        /* JADX INFO: renamed from: f */
        private boolean f18098f;

        /* JADX INFO: renamed from: g */
        private String f18099g;

        /* JADX INFO: renamed from: h */
        private boolean f18100h;

        /* JADX INFO: renamed from: a */
        public final String m19909a() {
            return this.f18096d;
        }

        /* JADX INFO: renamed from: b */
        public final EnumC8425e m19910b() {
            return this.f18093a;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC8441u m19911c() {
            return this.f18095c;
        }

        /* JADX INFO: renamed from: d */
        public final EnumC8407H m19912d() {
            return this.f18097e;
        }

        /* JADX INFO: renamed from: e */
        public final String m19913e() {
            return this.f18099g;
        }

        /* JADX INFO: renamed from: f */
        public final List m19914f() {
            return this.f18094b;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m19915g() {
            return this.f18100h;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m19916h() {
            return this.f18098f;
        }

        /* JADX INFO: renamed from: i */
        public final void m19917i(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f18096d = str;
        }

        /* JADX INFO: renamed from: j */
        public final void m19918j(EnumC8425e enumC8425e) {
            Intrinsics.checkNotNullParameter(enumC8425e, "<set-?>");
            this.f18093a = enumC8425e;
        }

        /* JADX INFO: renamed from: k */
        public final void m19919k(EnumC8441u enumC8441u) {
            Intrinsics.checkNotNullParameter(enumC8441u, "<set-?>");
            this.f18095c = enumC8441u;
        }

        /* JADX INFO: renamed from: l */
        public final void m19920l(EnumC8407H enumC8407H) {
            Intrinsics.checkNotNullParameter(enumC8407H, "<set-?>");
            this.f18097e = enumC8407H;
        }

        /* JADX INFO: renamed from: m */
        public final void m19921m(String str) {
            this.f18099g = str;
        }

        /* JADX INFO: renamed from: n */
        public final void m19922n(List list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f18094b = list;
        }

        /* JADX INFO: renamed from: o */
        public final void m19923o(boolean z10) {
            this.f18100h = z10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.login.widget.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected class c implements View.OnClickListener {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final void m19925g(C8404E loginManager, DialogInterface dialogInterface, int i10) {
            if (C7754a.m33777c(c.class)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(loginManager, "$loginManager");
                loginManager.m36331x();
            } catch (Throwable th) {
                C7754a.m33776b(th, c.class);
            }
        }

        /* JADX INFO: renamed from: b */
        protected C8404E m19926b() {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                C8404E c8404eM36337c = C8404E.f31831j.m36337c();
                c8404eM36337c.m36312G(AbstractC4462d.this.getDefaultAudience());
                c8404eM36337c.m36314J(AbstractC4462d.this.getLoginBehavior());
                c8404eM36337c.m36315K(m19927c());
                c8404eM36337c.m36311F(AbstractC4462d.this.getAuthType());
                c8404eM36337c.m36313I(m19928d());
                c8404eM36337c.m36318N(AbstractC4462d.this.getShouldSkipAccountDeduplication());
                c8404eM36337c.m36316L(AbstractC4462d.this.getMessengerPageId());
                c8404eM36337c.m36317M(AbstractC4462d.this.getResetMessengerState());
                return c8404eM36337c;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        protected final EnumC8407H m19927c() {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                return EnumC8407H.FACEBOOK;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        protected final boolean m19928d() {
            C7754a.m33777c(this);
            return false;
        }

        /* JADX INFO: renamed from: e */
        protected final void m19929e() {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                C8404E c8404eM19926b = m19926b();
                AbstractC3314c abstractC3314c = AbstractC4462d.this.f18081E;
                if (abstractC3314c != null) {
                    AbstractC6087a abstractC6087aMo12722a = abstractC3314c.mo12722a();
                    Intrinsics.m34620e(abstractC6087aMo12722a, "null cannot be cast to non-null type com.facebook.login.LoginManager.FacebookLoginActivityResultContract");
                    C8404E.c cVar = (C8404E.c) abstractC6087aMo12722a;
                    InterfaceC4473r callbackManager = AbstractC4462d.this.getCallbackManager();
                    if (callbackManager == null) {
                        callbackManager = new C6135e();
                    }
                    cVar.m36341f(callbackManager);
                    abstractC3314c.m12732b(AbstractC4462d.this.getProperties().m19914f());
                    return;
                }
                if (AbstractC4462d.this.getFragment() != null) {
                    Fragment fragment = AbstractC4462d.this.getFragment();
                    if (fragment != null) {
                        AbstractC4462d abstractC4462d = AbstractC4462d.this;
                        c8404eM19926b.m36329v(fragment, abstractC4462d.getProperties().m19914f(), abstractC4462d.getLoggerID());
                        return;
                    }
                    return;
                }
                if (AbstractC4462d.this.getNativeFragment() == null) {
                    c8404eM19926b.m36326s(AbstractC4462d.this.getActivity(), AbstractC4462d.this.getProperties().m19914f(), AbstractC4462d.this.getLoggerID());
                    return;
                }
                android.app.Fragment nativeFragment = AbstractC4462d.this.getNativeFragment();
                if (nativeFragment != null) {
                    AbstractC4462d abstractC4462d2 = AbstractC4462d.this;
                    c8404eM19926b.m36328u(nativeFragment, abstractC4462d2.getProperties().m19914f(), abstractC4462d2.getLoggerID());
                }
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }

        /* JADX INFO: renamed from: f */
        protected final void m19930f(Context context) {
            String string;
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                final C8404E c8404eM19926b = m19926b();
                if (!AbstractC4462d.this.f18082p) {
                    c8404eM19926b.m36331x();
                    return;
                }
                String string2 = AbstractC4462d.this.getResources().getString(AbstractC8415P.f31887d);
                Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st…loginview_log_out_action)");
                String string3 = AbstractC4462d.this.getResources().getString(AbstractC8415P.f31884a);
                Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.st…_loginview_cancel_action)");
                C4336a0 c4336a0M19224b = C4336a0.f17358n.m19224b();
                if ((c4336a0M19224b != null ? c4336a0M19224b.m19218h() : null) != null) {
                    C8014J c8014j = C8014J.f30729a;
                    String string4 = AbstractC4462d.this.getResources().getString(AbstractC8415P.f31889f);
                    Intrinsics.checkNotNullExpressionValue(string4, "resources.getString(R.st…k_loginview_logged_in_as)");
                    string = String.format(string4, Arrays.copyOf(new Object[]{c4336a0M19224b.m19218h()}, 1));
                    Intrinsics.checkNotNullExpressionValue(string, "format(format, *args)");
                } else {
                    string = AbstractC4462d.this.getResources().getString(AbstractC8415P.f31890g);
                    Intrinsics.checkNotNullExpressionValue(string, "{\n          resources.ge…using_facebook)\n        }");
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setMessage(string).setCancelable(true).setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: com.facebook.login.widget.e
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        AbstractC4462d.c.m19925g(c8404eM19926b, dialogInterface, i10);
                    }
                }).setNegativeButton(string3, (DialogInterface.OnClickListener) null);
                builder.create().show();
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                if (C7754a.m33777c(this)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(v10, "v");
                    AbstractC4462d.this.m22222b(v10);
                    C4335a.c cVar = C4335a.f17341r;
                    C4335a c4335aM19206e = cVar.m19206e();
                    boolean zM19208g = cVar.m19208g();
                    if (zM19208g) {
                        Context context = AbstractC4462d.this.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        m19930f(context);
                    } else {
                        m19929e();
                    }
                    C6797P c6797p = new C6797P(AbstractC4462d.this.getContext());
                    Bundle bundle = new Bundle();
                    bundle.putInt("logging_in", c4335aM19206e != null ? 0 : 1);
                    bundle.putInt("access_token_expired", zM19208g ? 1 : 0);
                    c6797p.m29723g("fb_login_view_usage", bundle);
                } catch (Throwable th) {
                    C7754a.m33776b(th, this);
                }
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.facebook.login.widget.d$d, still in use, count: 1, list:
  (r0v0 com.facebook.login.widget.d$d) from 0x0032: SPUT (r0v0 com.facebook.login.widget.d$d) (LINE:51) com.facebook.login.widget.d.d.d com.facebook.login.widget.d$d
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.facebook.login.widget.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {
        AUTOMATIC("automatic", 0),
        DISPLAY_ALWAYS("display_always", 1),
        NEVER_DISPLAY("never_display", 2);


        /* JADX INFO: renamed from: d */
        private static final d f18103d = new d("automatic", 0);

        /* JADX INFO: renamed from: a */
        private final String f18108a;

        /* JADX INFO: renamed from: b */
        private final int f18109b;

        /* JADX INFO: renamed from: c */
        public static final a f18102c = new a(null);

        /* JADX INFO: renamed from: com.facebook.login.widget.d$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final d m19934a(int i10) {
                for (d dVar : d.values()) {
                    if (dVar.m19933c() == i10) {
                        return dVar;
                    }
                }
                return null;
            }

            /* JADX INFO: renamed from: b */
            public final d m19935b() {
                return d.f18103d;
            }

            private a() {
            }
        }

        static {
        }

        private d(String str, int i10) {
            super(str, i);
            this.f18108a = str;
            this.f18109b = i10;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f18107n.clone();
        }

        /* JADX INFO: renamed from: c */
        public final int m19933c() {
            return this.f18109b;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f18108a;
        }
    }

    /* JADX INFO: renamed from: com.facebook.login.widget.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18110a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.AUTOMATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.DISPLAY_ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.NEVER_DISPLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18110a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.login.widget.d$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f extends AbstractC4468m {
        f() {
        }

        @Override // com.facebook.AbstractC4468m
        /* JADX INFO: renamed from: d */
        protected void mo19936d(C4335a c4335a, C4335a c4335a2) {
            AbstractC4462d.this.m19904F();
            AbstractC4462d.this.m19902D();
        }
    }

    /* JADX INFO: renamed from: com.facebook.login.widget.d$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final g f18112a = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C8404E invoke() {
            return C8404E.f31831j.m36337c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC4462d(Context context, AttributeSet attributeSet, int i10, int i11, String analyticsButtonCreatedEventName, String analyticsButtonTappedEventName) {
        super(context, attributeSet, i10, i11, analyticsButtonCreatedEventName, analyticsButtonTappedEventName);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyticsButtonCreatedEventName, "analyticsButtonCreatedEventName");
        Intrinsics.checkNotNullParameter(analyticsButtonTappedEventName, "analyticsButtonTappedEventName");
        this.f18085s = new b();
        this.f18087u = C4467i.c.BLUE;
        this.f18088v = d.f18102c.m19935b();
        this.f18089w = 6000L;
        this.f18092z = AbstractC8202g.m35228a(g.f18112a);
        this.f18078B = JfifUtil.MARKER_FIRST_BYTE;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.f18079C = string;
    }

    /* JADX INFO: renamed from: H */
    private final void m19887H(C6153w c6153w) {
        if (C7754a.m33777c(this) || c6153w == null) {
            return;
        }
        try {
            if (c6153w.m26349m() && getVisibility() == 0) {
                m19898x(c6153w.m26348l());
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m19895t() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            int i10 = e.f18110a[this.f18088v.ordinal()];
            if (i10 == 1) {
                final String strM26064K = C6124U.m26064K(getContext());
                C4322M.m19022u().execute(new Runnable() { // from class: com.facebook.login.widget.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4462d.m19896u(strM26064K, this);
                    }
                });
            } else {
                if (i10 != 2) {
                    return;
                }
                String string = getResources().getString(AbstractC8415P.f31891h);
                Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…facebook_tooltip_default)");
                m19898x(string);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final void m19896u(String appId, final AbstractC4462d this$0) {
        Intrinsics.checkNotNullParameter(appId, "$appId");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final C6153w c6153wM25914v = C6105A.m25914v(appId, false);
        this$0.getActivity().runOnUiThread(new Runnable() { // from class: com.facebook.login.widget.c
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4462d.m19897v(this.f18073a, c6153wM25914v);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final void m19897v(AbstractC4462d this$0, C6153w c6153w) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m19887H(c6153w);
    }

    /* JADX INFO: renamed from: x */
    private final void m19898x(String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C4467i c4467i = new C4467i(str, this);
            c4467i.m19949h(this.f18087u);
            c4467i.m19948g(this.f18089w);
            c4467i.m19950i();
            this.f18090x = c4467i;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: z */
    private final int m19899z(String str) {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return getCompoundPaddingLeft() + getCompoundDrawablePadding() + m22225f(str) + getCompoundPaddingRight();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    /* JADX INFO: renamed from: B */
    protected final void m19900B(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            d.a aVar = d.f18102c;
            this.f18088v = aVar.m19935b();
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC8417S.f31915W, i10, i11);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context\n            .the…efStyleAttr, defStyleRes)");
            try {
                this.f18082p = typedArrayObtainStyledAttributes.getBoolean(AbstractC8417S.f31916X, true);
                setLoginText(typedArrayObtainStyledAttributes.getString(AbstractC8417S.f31920a0));
                setLogoutText(typedArrayObtainStyledAttributes.getString(AbstractC8417S.f31922b0));
                d dVarM19934a = aVar.m19934a(typedArrayObtainStyledAttributes.getInt(AbstractC8417S.f31924c0, aVar.m19935b().m19933c()));
                if (dVarM19934a == null) {
                    dVarM19934a = aVar.m19935b();
                }
                this.f18088v = dVarM19934a;
                if (typedArrayObtainStyledAttributes.hasValue(AbstractC8417S.f31917Y)) {
                    this.f18077A = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(AbstractC8417S.f31917Y, 0.0f));
                }
                int integer = typedArrayObtainStyledAttributes.getInteger(AbstractC8417S.f31918Z, JfifUtil.MARKER_FIRST_BYTE);
                this.f18078B = integer;
                int iMax = Math.max(0, integer);
                this.f18078B = iMax;
                this.f18078B = Math.min(JfifUtil.MARKER_FIRST_BYTE, iMax);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m19901C(InterfaceC4473r callbackManager, InterfaceC5078v callback) {
        Intrinsics.checkNotNullParameter(callbackManager, "callbackManager");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((C8404E) this.f18092z.getValue()).m36310C(callbackManager, callback);
        InterfaceC4473r interfaceC4473r = this.f18080D;
        if (interfaceC4473r == null) {
            this.f18080D = callbackManager;
        } else if (interfaceC4473r != callbackManager) {
            Log.w(f18076G, "You're registering a callback on the one Facebook login button with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        }
    }

    /* JADX INFO: renamed from: D */
    protected final void m19902D() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            setCompoundDrawablesWithIntrinsicBounds(AbstractC6628a.m29023b(getContext(), AbstractC0505b.f1643a), (Drawable) null, (Drawable) null, (Drawable) null);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: E */
    protected final void m19903E() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Float f10 = this.f18077A;
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                Drawable background = getBackground();
                if (background instanceof StateListDrawable) {
                    int stateCount = ((StateListDrawable) background).getStateCount();
                    for (int i10 = 0; i10 < stateCount; i10++) {
                        Drawable stateDrawable = ((StateListDrawable) background).getStateDrawable(i10);
                        GradientDrawable gradientDrawable = stateDrawable instanceof GradientDrawable ? (GradientDrawable) stateDrawable : null;
                        if (gradientDrawable != null) {
                            gradientDrawable.setCornerRadius(fFloatValue);
                        }
                    }
                }
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setCornerRadius(fFloatValue);
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: F */
    protected final void m19904F() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Resources resources = getResources();
            if (!isInEditMode() && C4335a.f17341r.m19208g()) {
                String string = this.f18084r;
                if (string == null) {
                    string = resources.getString(AbstractC8415P.f31888e);
                }
                setText(string);
                return;
            }
            String str = this.f18083q;
            if (str != null) {
                setText(str);
                return;
            }
            String string2 = resources.getString(getLoginButtonContinueLabel());
            Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(loginButtonContinueLabel)");
            int width = getWidth();
            if (width != 0 && m19899z(string2) > width) {
                string2 = resources.getString(AbstractC8415P.f31885b);
                Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st…_loginview_log_in_button)");
            }
            setText(string2);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: G */
    protected final void m19905G() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            getBackground().setAlpha(this.f18078B);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // com.facebook.AbstractC5077u
    /* JADX INFO: renamed from: c */
    protected void mo19906c(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            super.mo19906c(context, attributeSet, i10, i11);
            setInternalOnClickListener(getNewLoginClickListener());
            m19900B(context, attributeSet, i10, i11);
            if (isInEditMode()) {
                setBackgroundColor(getResources().getColor(AbstractC0504a.f1642a));
                setLoginText("Continue with Facebook");
            } else {
                this.f18091y = new f();
            }
            m19904F();
            m19903E();
            m19905G();
            m19902D();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    public final String getAuthType() {
        return this.f18085s.m19909a();
    }

    public final InterfaceC4473r getCallbackManager() {
        return this.f18080D;
    }

    public final EnumC8425e getDefaultAudience() {
        return this.f18085s.m19910b();
    }

    @Override // com.facebook.AbstractC5077u
    protected int getDefaultRequestCode() {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return C6135e.c.Login.m26250b();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    @Override // com.facebook.AbstractC5077u
    protected int getDefaultStyleResource() {
        return AbstractC8416Q.f31892a;
    }

    public final String getLoggerID() {
        return this.f18079C;
    }

    public final EnumC8441u getLoginBehavior() {
        return this.f18085s.m19911c();
    }

    protected final int getLoginButtonContinueLabel() {
        return AbstractC8415P.f31886c;
    }

    protected final Lazy getLoginManagerLazy() {
        return this.f18092z;
    }

    public final EnumC8407H getLoginTargetApp() {
        return this.f18085s.m19912d();
    }

    public final String getLoginText() {
        return this.f18083q;
    }

    public final String getLogoutText() {
        return this.f18084r;
    }

    public final String getMessengerPageId() {
        return this.f18085s.m19913e();
    }

    protected c getNewLoginClickListener() {
        return new c();
    }

    public final List<String> getPermissions() {
        return this.f18085s.m19914f();
    }

    protected final b getProperties() {
        return this.f18085s;
    }

    public final boolean getResetMessengerState() {
        return this.f18085s.m19915g();
    }

    public final boolean getShouldSkipAccountDeduplication() {
        return this.f18085s.m19916h();
    }

    public final long getToolTipDisplayTime() {
        return this.f18089w;
    }

    public final d getToolTipMode() {
        return this.f18088v;
    }

    public final C4467i.c getToolTipStyle() {
        return this.f18087u;
    }

    @Override // com.facebook.AbstractC5077u, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (getContext() instanceof InterfaceC3315d) {
                Object context = getContext();
                Intrinsics.m34620e(context, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
                this.f18081E = ((InterfaceC3315d) context).getActivityResultRegistry().m12720j("facebook-login", ((C8404E) this.f18092z.getValue()).m36319i(this.f18080D, this.f18079C), new InterfaceC3313b() { // from class: com.facebook.login.widget.b
                    @Override // androidx.activity.result.InterfaceC3313b
                    /* JADX INFO: renamed from: a */
                    public final void mo11081a(Object obj) {
                        AbstractC4462d.m19886A((InterfaceC4473r.a) obj);
                    }
                });
            }
            AbstractC4468m abstractC4468m = this.f18091y;
            if (abstractC4468m == null || !abstractC4468m.m19960c()) {
                return;
            }
            abstractC4468m.m19961e();
            m19904F();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            super.onDetachedFromWindow();
            AbstractC3314c abstractC3314c = this.f18081E;
            if (abstractC3314c != null) {
                abstractC3314c.mo12724d();
            }
            AbstractC4468m abstractC4468m = this.f18091y;
            if (abstractC4468m != null) {
                abstractC4468m.m19962f();
            }
            m19907w();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // com.facebook.AbstractC5077u, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            super.onDraw(canvas);
            if (this.f18086t || isInEditMode()) {
                return;
            }
            this.f18086t = true;
            m19895t();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            super.onLayout(z10, i10, i11, i12, i13);
            m19904F();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            int compoundPaddingTop = getCompoundPaddingTop() + ((int) Math.ceil(Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom))) + getCompoundPaddingBottom();
            Resources resources = getResources();
            int iM19908y = m19908y(i10);
            String string = this.f18084r;
            if (string == null) {
                string = resources.getString(AbstractC8415P.f31888e);
                Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…loginview_log_out_button)");
            }
            setMeasuredDimension(View.resolveSize(Math.max(iM19908y, m19899z(string)), i10), compoundPaddingTop);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onVisibilityChanged(View changedView, int i10) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(changedView, "changedView");
            super.onVisibilityChanged(changedView, i10);
            if (i10 != 0) {
                m19907w();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    public final void setAuthType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f18085s.m19917i(value);
    }

    public final void setDefaultAudience(EnumC8425e value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f18085s.m19918j(value);
    }

    public final void setLoginBehavior(EnumC8441u value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f18085s.m19919k(value);
    }

    protected final void setLoginManagerLazy(Lazy lazy) {
        Intrinsics.checkNotNullParameter(lazy, "<set-?>");
        this.f18092z = lazy;
    }

    public final void setLoginTargetApp(EnumC8407H value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f18085s.m19920l(value);
    }

    public final void setLoginText(String str) {
        this.f18083q = str;
        m19904F();
    }

    public final void setLogoutText(String str) {
        this.f18084r = str;
        m19904F();
    }

    public final void setMessengerPageId(String str) {
        this.f18085s.m19921m(str);
    }

    public final void setPermissions(String... permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.f18085s.m19922n(CollectionsKt.m34532r(Arrays.copyOf(permissions, permissions.length)));
    }

    public final void setPublishPermissions(List<String> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.f18085s.m19922n(permissions);
    }

    public final void setReadPermissions(List<String> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.f18085s.m19922n(permissions);
    }

    public final void setResetMessengerState(boolean z10) {
        this.f18085s.m19923o(z10);
    }

    public final void setToolTipDisplayTime(long j10) {
        this.f18089w = j10;
    }

    public final void setToolTipMode(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.f18088v = dVar;
    }

    public final void setToolTipStyle(C4467i.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.f18087u = cVar;
    }

    /* JADX INFO: renamed from: w */
    public final void m19907w() {
        C4467i c4467i = this.f18090x;
        if (c4467i != null) {
            c4467i.m19947d();
        }
        this.f18090x = null;
    }

    /* JADX INFO: renamed from: y */
    protected final int m19908y(int i10) {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            Resources resources = getResources();
            String string = this.f18083q;
            if (string == null) {
                string = resources.getString(AbstractC8415P.f31886c);
                int iM19899z = m19899z(string);
                if (View.resolveSize(iM19899z, i10) < iM19899z) {
                    string = resources.getString(AbstractC8415P.f31885b);
                }
            }
            return m19899z(string);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    public final void setPermissions(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f18085s.m19922n(value);
    }

    public final void setPublishPermissions(String... permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.f18085s.m19922n(CollectionsKt.m34532r(Arrays.copyOf(permissions, permissions.length)));
    }

    public final void setReadPermissions(String... permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.f18085s.m19922n(CollectionsKt.m34532r(Arrays.copyOf(permissions, permissions.length)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC4462d(Context context) {
        this(context, null, 0, 0, "fb_login_button_create", "fb_login_button_did_tap");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final void m19886A(InterfaceC4473r.a aVar) {
    }
}
