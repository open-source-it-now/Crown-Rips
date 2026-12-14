package p379f2;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: f2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6429e {

    /* JADX INFO: renamed from: a */
    public static final C6429e f24774a = new C6429e();

    private C6429e() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m27408a(Drawable drawable, Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    /* JADX INFO: renamed from: b */
    public static final int m27409b(int i10) {
        int i11 = i10 >>> 24;
        if (i11 != 0) {
            return i11 != 255 ? -3 : -1;
        }
        return -2;
    }

    /* JADX INFO: renamed from: c */
    public static final int m27410c(int i10, int i11) {
        if (i11 == 255) {
            return i10;
        }
        if (i11 == 0) {
            return i10 & 16777215;
        }
        return (i10 & 16777215) | ((((i10 >>> 24) * (i11 + (i11 >> 7))) >> 8) << 24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m27411d(Drawable drawable, Drawable.Callback callback, InterfaceC6422D interfaceC6422D) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        InterfaceC6421C interfaceC6421C = drawable instanceof InterfaceC6421C ? (InterfaceC6421C) drawable : null;
        if (interfaceC6421C != null) {
            interfaceC6421C.mo27390d(interfaceC6422D);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m27412e(Drawable drawable, C6428d c6428d) {
        if (drawable == null || c6428d == null) {
            return;
        }
        c6428d.m27403a(drawable);
    }
}
