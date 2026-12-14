package p112J3;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1035a implements InterfaceC1036b {

    /* JADX INFO: renamed from: a */
    public static final C1035a f3403a = new C1035a();

    /* JADX INFO: renamed from: J3.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements InterfaceC1036b.a {

        /* JADX INFO: renamed from: a */
        private final Choreographer f3404a;

        public a() {
            Choreographer choreographer = Choreographer.getInstance();
            Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
            this.f3404a = choreographer;
        }

        @Override // p112J3.InterfaceC1036b.a
        /* JADX INFO: renamed from: a */
        public void mo4007a(Choreographer.FrameCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f3404a.postFrameCallback(callback);
        }

        @Override // p112J3.InterfaceC1036b.a
        /* JADX INFO: renamed from: b */
        public void mo4008b(Choreographer.FrameCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f3404a.removeFrameCallback(callback);
        }
    }

    private C1035a() {
    }

    /* JADX INFO: renamed from: b */
    public static final C1035a m4005b() {
        return f3403a;
    }

    @Override // p112J3.InterfaceC1036b
    /* JADX INFO: renamed from: a */
    public InterfaceC1036b.a mo4006a() {
        UiThreadUtil.assertOnUiThread();
        return new a();
    }
}
