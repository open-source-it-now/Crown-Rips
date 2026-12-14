package p054E5;

import com.google.gson.C5675h;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: E5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C0526c extends AbstractC0525b {

    /* JADX INFO: renamed from: d */
    private static Class f1731d;

    /* JADX INFO: renamed from: b */
    private final Object f1732b = m2117d();

    /* JADX INFO: renamed from: c */
    private final Field f1733c = m2116c();

    C0526c() {
    }

    /* JADX INFO: renamed from: c */
    private static Field m2116c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Object m2117d() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f1731d = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p054E5.AbstractC0525b
    /* JADX INFO: renamed from: b */
    public void mo2114b(AccessibleObject accessibleObject) {
        if (m2118e(accessibleObject)) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e10) {
            throw new C5675h("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    boolean m2118e(AccessibleObject accessibleObject) {
        if (this.f1732b == null || this.f1733c == null) {
            return false;
        }
        try {
            Long l10 = (Long) f1731d.getMethod("objectFieldOffset", Field.class).invoke(this.f1732b, this.f1733c);
            l10.longValue();
            f1731d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f1732b, accessibleObject, l10, Boolean.TRUE);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
