package com.facebook.reactnative.androidsdk;

import com.facebook.AbstractC4342d0;
import com.facebook.C4336a0;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.util.Timer;
import java.util.TimerTask;
import p160N3.InterfaceC1700a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBProfileModule.NAME)
public class FBProfileModule extends ReactContextBaseJavaModule {
    public static final String NAME = "FBProfile";
    private AbstractC4342d0 mProfileTracker;

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBProfileModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5027a extends TimerTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Timer f20047a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Callback f20048b;

        C5027a(Timer timer, Callback callback) {
            this.f20047a = timer;
            this.f20048b = callback;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f20047a.cancel();
            this.f20048b.invoke(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBProfileModule$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5028b extends AbstractC4342d0 {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Timer f20050d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Callback f20051e;

        C5028b(Timer timer, Callback callback) {
            this.f20050d = timer;
            this.f20051e = callback;
        }

        @Override // com.facebook.AbstractC4342d0
        /* JADX INFO: renamed from: b */
        protected void mo19255b(C4336a0 c4336a0, C4336a0 c4336a1) {
            this.f20050d.cancel();
            FBProfileModule.this.mProfileTracker.m19257d();
            this.f20051e.invoke(AbstractC5035f.m22026m(c4336a1));
        }
    }

    public FBProfileModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void getCurrentProfile(Callback callback) {
        if (C4336a0.m19212b() != null) {
            callback.invoke(AbstractC5035f.m22026m(C4336a0.m19212b()));
            return;
        }
        Timer timer = new Timer();
        synchronized (timer) {
            timer.schedule(new C5027a(timer, callback), 30000L);
            this.mProfileTracker = new C5028b(timer, callback);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }
}
