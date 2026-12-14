package p479n2;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p146M1.AbstractC1460a;
import p442k2.InterfaceC7835a;
import p456l2.InterfaceC8158b;

/* JADX INFO: renamed from: n2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8324d implements InterfaceC8321a {

    /* JADX INFO: renamed from: a */
    private final int f31543a;

    /* JADX INFO: renamed from: b */
    private final Class f31544b = C8324d.class;

    public C8324d(int i10) {
        this.f31543a = i10;
    }

    @Override // p479n2.InterfaceC8321a
    /* JADX INFO: renamed from: a */
    public void mo35829a(int i10, int i11, Function0 function0) {
        InterfaceC8321a.a.m35836d(this, i10, i11, function0);
    }

    @Override // p479n2.InterfaceC8321a
    /* JADX INFO: renamed from: b */
    public AbstractC1460a mo35830b(int i10, int i11, int i12) {
        return InterfaceC8321a.a.m35834b(this, i10, i11, i12);
    }

    @Override // p479n2.InterfaceC8321a
    /* JADX INFO: renamed from: c */
    public void mo35831c() {
        InterfaceC8321a.a.m35833a(this);
    }

    @Override // p479n2.InterfaceC8321a
    /* JADX INFO: renamed from: d */
    public void mo35832d(InterfaceC8322b bitmapFramePreparer, InterfaceC8158b bitmapFrameCache, InterfaceC7835a animationBackend, int i10, Function0 function0) {
        Intrinsics.checkNotNullParameter(bitmapFramePreparer, "bitmapFramePreparer");
        Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
        Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
        int i11 = this.f31543a;
        int i12 = 1;
        if (1 <= i11) {
            while (true) {
                int iMo34034a = (i10 + i12) % animationBackend.mo34034a();
                if (AbstractC1026a.m3969t(2)) {
                    AbstractC1026a.m3972w(this.f31544b, "Preparing frame %d, last drawn: %d", Integer.valueOf(iMo34034a), Integer.valueOf(i10));
                }
                if (!bitmapFramePreparer.mo35839a(bitmapFrameCache, animationBackend, iMo34034a)) {
                    return;
                }
                if (i12 == i11) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p479n2.InterfaceC8321a
    public void onStop() {
        InterfaceC8321a.a.m35835c(this);
    }
}
