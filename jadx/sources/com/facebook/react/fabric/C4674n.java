package com.facebook.react.fabric;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p064F3.C0609h;
import p064F3.C0614m;

/* JADX INFO: renamed from: com.facebook.react.fabric.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4674n implements UIManagerListener {

    /* JADX INFO: renamed from: i */
    public static final a f18753i = new a(null);

    /* JADX INFO: renamed from: a */
    private final FabricUIManager f18754a;

    /* JADX INFO: renamed from: b */
    private final C0609h f18755b;

    /* JADX INFO: renamed from: c */
    private final LinkedHashMap f18756c;

    /* JADX INFO: renamed from: d */
    private final LinkedHashMap f18757d;

    /* JADX INFO: renamed from: e */
    private boolean f18758e;

    /* JADX INFO: renamed from: f */
    private final Handler f18759f;

    /* JADX INFO: renamed from: com.facebook.react.fabric.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Bitmap m20539b(View view) {
            if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                return null;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            view.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        private a() {
        }
    }

    public C4674n(FabricUIManager uiManager, C0609h mountingManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        this.f18754a = uiManager;
        this.f18755b = mountingManager;
        this.f18756c = new LinkedHashMap();
        this.f18757d = new LinkedHashMap();
        this.f18759f = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: e */
    private final void m20528e(View view, int i10, Window window) {
        final C4674n c4674n;
        final View view2;
        final int i11;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        final int width = view.getWidth();
        final int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        int i12 = iArr[0];
        int i13 = iArr[1];
        Rect rect = new Rect(i12, i13, i12 + width, i13 + height);
        Rect rect2 = new Rect(AbstractC8056f.m34708c(rect.left, 0), AbstractC8056f.m34708c(rect.top, 0), AbstractC8056f.m34712g(rect.right, window.getDecorView().getWidth()), AbstractC8056f.m34712g(rect.bottom, window.getDecorView().getHeight()));
        if (rect2.isEmpty()) {
            return;
        }
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
        final int i14 = rect2.left - rect.left;
        final int i15 = rect2.top - rect.top;
        try {
            c4674n = this;
            view2 = view;
            i11 = i10;
            try {
                PixelCopy.request(window, rect2, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.facebook.react.fabric.m
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i16) {
                        C4674n.m20529f(width, height, bitmapCreateBitmap, i14, i15, c4674n, i11, view2, i16);
                    }
                }, c4674n.f18759f);
            } catch (IllegalArgumentException unused) {
                bitmapCreateBitmap.recycle();
                Bitmap bitmapM20539b = f18753i.m20539b(view2);
                if (bitmapM20539b != null) {
                    c4674n.m20533l(i11, bitmapM20539b);
                }
            }
        } catch (IllegalArgumentException unused2) {
            c4674n = this;
            view2 = view;
            i11 = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m20529f(int i10, int i11, Bitmap bitmap, int i12, int i13, C4674n c4674n, int i14, View view, int i15) {
        if (i15 == 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, i12, i13, (Paint) null);
            bitmap.recycle();
            c4674n.m20533l(i14, bitmapCreateBitmap);
            return;
        }
        bitmap.recycle();
        Bitmap bitmapM20539b = f18753i.m20539b(view);
        if (bitmapM20539b != null) {
            c4674n.m20533l(i14, bitmapM20539b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m20530h(C4674n c4674n, int i10, int i11) {
        Activity currentActivity;
        C0614m c0614mM2431e = c4674n.f18755b.m2431e(i10);
        if (c0614mM2431e != null && c0614mM2431e.m2499x(i11)) {
            View viewM2498w = c0614mM2431e.m2498w(i11);
            if (viewM2498w.getWidth() <= 0 || viewM2498w.getHeight() <= 0) {
                return;
            }
            Context context = viewM2498w.getContext();
            Window window = null;
            ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
            if (reactContext != null && (currentActivity = reactContext.getCurrentActivity()) != null) {
                window = currentActivity.getWindow();
            }
            if (window != null) {
                c4674n.m20528e(viewM2498w, i11, window);
                return;
            }
            Bitmap bitmapM20539b = f18753i.m20539b(viewM2498w);
            if (bitmapM20539b != null) {
                c4674n.m20533l(i11, bitmapM20539b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m20531j(C4674n c4674n) {
        c4674n.f18756c.clear();
        c4674n.f18757d.clear();
        if (c4674n.f18758e) {
            c4674n.f18758e = false;
            c4674n.f18754a.removeUIManagerEventListener(c4674n);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m20532k() {
        if (this.f18758e) {
            return;
        }
        this.f18758e = true;
        this.f18754a.addUIManagerEventListener(this);
    }

    /* JADX INFO: renamed from: l */
    private final void m20533l(int i10, Bitmap bitmap) {
        this.f18756c.put(Integer.valueOf(i10), bitmap);
        if (this.f18757d.containsKey(Integer.valueOf(i10))) {
            m20532k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m20534n(C4674n c4674n, int i10, int i11) {
        c4674n.f18757d.put(Integer.valueOf(i10), Integer.valueOf(i11));
        if (c4674n.f18756c.containsKey(Integer.valueOf(i10))) {
            c4674n.m20532k();
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uiManager) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        for (Map.Entry entry : this.f18757d.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            C0614m c0614mM2433g = this.f18755b.m2433g(iIntValue2);
            if (c0614mM2433g != null && (bitmap = (Bitmap) this.f18756c.get(Integer.valueOf(iIntValue))) != null) {
                c0614mM2433g.m2489j(iIntValue2, bitmap);
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    /* JADX INFO: renamed from: g */
    public final void m20535g(final int i10, final int i11) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.k
            @Override // java.lang.Runnable
            public final void run() {
                C4674n.m20530h(this.f18741a, i11, i10);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final void m20536i() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.l
            @Override // java.lang.Runnable
            public final void run() {
                C4674n.m20531j(this.f18744a);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final void m20537m(final int i10, final int i11) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.j
            @Override // java.lang.Runnable
            public final void run() {
                C4674n.m20534n(this.f18738a, i10, i11);
            }
        });
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }
}
