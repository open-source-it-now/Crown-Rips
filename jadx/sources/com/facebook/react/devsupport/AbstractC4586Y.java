package com.facebook.react.devsupport;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.hardware.SensorManager;
import android.os.Build;
import android.support.v4.media.session.AbstractC3267b;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.AbstractC4774n;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.JavascriptException;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.modules.core.RCTNativeAppEventEmitter;
import com.facebook.react.views.text.C4955a;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p004A3.InterfaceC0011f;
import p016B3.EnumC0141b;
import p016B3.EnumC0146g;
import p016B3.InterfaceC0140a;
import p016B3.InterfaceC0142c;
import p016B3.InterfaceC0143d;
import p016B3.InterfaceC0144e;
import p016B3.InterfaceC0145f;
import p016B3.InterfaceC0147h;
import p016B3.InterfaceC0148i;
import p016B3.InterfaceC0149j;
import p016B3.InterfaceC0150k;
import p028C3.C0294k;
import p028C3.InterfaceC0284a;
import p028C3.InterfaceC0286c;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p124K3.C1219i;
import p144M.InterfaceC1457h;
import p220S3.InterfaceC2303a;
import p458l4.C8162b;
import p462l8.C8206k;
import p555t3.C9036b;
import p555t3.C9039e;
import p555t3.InterfaceC9041g;
import p555t3.InterfaceC9042h;

/* JADX INFO: renamed from: com.facebook.react.devsupport.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4586Y implements InterfaceC0145f {

    /* JADX INFO: renamed from: L */
    public static final a f18479L = new a(null);

    /* JADX INFO: renamed from: A */
    private boolean f18480A;

    /* JADX INFO: renamed from: B */
    private boolean f18481B;

    /* JADX INFO: renamed from: C */
    private boolean f18482C;

    /* JADX INFO: renamed from: D */
    private boolean f18483D;

    /* JADX INFO: renamed from: E */
    private boolean f18484E;

    /* JADX INFO: renamed from: F */
    private final List f18485F;

    /* JADX INFO: renamed from: G */
    private C0294k f18486G;

    /* JADX INFO: renamed from: H */
    private boolean f18487H;

    /* JADX INFO: renamed from: I */
    private InterfaceC0011f f18488I;

    /* JADX INFO: renamed from: J */
    private boolean f18489J;

    /* JADX INFO: renamed from: K */
    private boolean f18490K;

    /* JADX INFO: renamed from: a */
    private final Context f18491a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4637v0 f18492b;

    /* JADX INFO: renamed from: c */
    private String f18493c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0142c f18494d;

    /* JADX INFO: renamed from: e */
    private final Map f18495e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC9042h f18496f;

    /* JADX INFO: renamed from: g */
    private InterfaceC0143d f18497g;

    /* JADX INFO: renamed from: h */
    private InterfaceC0148i f18498h;

    /* JADX INFO: renamed from: i */
    private ReactContext f18499i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC2303a f18500j;

    /* JADX INFO: renamed from: k */
    private boolean f18501k;

    /* JADX INFO: renamed from: l */
    private String f18502l;

    /* JADX INFO: renamed from: m */
    private final C4636v f18503m;

    /* JADX INFO: renamed from: n */
    private String f18504n;

    /* JADX INFO: renamed from: o */
    private InterfaceC0150k[] f18505o;

    /* JADX INFO: renamed from: p */
    private EnumC0146g f18506p;

    /* JADX INFO: renamed from: q */
    private int f18507q;

    /* JADX INFO: renamed from: r */
    private final C9039e f18508r;

    /* JADX INFO: renamed from: s */
    private final BroadcastReceiver f18509s;

    /* JADX INFO: renamed from: t */
    private final LinkedHashMap f18510t;

    /* JADX INFO: renamed from: u */
    private final File f18511u;

    /* JADX INFO: renamed from: v */
    private final File f18512v;

    /* JADX INFO: renamed from: w */
    private final DefaultJSExceptionHandler f18513w;

    /* JADX INFO: renamed from: x */
    private InterfaceC9041g f18514x;

    /* JADX INFO: renamed from: y */
    private AlertDialog f18515y;

    /* JADX INFO: renamed from: z */
    private C4618m f18516z;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.Y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m20321b(Context context) {
            return context.getPackageName() + ".RELOAD_APP_ACTION";
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.Y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18517a;

        static {
            int[] iArr = new int[TracingState.values().length];
            try {
                iArr[TracingState.ENABLED_IN_BACKGROUND_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TracingState.ENABLED_IN_CDP_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TracingState.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18517a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.Y$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements SharedPreferencesOnSharedPreferenceChangeListenerC4634u.b {
        c() {
        }

        @Override // com.facebook.react.devsupport.SharedPreferencesOnSharedPreferenceChangeListenerC4634u.b
        /* JADX INFO: renamed from: a */
        public void mo20322a() {
            AbstractC4586Y.this.m20309F0();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.Y$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements C4636v.c {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final void m20325h(AbstractC4586Y abstractC4586Y) {
            abstractC4586Y.mo584E();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final void m20326i(AbstractC4586Y abstractC4586Y) {
            abstractC4586Y.mo603r();
        }

        @Override // com.facebook.react.devsupport.C4636v.c
        /* JADX INFO: renamed from: a */
        public void mo20327a() {
            AbstractC4586Y.this.f18484E = true;
            C0294k c0294k = AbstractC4586Y.this.f18486G;
            if (c0294k != null) {
                c0294k.m1118l();
            }
            C0294k c0294k2 = AbstractC4586Y.this.f18486G;
            if (c0294k2 != null) {
                c0294k2.m1120t();
            }
        }

        @Override // com.facebook.react.devsupport.C4636v.c
        /* JADX INFO: renamed from: b */
        public void mo20328b() {
            final AbstractC4586Y abstractC4586Y = AbstractC4586Y.this;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.a0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4586Y.d.m20325h(abstractC4586Y);
                }
            });
        }

        @Override // com.facebook.react.devsupport.C4636v.c
        /* JADX INFO: renamed from: c */
        public void mo20329c() {
            if (!InspectorFlags.getFuseboxEnabled()) {
                AbstractC4586Y.this.m20314t0().m20431m();
            }
            final AbstractC4586Y abstractC4586Y = AbstractC4586Y.this;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.Z
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4586Y.d.m20326i(abstractC4586Y);
                }
            });
        }

        @Override // com.facebook.react.devsupport.C4636v.c
        /* JADX INFO: renamed from: d */
        public void mo20330d() {
            AbstractC4586Y.this.f18484E = false;
            C0294k c0294k = AbstractC4586Y.this.f18486G;
            if (c0294k != null) {
                c0294k.m1117j();
            }
            C0294k c0294k2 = AbstractC4586Y.this.f18486G;
            if (c0294k2 != null) {
                c0294k2.m1121u();
            }
        }

        @Override // com.facebook.react.devsupport.C4636v.c
        /* JADX INFO: renamed from: e */
        public Map mo20331e() {
            return AbstractC4586Y.this.f18495e;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.Y$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.m34617b(AbstractC4586Y.f18479L.m20321b(context), intent.getAction())) {
                AbstractC4586Y.this.mo603r();
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.Y$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements InterfaceC0142c {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4590b.a f18522b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC0140a f18523c;

        f(C4590b.a aVar, InterfaceC0140a interfaceC0140a) {
            this.f18522b = aVar;
            this.f18523c = interfaceC0140a;
        }

        @Override // p016B3.InterfaceC0142c
        /* JADX INFO: renamed from: a */
        public void mo573a(String str, Integer num, Integer num2, Integer num3) {
            InterfaceC0143d interfaceC0143dM20312r0 = AbstractC4586Y.this.m20312r0();
            if (interfaceC0143dM20312r0 != null) {
                interfaceC0143dM20312r0.mo577e(str, num, num2, num3);
            }
            InterfaceC0142c interfaceC0142c = AbstractC4586Y.this.f18494d;
            if (interfaceC0142c != null) {
                interfaceC0142c.mo573a(str, num, num2, num3);
            }
        }

        @Override // p016B3.InterfaceC0142c
        public void onFailure(Exception cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            AbstractC4586Y.this.m20319z0();
            InterfaceC0142c interfaceC0142c = AbstractC4586Y.this.f18494d;
            if (interfaceC0142c != null) {
                interfaceC0142c.onFailure(cause);
            }
            AbstractC1026a.m3960k("ReactNative", "Unable to download JS bundle", cause);
            AbstractC4586Y.this.m20241H0(cause);
            this.f18523c.mo571a(cause);
        }

        @Override // p016B3.InterfaceC0142c
        public void onSuccess() {
            AbstractC4586Y.this.m20319z0();
            InterfaceC0142c interfaceC0142c = AbstractC4586Y.this.f18494d;
            if (interfaceC0142c != null) {
                interfaceC0142c.onSuccess();
            }
            ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_END, this.f18522b.m20341c());
            this.f18523c.onSuccess();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.Y$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends ArrayAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f18524a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Set f18525b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC4586Y f18526c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Activity activity, Set set, AbstractC4586Y abstractC4586Y, String[] strArr) {
            super(activity, R.layout.simple_list_item_1, strArr);
            this.f18524a = activity;
            this.f18525b = set;
            this.f18526c = abstractC4586Y;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View view2 = super.getView(i10, view, parent);
            Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
            AbstractC4586Y abstractC4586Y = this.f18526c;
            Activity activity = this.f18524a;
            view2.setEnabled(isEnabled(i10));
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                textView.setTextColor(textView.isEnabled() ? abstractC4586Y.m20247K0(activity) : abstractC4586Y.m20249L0(activity));
            }
            return view2;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return !this.f18525b.contains(getItem(i10));
        }
    }

    public AbstractC4586Y(Context applicationContext, InterfaceC4637v0 reactInstanceDevHelper, String str, boolean z10, InterfaceC0149j interfaceC0149j, InterfaceC0142c interfaceC0142c, int i10, Map map, InterfaceC9042h interfaceC9042h, InterfaceC0143d interfaceC0143d, InterfaceC0148i interfaceC0148i) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(reactInstanceDevHelper, "reactInstanceDevHelper");
        this.f18491a = applicationContext;
        this.f18492b = reactInstanceDevHelper;
        this.f18493c = str;
        this.f18494d = interfaceC0142c;
        this.f18495e = map;
        this.f18496f = interfaceC9042h;
        this.f18497g = interfaceC0143d;
        this.f18498h = interfaceC0148i;
        SharedPreferencesOnSharedPreferenceChangeListenerC4634u sharedPreferencesOnSharedPreferenceChangeListenerC4634u = new SharedPreferencesOnSharedPreferenceChangeListenerC4634u(applicationContext, new c());
        this.f18500j = sharedPreferencesOnSharedPreferenceChangeListenerC4634u;
        this.f18501k = true;
        this.f18503m = new C4636v(sharedPreferencesOnSharedPreferenceChangeListenerC4634u, applicationContext, sharedPreferencesOnSharedPreferenceChangeListenerC4634u.mo9027i());
        this.f18508r = new C9039e(new C9039e.a() { // from class: com.facebook.react.devsupport.F
            @Override // p555t3.C9039e.a
            /* JADX INFO: renamed from: a */
            public final void mo20227a() {
                AbstractC4586Y.m20256P0(this.f18441a);
            }
        }, i10);
        this.f18509s = new e();
        this.f18510t = new LinkedHashMap();
        this.f18513w = new DefaultJSExceptionHandler();
        this.f18485F = new ArrayList();
        this.f18489J = true;
        this.f18490K = true;
        String strMo20318y0 = mo20318y0();
        this.f18511u = new File(applicationContext.getFilesDir(), strMo20318y0 + "ReactNativeDevBundle.js");
        String lowerCase = strMo20318y0.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        File dir = applicationContext.getDir(lowerCase + "_dev_js_split_bundles", 0);
        Intrinsics.checkNotNullExpressionValue(dir, "getDir(...)");
        this.f18512v = dir;
        mo605t(z10);
        if (this.f18497g == null) {
            this.f18497g = new C4630s(reactInstanceDevHelper);
        }
        if (this.f18498h == null) {
            this.f18498h = new C4633t0(new InterfaceC1457h() { // from class: com.facebook.react.devsupport.G
                @Override // p144M.InterfaceC1457h
                public final Object get() {
                    return AbstractC4586Y.m20291h0(this.f18451a);
                }
            });
        }
        if (C1219i.m4569a() && C1212b.m4530E() && (reactInstanceDevHelper instanceof InterfaceC0284a)) {
            this.f18486G = new C0294k((InterfaceC0284a) reactInstanceDevHelper, new Function0() { // from class: com.facebook.react.devsupport.H
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbstractC4586Y.m20293i0(this.f18454a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: A0 */
    private final void m20235A0() {
        AlertDialog alertDialog = this.f18515y;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.f18515y = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final void m20236B0(AbstractC4586Y abstractC4586Y, InterfaceC0147h interfaceC0147h) {
        abstractC4586Y.f18503m.m20435v(interfaceC0147h);
    }

    /* JADX INFO: renamed from: C0 */
    private final void m20237C0(Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            message = "Exception in native call from JS";
        }
        StringBuilder sb2 = new StringBuilder(message);
        for (Throwable cause = exc.getCause(); cause != null; cause = cause.getCause()) {
            sb2.append("\n\n");
            sb2.append(cause.getMessage());
        }
        if (!(exc instanceof JavascriptException)) {
            m20311j1(sb2.toString(), exc);
        } else {
            AbstractC1026a.m3960k("ReactNative", "Exception in native call from JS", exc);
            m20292h1(exc.getMessage(), new InterfaceC0150k[0], -1, EnumC0146g.JS);
        }
    }

    /* JADX INFO: renamed from: D0 */
    private final void m20238D0() {
        InterfaceC0143d interfaceC0143d;
        UiThreadUtil.assertOnUiThread();
        if (this.f18483D) {
            C4618m c4618m = this.f18516z;
            if (c4618m != null) {
                c4618m.m20383b(this.f18500j.mo9023e());
            }
            if (!this.f18482C && m20317x0()) {
                m20297k1();
            }
            if (!this.f18481B) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(f18479L.m20321b(this.f18491a));
                m20306q0(this.f18491a, this.f18509s, intentFilter, true);
                this.f18481B = true;
            }
            if (this.f18480A && (interfaceC0143d = this.f18497g) != null) {
                interfaceC0143d.mo575c("Reloading...");
            }
            this.f18503m.m20438y(getClass().getSimpleName(), new d());
            return;
        }
        C4618m c4618m2 = this.f18516z;
        if (c4618m2 != null) {
            c4618m2.m20383b(false);
        }
        if (this.f18482C) {
            m20299l1();
        }
        if (this.f18481B) {
            this.f18491a.unregisterReceiver(this.f18509s);
            this.f18481B = false;
        }
        mo601p();
        m20235A0();
        InterfaceC0143d interfaceC0143d2 = this.f18497g;
        if (interfaceC0143d2 != null) {
            interfaceC0143d2.mo574b();
        }
        C0294k c0294k = this.f18486G;
        if (c0294k != null) {
            c0294k.m1117j();
        }
        this.f18503m.m20430j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public static final void m20239G0(AbstractC4586Y abstractC4586Y) {
        abstractC4586Y.m20238D0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final void m20241H0(final Exception exc) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.O
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4586Y.m20243I0(exc, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public static final void m20243I0(Exception exc, AbstractC4586Y abstractC4586Y) {
        if (exc instanceof C9036b) {
            abstractC4586Y.m20311j1(exc.getMessage(), exc);
        } else {
            abstractC4586Y.m20311j1(abstractC4586Y.f18491a.getString(AbstractC4774n.f18975A), exc);
        }
    }

    /* JADX INFO: renamed from: J0 */
    private final void m20245J0(ReactContext reactContext) {
        if (this.f18499i == reactContext) {
            return;
        }
        this.f18499i = reactContext;
        C4618m c4618m = this.f18516z;
        if (c4618m != null) {
            c4618m.m20383b(false);
        }
        if (reactContext != null) {
            this.f18516z = new C4618m(reactContext);
        }
        if (reactContext != null) {
            try {
                URL url = new URL(mo608w());
                String path = url.getPath();
                if (path != null) {
                    path = path.substring(1);
                    Intrinsics.checkNotNullExpressionValue(path, "substring(...)");
                }
                ((HMRClient) reactContext.getJSModule(HMRClient.class)).setup("android", path, url.getHost(), url.getPort() != -1 ? url.getPort() : url.getDefaultPort(), this.f18500j.mo9026h(), url.getProtocol());
            } catch (MalformedURLException e10) {
                m20311j1(e10.getMessage(), e10);
            }
        }
        m20309F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final ColorStateList m20247K0(Context context) {
        ColorStateList colorStateListM21664b = C4955a.m21664b(context);
        if (colorStateListM21664b != null) {
            return colorStateListM21664b;
        }
        if (C8162b.m35171a(context)) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(-1);
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
            return colorStateListValueOf;
        }
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(-16777216);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf2, "valueOf(...)");
        return colorStateListValueOf2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public final ColorStateList m20249L0(Context context) {
        ColorStateList colorStateListM21667e = C4955a.m21667e(context);
        if (colorStateListM21667e != null) {
            return colorStateListM21667e;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-7829368);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        return colorStateListValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public static final void m20251M0(AbstractC4586Y abstractC4586Y, boolean z10) {
        abstractC4586Y.f18500j.mo9025g(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static final void m20253N0(AbstractC4586Y abstractC4586Y, boolean z10) {
        abstractC4586Y.f18500j.mo9021c(z10);
        abstractC4586Y.mo603r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static final void m20256P0(AbstractC4586Y abstractC4586Y) {
        abstractC4586Y.mo584E();
    }

    /* JADX INFO: renamed from: Q0 */
    private final void m20258Q0(String str) {
        try {
            URL url = new URL(str);
            int port = url.getPort() != -1 ? url.getPort() : url.getDefaultPort();
            InterfaceC0143d interfaceC0143d = this.f18497g;
            if (interfaceC0143d != null) {
                String string = this.f18491a.getString(AbstractC4774n.f19013q, url.getHost() + ":" + port);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                interfaceC0143d.mo575c(string);
            }
            this.f18480A = true;
        } catch (MalformedURLException e10) {
            AbstractC1026a.m3959j("ReactNative", "Bundle url format is invalid. \n\n" + e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static final void m20260R0(final AbstractC4586Y abstractC4586Y) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.N
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4586Y.m20262S0(this.f18467a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static final void m20262S0(AbstractC4586Y abstractC4586Y) {
        InterfaceC0286c interfaceC0286cMo1100d;
        InterfaceC4637v0 interfaceC4637v0 = abstractC4586Y.f18492b;
        if (!(interfaceC4637v0 instanceof InterfaceC0284a) || (interfaceC0286cMo1100d = ((InterfaceC0284a) interfaceC4637v0).mo1100d()) == null || interfaceC0286cMo1100d.pauseAndAnalyzeBackgroundTrace()) {
            return;
        }
        abstractC4586Y.mo610y(EnumC0141b.PERFORMANCE.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public static final void m20264T0(AbstractC4586Y abstractC4586Y) {
        InterfaceC0286c interfaceC0286cMo1100d;
        InterfaceC4637v0 interfaceC4637v0 = abstractC4586Y.f18492b;
        if (!(interfaceC4637v0 instanceof InterfaceC0284a) || (interfaceC0286cMo1100d = ((InterfaceC0284a) interfaceC4637v0).mo1100d()) == null) {
            return;
        }
        interfaceC0286cMo1100d.resumeBackgroundTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public static final void m20268V0(AbstractC4586Y abstractC4586Y) {
        C0294k c0294k = abstractC4586Y.f18486G;
        if (c0294k != null) {
            c0294k.m1117j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public static final void m20270W0(AbstractC4586Y abstractC4586Y) {
        C0294k c0294k = abstractC4586Y.f18486G;
        if (c0294k != null) {
            c0294k.m1118l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static final void m20272X0(final AbstractC4586Y abstractC4586Y) {
        Activity activityMo1099a = abstractC4586Y.f18492b.mo1099a();
        if (activityMo1099a == null || activityMo1099a.isFinishing()) {
            AbstractC1026a.m3959j("ReactNative", "Unable to launch change bundle location because react activity is not available");
        } else {
            C4600g.f18564a.m20366e(activityMo1099a, abstractC4586Y.f18500j, new C4600g.a() { // from class: com.facebook.react.devsupport.M
                @Override // com.facebook.react.devsupport.C4600g.a
                /* JADX INFO: renamed from: a */
                public final void mo20234a(String str) {
                    AbstractC4586Y.m20274Y0(this.f18466a, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static final void m20274Y0(AbstractC4586Y abstractC4586Y, String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        abstractC4586Y.f18500j.mo9027i().m11015g(host);
        abstractC4586Y.mo603r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static final void m20276Z0(AbstractC4586Y abstractC4586Y) {
        InterfaceC2303a interfaceC2303a = abstractC4586Y.f18500j;
        interfaceC2303a.mo9020b(!interfaceC2303a.mo9019a());
        abstractC4586Y.f18492b.mo11448i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final void m20278a1(AbstractC4586Y abstractC4586Y) {
        boolean zMo9026h = abstractC4586Y.f18500j.mo9026h();
        abstractC4586Y.f18500j.mo9021c(!zMo9026h);
        ReactContext reactContext = abstractC4586Y.f18499i;
        if (reactContext != null) {
            if (zMo9026h) {
                HMRClient hMRClient = (HMRClient) reactContext.getJSModule(HMRClient.class);
                if (hMRClient != null) {
                    hMRClient.disable();
                }
            } else {
                HMRClient hMRClient2 = (HMRClient) reactContext.getJSModule(HMRClient.class);
                if (hMRClient2 != null) {
                    hMRClient2.enable();
                }
            }
        }
        if (zMo9026h || abstractC4586Y.f18500j.mo9024f()) {
            return;
        }
        Context context = abstractC4586Y.f18491a;
        Toast.makeText(context, context.getString(AbstractC4774n.f19010n), 1).show();
        abstractC4586Y.f18500j.mo9029k(true);
        abstractC4586Y.mo603r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static final void m20280b1(AbstractC4586Y abstractC4586Y) {
        if (!abstractC4586Y.f18500j.mo9023e()) {
            Activity activityMo1099a = abstractC4586Y.f18492b.mo1099a();
            if (activityMo1099a == null) {
                AbstractC1026a.m3959j("ReactNative", "Unable to get reference to react activity");
            } else {
                C4618m.f18606d.m20387d(activityMo1099a);
            }
        }
        InterfaceC2303a interfaceC2303a = abstractC4586Y.f18500j;
        interfaceC2303a.mo9025g(!interfaceC2303a.mo9023e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static final void m20282c1(AbstractC4586Y abstractC4586Y) {
        Intent intent = new Intent(abstractC4586Y.f18491a, (Class<?>) AbstractC4638w.class);
        intent.setFlags(268435456);
        abstractC4586Y.f18491a.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static final void m20284d1(InterfaceC0144e[] interfaceC0144eArr, AbstractC4586Y abstractC4586Y, DialogInterface dialogInterface, int i10) {
        interfaceC0144eArr[i10].mo578a();
        abstractC4586Y.f18515y = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static final void m20286e1(AbstractC4586Y abstractC4586Y, DialogInterface dialogInterface) {
        abstractC4586Y.f18515y = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final void m20288f1(AbstractC4586Y abstractC4586Y) {
        if (!abstractC4586Y.f18500j.mo9024f() && abstractC4586Y.f18500j.mo9026h()) {
            Context context = abstractC4586Y.f18491a;
            Toast.makeText(context, context.getString(AbstractC4774n.f19009m), 1).show();
            abstractC4586Y.f18500j.mo9021c(false);
        }
        abstractC4586Y.mo603r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static final void m20290g1(AbstractC4586Y abstractC4586Y) {
        InterfaceC0145f.m579G(abstractC4586Y, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final Context m20291h0(AbstractC4586Y abstractC4586Y) {
        Activity activityMo1099a = abstractC4586Y.f18492b.mo1099a();
        if (activityMo1099a == null || activityMo1099a.isFinishing()) {
            return null;
        }
        return activityMo1099a;
    }

    /* JADX INFO: renamed from: h1 */
    private final void m20292h1(final String str, final InterfaceC0150k[] interfaceC0150kArr, final int i10, final EnumC0146g enumC0146g) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.I
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4586Y.m20294i1(this.f18455a, str, interfaceC0150kArr, i10, enumC0146g);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final Unit m20293i0(AbstractC4586Y abstractC4586Y) {
        abstractC4586Y.mo610y(EnumC0141b.PERFORMANCE.toString());
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static final void m20294i1(AbstractC4586Y abstractC4586Y, String str, InterfaceC0150k[] interfaceC0150kArr, int i10, EnumC0146g enumC0146g) {
        InterfaceC9041g interfaceC9041g;
        abstractC4586Y.m20303n1(str, interfaceC0150kArr, i10, enumC0146g);
        if (abstractC4586Y.f18514x == null) {
            InterfaceC9041g interfaceC9041gMo589d = abstractC4586Y.mo589d(NativeRedBoxSpec.NAME);
            if (interfaceC9041gMo589d == null) {
                interfaceC9041gMo589d = new C4557C0(abstractC4586Y);
                interfaceC9041gMo589d.mo20208e(NativeRedBoxSpec.NAME);
            }
            abstractC4586Y.f18514x = interfaceC9041gMo589d;
        }
        InterfaceC9041g interfaceC9041g2 = abstractC4586Y.f18514x;
        if ((interfaceC9041g2 == null || !interfaceC9041g2.mo20204a()) && (interfaceC9041g = abstractC4586Y.f18514x) != null) {
            interfaceC9041g.show();
        }
    }

    /* JADX INFO: renamed from: k1 */
    private final void m20297k1() {
        Object systemService = this.f18491a.getSystemService("sensor");
        Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.f18508r.m38756e((SensorManager) systemService);
        this.f18482C = true;
    }

    /* JADX INFO: renamed from: l1 */
    private final void m20299l1() {
        this.f18508r.m38757f();
        this.f18482C = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public static final void m20301m1(AbstractC4586Y abstractC4586Y) {
        InterfaceC2303a interfaceC2303a = abstractC4586Y.f18500j;
        interfaceC2303a.mo9020b(!interfaceC2303a.mo9019a());
        abstractC4586Y.f18492b.mo11448i();
    }

    /* JADX INFO: renamed from: n1 */
    private final void m20303n1(String str, InterfaceC0150k[] interfaceC0150kArr, int i10, EnumC0146g enumC0146g) {
        this.f18504n = str;
        this.f18505o = interfaceC0150kArr;
        this.f18507q = i10;
        this.f18506p = enumC0146g;
    }

    /* JADX INFO: renamed from: q0 */
    private final void m20306q0(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, boolean z10) {
        if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
            context.registerReceiver(broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, z10 ? 2 : 4);
        }
    }

    /* JADX INFO: renamed from: v0 */
    private final String m20307v0() {
        try {
            return this.f18492b.mo11446e().toString();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: A */
    public InterfaceC0149j mo580A() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: B */
    public void mo581B() {
        if (this.f18483D) {
            this.f18503m.m20437x();
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: C */
    public boolean mo582C() {
        if (this.f18483D && this.f18511u.exists()) {
            try {
                String packageName = this.f18491a.getPackageName();
                PackageManager packageManager = this.f18491a.getPackageManager();
                if (packageManager != null) {
                    if (this.f18511u.lastModified() > packageManager.getPackageInfo(packageName, 0).lastUpdateTime) {
                        C8014J c8014j = C8014J.f30729a;
                        String str = String.format(Locale.US, "/data/local/tmp/exopackage/%s//secondary-dex", Arrays.copyOf(new Object[]{packageName}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        File file = new File(str);
                        return !file.exists() || this.f18511u.lastModified() > file.lastModified();
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                AbstractC1026a.m3959j("ReactNative", "DevSupport is unable to get current app info");
            }
        }
        return false;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: D */
    public final InterfaceC0150k[] mo583D() {
        return this.f18505o;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: E */
    public void mo584E() {
        RCTNativeAppEventEmitter rCTNativeAppEventEmitter;
        AlertDialog alertDialog;
        ListView listView;
        TracingState tracingState;
        String string;
        InterfaceC0144e interfaceC0144e;
        if (this.f18515y == null && this.f18483D && m20313s0() && !ActivityManager.isUserAMonkey()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashSet hashSet = new HashSet();
            linkedHashMap.put(this.f18491a.getString(AbstractC4774n.f19022z), new InterfaceC0144e() { // from class: com.facebook.react.devsupport.P
                @Override // p016B3.InterfaceC0144e
                /* JADX INFO: renamed from: a */
                public final void mo578a() {
                    AbstractC4586Y.m20288f1(this.f18470a);
                }
            });
            if (this.f18500j.mo9028j()) {
                boolean z10 = this.f18484E;
                String string2 = this.f18491a.getString(z10 ? AbstractC4774n.f19004h : AbstractC4774n.f19005i);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                if (!z10) {
                    hashSet.add(string2);
                }
                linkedHashMap.put(string2, new InterfaceC0144e() { // from class: com.facebook.react.devsupport.V
                    @Override // p016B3.InterfaceC0144e
                    /* JADX INFO: renamed from: a */
                    public final void mo578a() {
                        AbstractC4586Y.m20290g1(this.f18476a);
                    }
                });
            }
            if (C1212b.m4530E()) {
                boolean z11 = this.f18484E;
                InterfaceC0011f interfaceC0011f = this.f18488I;
                if (interfaceC0011f == null || (tracingState = interfaceC0011f.getTracingState()) == null) {
                    tracingState = TracingState.DISABLED;
                }
                int[] iArr = b.f18517a;
                int i10 = iArr[tracingState.ordinal()];
                if (i10 == 1) {
                    string = this.f18491a.getString(AbstractC4774n.f19017u);
                } else if (i10 == 2) {
                    string = this.f18491a.getString(AbstractC4774n.f19018v);
                } else {
                    if (i10 != 3) {
                        throw new C8206k();
                    }
                    string = this.f18491a.getString(AbstractC4774n.f19020x);
                }
                Intrinsics.m34619d(string);
                if (!z11 || tracingState == TracingState.ENABLED_IN_CDP_MODE) {
                    hashSet.add(string);
                }
                int i11 = iArr[tracingState.ordinal()];
                if (i11 == 1) {
                    interfaceC0144e = new InterfaceC0144e() { // from class: com.facebook.react.devsupport.W
                        @Override // p016B3.InterfaceC0144e
                        /* JADX INFO: renamed from: a */
                        public final void mo578a() {
                            AbstractC4586Y.m20260R0(this.f18477a);
                        }
                    };
                } else if (i11 == 2) {
                    interfaceC0144e = new InterfaceC0144e() { // from class: com.facebook.react.devsupport.y
                        @Override // p016B3.InterfaceC0144e
                        /* JADX INFO: renamed from: a */
                        public final void mo578a() {
                            AbstractC4586Y.m20266U0();
                        }
                    };
                } else {
                    if (i11 != 3) {
                        throw new C8206k();
                    }
                    interfaceC0144e = new InterfaceC0144e() { // from class: com.facebook.react.devsupport.X
                        @Override // p016B3.InterfaceC0144e
                        /* JADX INFO: renamed from: a */
                        public final void mo578a() {
                            AbstractC4586Y.m20264T0(this.f18478a);
                        }
                    };
                }
                linkedHashMap.put(string, interfaceC0144e);
            }
            if (C1212b.m4530E()) {
                boolean z12 = this.f18484E;
                C0294k c0294k = this.f18486G;
                String string3 = (c0294k == null || !c0294k.m1119o()) ? this.f18491a.getString(AbstractC4774n.f19021y) : this.f18491a.getString(AbstractC4774n.f19019w);
                Intrinsics.m34619d(string3);
                if (!z12) {
                    hashSet.add(string3);
                }
                C0294k c0294k2 = this.f18486G;
                linkedHashMap.put(string3, (c0294k2 == null || !c0294k2.m1119o()) ? new InterfaceC0144e() { // from class: com.facebook.react.devsupport.A
                    @Override // p016B3.InterfaceC0144e
                    /* JADX INFO: renamed from: a */
                    public final void mo578a() {
                        AbstractC4586Y.m20270W0(this.f18411a);
                    }
                } : new InterfaceC0144e() { // from class: com.facebook.react.devsupport.z
                    @Override // p016B3.InterfaceC0144e
                    /* JADX INFO: renamed from: a */
                    public final void mo578a() {
                        AbstractC4586Y.m20268V0(this.f18681a);
                    }
                });
            }
            linkedHashMap.put(this.f18491a.getString(AbstractC4774n.f18998b), new InterfaceC0144e() { // from class: com.facebook.react.devsupport.B
                @Override // p016B3.InterfaceC0144e
                /* JADX INFO: renamed from: a */
                public final void mo578a() {
                    AbstractC4586Y.m20272X0(this.f18413a);
                }
            });
            linkedHashMap.put(this.f18491a.getString(AbstractC4774n.f19012p), new InterfaceC0144e() { // from class: com.facebook.react.devsupport.C
                @Override // p016B3.InterfaceC0144e
                /* JADX INFO: renamed from: a */
                public final void mo578a() {
                    AbstractC4586Y.m20276Z0(this.f18415a);
                }
            });
            String string4 = this.f18500j.mo9026h() ? this.f18491a.getString(AbstractC4774n.f19011o) : this.f18491a.getString(AbstractC4774n.f19008l);
            Intrinsics.m34619d(string4);
            linkedHashMap.put(string4, new InterfaceC0144e() { // from class: com.facebook.react.devsupport.D
                @Override // p016B3.InterfaceC0144e
                /* JADX INFO: renamed from: a */
                public final void mo578a() {
                    AbstractC4586Y.m20278a1(this.f18437a);
                }
            });
            if (!C1212b.m4530E()) {
                String string5 = this.f18500j.mo9023e() ? this.f18491a.getString(AbstractC4774n.f19016t) : this.f18491a.getString(AbstractC4774n.f19015s);
                Intrinsics.m34619d(string5);
                linkedHashMap.put(string5, new InterfaceC0144e() { // from class: com.facebook.react.devsupport.Q
                    @Override // p016B3.InterfaceC0144e
                    /* JADX INFO: renamed from: a */
                    public final void mo578a() {
                        AbstractC4586Y.m20280b1(this.f18471a);
                    }
                });
                linkedHashMap.put(this.f18491a.getString(AbstractC4774n.f18976B), new InterfaceC0144e() { // from class: com.facebook.react.devsupport.S
                    @Override // p016B3.InterfaceC0144e
                    /* JADX INFO: renamed from: a */
                    public final void mo578a() {
                        AbstractC4586Y.m20282c1(this.f18472a);
                    }
                });
            }
            if (!this.f18510t.isEmpty()) {
                linkedHashMap.putAll(this.f18510t);
            }
            Collection collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            final InterfaceC0144e[] interfaceC0144eArr = (InterfaceC0144e[]) collectionValues.toArray(new InterfaceC0144e[0]);
            Activity activityMo1099a = this.f18492b.mo1099a();
            if (activityMo1099a == null || activityMo1099a.isFinishing()) {
                AbstractC1026a.m3959j("ReactNative", "Unable to launch dev options menu because react activity isn't available");
                return;
            }
            LinearLayout linearLayout = new LinearLayout(activityMo1099a);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(activityMo1099a);
            textView.setText(activityMo1099a.getString(AbstractC4774n.f19006j));
            textView.setPadding(0, 50, 0, 0);
            textView.setGravity(17);
            textView.setTextSize(16.0f);
            textView.setTypeface(textView.getTypeface(), 1);
            linearLayout.addView(textView);
            String strM20307v0 = m20307v0();
            if (strM20307v0 != null) {
                TextView textView2 = new TextView(activityMo1099a);
                textView2.setText(activityMo1099a.getString(AbstractC4774n.f19007k, strM20307v0));
                textView2.setPadding(0, 20, 0, 0);
                textView2.setGravity(17);
                textView2.setTextSize(14.0f);
                linearLayout.addView(textView2);
            }
            Set setKeySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            AlertDialog alertDialogCreate = new AlertDialog.Builder(activityMo1099a).setCustomTitle(linearLayout).setAdapter(new g(activityMo1099a, hashSet, this, (String[]) setKeySet.toArray(new String[0])), new DialogInterface.OnClickListener() { // from class: com.facebook.react.devsupport.T
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    AbstractC4586Y.m20284d1(interfaceC0144eArr, this, dialogInterface, i12);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.react.devsupport.U
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    AbstractC4586Y.m20286e1(this.f18475a, dialogInterface);
                }
            }).create();
            this.f18515y = alertDialogCreate;
            if (alertDialogCreate != null) {
                alertDialogCreate.show();
            }
            if (Build.VERSION.SDK_INT <= 30 && (alertDialog = this.f18515y) != null && (listView = alertDialog.getListView()) != null) {
                int i12 = (int) (((double) activityMo1099a.getResources().getDisplayMetrics().heightPixels) * 0.7d);
                ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(-1, -2);
                }
                layoutParams.height = i12;
                listView.setLayoutParams(layoutParams);
            }
            ReactContext reactContext = this.f18499i;
            if (reactContext == null || (rCTNativeAppEventEmitter = (RCTNativeAppEventEmitter) reactContext.getJSModule(RCTNativeAppEventEmitter.class)) == null) {
                return;
            }
            rCTNativeAppEventEmitter.emit("RCTDevMenuShown", null);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public void m20308E0(String bundleURL, InterfaceC0140a callback) {
        Intrinsics.checkNotNullParameter(bundleURL, "bundleURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_START);
        m20258Q0(bundleURL);
        C4590b.a aVar = new C4590b.a();
        C4636v.m20424o(this.f18503m, new f(aVar, callback), this.f18511u, bundleURL, aVar, null, 16, null);
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: F */
    public void mo585F(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        if (reactContext == this.f18499i) {
            m20245J0(null);
        }
        System.gc();
    }

    /* JADX INFO: renamed from: F0 */
    public void m20309F0() {
        if (UiThreadUtil.isOnUiThread()) {
            m20238D0();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.x
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4586Y.m20239G0(this.f18678a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final void m20310O0(InterfaceC0011f interfaceC0011f) {
        this.f18488I = interfaceC0011f;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: a */
    public Activity mo586a() {
        return this.f18492b.mo1099a();
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: b */
    public View mo587b(String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return this.f18492b.mo11444b(appKey);
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: c */
    public void mo588c(final boolean z10) {
        if (this.f18483D) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.K
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4586Y.m20253N0(this.f18463a, z10);
                }
            });
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: d */
    public InterfaceC9041g mo589d(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        InterfaceC9042h interfaceC9042h = this.f18496f;
        if (interfaceC9042h != null) {
            return interfaceC9042h.mo20078d(moduleName);
        }
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: e */
    public void mo590e(String message, InterfaceC0145f.a listener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC0148i interfaceC0148i = this.f18498h;
        if (interfaceC0148i != null) {
            interfaceC0148i.mo614e(message, listener);
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: f */
    public void mo591f(View view) {
        if (view != null) {
            this.f18492b.mo11447f(view);
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: g */
    public void mo592g(final boolean z10) {
        if (this.f18483D) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.E
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4586Y.m20251M0(this.f18439a, z10);
                }
            });
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: h */
    public void mo593h() {
        InterfaceC0148i interfaceC0148i = this.f18498h;
        if (interfaceC0148i != null) {
            interfaceC0148i.mo615h();
        }
    }

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        if (this.f18483D) {
            m20237C0(e10);
        } else {
            this.f18513w.handleException(e10);
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: i */
    public void mo594i() {
        if (this.f18483D) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.L
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4586Y.m20301m1(this.f18465a);
                }
            });
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: j */
    public final ReactContext mo595j() {
        return this.f18499i;
    }

    /* JADX INFO: renamed from: j1 */
    public void m20311j1(String str, Throwable e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        AbstractC1026a.m3960k("ReactNative", "Exception in native call", e10);
        m20292h1(str, C4566F0.m20228a(e10), -1, EnumC0146g.NATIVE);
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: k */
    public String mo596k() {
        String absolutePath = this.f18511u.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: l */
    public final String mo597l() {
        return this.f18504n;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: m */
    public void mo598m() {
        this.f18503m.m20429i();
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: n */
    public final boolean mo599n() {
        return this.f18483D;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: o */
    public boolean mo600o() {
        return this.f18489J;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: p */
    public void mo601p() {
        InterfaceC9041g interfaceC9041g = this.f18514x;
        if (interfaceC9041g != null) {
            interfaceC9041g.mo20205b();
        }
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: q */
    public void mo602q(ReactContext reactContext) {
        InterfaceC0286c interfaceC0286cMo1100d;
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        if (!this.f18487H) {
            InterfaceC4637v0 interfaceC4637v0 = this.f18492b;
            if (interfaceC4637v0 instanceof InterfaceC0284a) {
                C0294k c0294k = this.f18486G;
                if (c0294k != null && (interfaceC0286cMo1100d = ((InterfaceC0284a) interfaceC4637v0).mo1100d()) != null) {
                    interfaceC0286cMo1100d.addPerfMonitorListener(c0294k);
                }
                if (this.f18484E) {
                    C0294k c0294k2 = this.f18486G;
                    if (c0294k2 != null) {
                        c0294k2.m1118l();
                    }
                    C0294k c0294k3 = this.f18486G;
                    if (c0294k3 != null) {
                        c0294k3.m1120t();
                    }
                }
                this.f18487H = true;
            }
        }
        m20245J0(reactContext);
    }

    /* JADX INFO: renamed from: r0 */
    public final InterfaceC0143d m20312r0() {
        return this.f18497g;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: s */
    public Pair mo604s(Pair errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        Iterator it = this.f18485F.iterator();
        if (!it.hasNext()) {
            return errorInfo;
        }
        AbstractC3267b.m12643a(it.next());
        throw null;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m20313s0() {
        return this.f18490K;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: t */
    public final void mo605t(boolean z10) {
        this.f18483D = z10;
        m20309F0();
    }

    /* JADX INFO: renamed from: t0 */
    public final C4636v m20314t0() {
        return this.f18503m;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: u */
    public final EnumC0146g mo606u() {
        return this.f18506p;
    }

    /* JADX INFO: renamed from: u0 */
    public final String m20315u0() {
        return this.f18493c;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: v */
    public String mo607v() {
        return this.f18502l;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: w */
    public String mo608w() {
        String strM20434u;
        String str = this.f18493c;
        return (str == null || (strM20434u = this.f18503m.m20434u(str)) == null) ? "" : strM20434u;
    }

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC4637v0 m20316w0() {
        return this.f18492b;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: x */
    public void mo609x(final InterfaceC0147h callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        new Runnable() { // from class: com.facebook.react.devsupport.J
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4586Y.m20236B0(this.f18461a, callback);
            }
        }.run();
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m20317x0() {
        return this.f18501k;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: y */
    public void mo610y(String str) {
        this.f18503m.m20436w(this.f18499i, this.f18491a.getString(AbstractC4774n.f19014r), str);
    }

    /* JADX INFO: renamed from: y0 */
    protected abstract String mo20318y0();

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: z */
    public void mo611z(String optionName, InterfaceC0144e optionHandler) {
        Intrinsics.checkNotNullParameter(optionName, "optionName");
        Intrinsics.checkNotNullParameter(optionHandler, "optionHandler");
        this.f18510t.put(optionName, optionHandler);
    }

    /* JADX INFO: renamed from: z0 */
    protected final void m20319z0() {
        InterfaceC0143d interfaceC0143d = this.f18497g;
        if (interfaceC0143d != null) {
            interfaceC0143d.mo574b();
        }
        this.f18480A = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public static final void m20266U0() {
    }
}
