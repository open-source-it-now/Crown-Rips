package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements InterfaceC3748i {

    /* JADX INFO: renamed from: b */
    private static int f11593b;

    /* JADX INFO: renamed from: c */
    private static Field f11594c;

    /* JADX INFO: renamed from: d */
    private static Field f11595d;

    /* JADX INFO: renamed from: e */
    private static Field f11596e;

    /* JADX INFO: renamed from: a */
    private Activity f11597a;

    /* JADX INFO: renamed from: b */
    private static void m12654b() {
        try {
            f11593b = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f11595d = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f11596e = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f11594c = declaredField3;
            declaredField3.setAccessible(true);
            f11593b = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.InterfaceC3748i
    /* JADX INFO: renamed from: a */
    public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
        if (aVar != AbstractC3745f.a.ON_DESTROY) {
            return;
        }
        if (f11593b == 0) {
            m12654b();
        }
        if (f11593b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f11597a.getSystemService("input_method");
            try {
                Object obj = f11594c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f11595d.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    f11596e.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (ClassCastException unused2) {
                            }
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
