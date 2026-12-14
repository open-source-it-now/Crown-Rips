package p290Y1;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p195Q2.InterfaceC2065a;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2136f;
import p291Y2.C2918b;
import p379f2.C6432h;

/* JADX INFO: renamed from: Y1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2909a implements InterfaceC2065a {

    /* JADX INFO: renamed from: a */
    private final Resources f10428a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2065a f10429b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2065a f10430c;

    public C2909a(Resources resources, InterfaceC2065a interfaceC2065a, InterfaceC2065a interfaceC2065a2) {
        this.f10428a = resources;
        this.f10429b = interfaceC2065a;
        this.f10430c = interfaceC2065a2;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m11376c(InterfaceC2136f interfaceC2136f) {
        return (interfaceC2136f.mo8172F1() == 1 || interfaceC2136f.mo8172F1() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m11377d(InterfaceC2136f interfaceC2136f) {
        return (interfaceC2136f.mo8175c0() == 0 || interfaceC2136f.mo8175c0() == -1) ? false : true;
    }

    @Override // p195Q2.InterfaceC2065a
    /* JADX INFO: renamed from: a */
    public Drawable mo7948a(InterfaceC2135e interfaceC2135e) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("DefaultDrawableFactory#createDrawable");
            }
            if (interfaceC2135e instanceof InterfaceC2136f) {
                InterfaceC2136f interfaceC2136f = (InterfaceC2136f) interfaceC2135e;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f10428a, interfaceC2136f.mo8174Z0());
                if (!m11377d(interfaceC2136f) && !m11376c(interfaceC2136f)) {
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                    }
                    return bitmapDrawable;
                }
                C6432h c6432h = new C6432h(bitmapDrawable, interfaceC2136f.mo8175c0(), interfaceC2136f.mo8172F1());
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
                return c6432h;
            }
            InterfaceC2065a interfaceC2065a = this.f10429b;
            if (interfaceC2065a != null && interfaceC2065a.mo7949b(interfaceC2135e)) {
                Drawable drawableMo7948a = this.f10429b.mo7948a(interfaceC2135e);
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
                return drawableMo7948a;
            }
            InterfaceC2065a interfaceC2065a2 = this.f10430c;
            if (interfaceC2065a2 == null || !interfaceC2065a2.mo7949b(interfaceC2135e)) {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
                return null;
            }
            Drawable drawableMo7948a2 = this.f10430c.mo7948a(interfaceC2135e);
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
            return drawableMo7948a2;
        } catch (Throwable th) {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
            throw th;
        }
    }

    @Override // p195Q2.InterfaceC2065a
    /* JADX INFO: renamed from: b */
    public boolean mo7949b(InterfaceC2135e interfaceC2135e) {
        return true;
    }
}
