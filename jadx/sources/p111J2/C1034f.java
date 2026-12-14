package p111J2;

import android.graphics.Bitmap;
import p146M1.InterfaceC1467h;

/* JADX INFO: renamed from: J2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1034f implements InterfaceC1467h {

    /* JADX INFO: renamed from: a */
    private static C1034f f3402a;

    private C1034f() {
    }

    /* JADX INFO: renamed from: b */
    public static C1034f m4002b() {
        if (f3402a == null) {
            f3402a = new C1034f();
        }
        return f3402a;
    }

    @Override // p146M1.InterfaceC1467h
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo4003a(Bitmap bitmap) {
        bitmap.recycle();
    }
}
