package p316a3;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: a3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3203b {

    /* JADX INFO: renamed from: a */
    public static final C3203b f11470a = new C3203b();

    private C3203b() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m12475a(InterfaceC3202a interfaceC3202a, AbstractC1460a abstractC1460a) {
        if (interfaceC3202a == null || abstractC1460a == null) {
            return false;
        }
        Object objM5392B = abstractC1460a.m5392B();
        Intrinsics.checkNotNullExpressionValue(objM5392B, "get(...)");
        Bitmap bitmap = (Bitmap) objM5392B;
        if (interfaceC3202a.m12473a()) {
            bitmap.setHasAlpha(true);
        }
        interfaceC3202a.m12474b(bitmap);
        return true;
    }
}
