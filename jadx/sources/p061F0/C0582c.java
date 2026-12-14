package p061F0;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0582c implements InterfaceC0581b {

    /* JADX INFO: renamed from: b */
    public static final C0582c f2009b = new C0582c();

    private C0582c() {
    }

    @Override // p061F0.InterfaceC0581b
    /* JADX INFO: renamed from: a */
    public Rect mo2353a(Activity activity) throws Exception {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (C0580a.f2005a.m2352a(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                Intrinsics.m34620e(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof NoSuchFieldException) && !(e10 instanceof NoSuchMethodException) && !(e10 instanceof IllegalAccessException) && !(e10 instanceof InvocationTargetException)) {
                throw e10;
            }
            Log.w(InterfaceC0581b.f2006a.m2355b(), e10);
            AbstractC0585f.m2361f(activity, rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        C0580a c0580a = C0580a.f2005a;
        if (!c0580a.m2352a(activity)) {
            int iM2360e = AbstractC0585f.m2360e(activity);
            int i10 = rect.bottom;
            if (i10 + iM2360e == point.y) {
                rect.bottom = i10 + iM2360e;
            } else {
                int i11 = rect.right;
                if (i11 + iM2360e == point.x) {
                    rect.right = i11 + iM2360e;
                } else if (rect.left == iM2360e) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !c0580a.m2352a(activity)) {
            Intrinsics.m34619d(defaultDisplay);
            DisplayCutout displayCutoutM2359d = AbstractC0585f.m2359d(defaultDisplay);
            if (displayCutoutM2359d != null) {
                int i12 = rect.left;
                C0589j c0589j = C0589j.f2016a;
                if (i12 == c0589j.m2365b(displayCutoutM2359d)) {
                    rect.left = 0;
                }
                if (point.x - rect.right == c0589j.m2366c(displayCutoutM2359d)) {
                    rect.right += c0589j.m2366c(displayCutoutM2359d);
                }
                if (rect.top == c0589j.m2367d(displayCutoutM2359d)) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == c0589j.m2364a(displayCutoutM2359d)) {
                    rect.bottom += c0589j.m2364a(displayCutoutM2359d);
                }
            }
        }
        return rect;
    }
}
