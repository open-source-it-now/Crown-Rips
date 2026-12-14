package com.facebook.react.devsupport;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.devsupport.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4618m {

    /* JADX INFO: renamed from: d */
    public static final a f18606d = new a(null);

    /* JADX INFO: renamed from: a */
    private final ReactContext f18607a;

    /* JADX INFO: renamed from: b */
    private final WindowManager f18608b;

    /* JADX INFO: renamed from: c */
    private FrameLayout f18609c;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final boolean m20385b(Context context, Intent intent) {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || intent.resolveActivity(packageManager) == null) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final boolean m20386c(Context context) {
            return Settings.canDrawOverlays(context);
        }

        /* JADX INFO: renamed from: d */
        public final void m20387d(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Settings.canDrawOverlays(context)) {
                return;
            }
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
            intent.setFlags(268435456);
            AbstractC1026a.m3944F("ReactNative", "Overlay permissions needs to be granted in order for react native apps to run in dev mode");
            if (m20385b(context, intent)) {
                context.startActivity(intent);
            }
        }

        private a() {
        }
    }

    public C4618m(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f18607a = reactContext;
        Object systemService = reactContext.getSystemService("window");
        Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f18608b = (WindowManager) systemService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m20382c(boolean z10, C4618m c4618m) {
        FrameLayout frameLayout;
        if (z10 && c4618m.f18609c == null) {
            if (!f18606d.m20386c(c4618m.f18607a)) {
                AbstractC1026a.m3951b("ReactNative", "Wait for overlay permission to be set");
                return;
            } else {
                c4618m.f18609c = new C4597e0(c4618m.f18607a);
                c4618m.f18608b.addView(c4618m.f18609c, new WindowManager.LayoutParams(-1, -1, C4568G0.f18453b, 24, -3));
                return;
            }
        }
        if (z10 || (frameLayout = c4618m.f18609c) == null) {
            return;
        }
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        c4618m.f18608b.removeView(c4618m.f18609c);
        c4618m.f18609c = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m20383b(final boolean z10) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.l
            @Override // java.lang.Runnable
            public final void run() {
                C4618m.m20382c(z10, this);
            }
        });
    }
}
