package com.airbnb.android.react.lottie;

import android.animation.Animator;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p160N3.InterfaceC1700a;
import p217S0.C2276j;
import p217S0.C2277k;
import p217S0.InterfaceC2254P;
import p217S0.InterfaceC2256S;
import p342c4.InterfaceC4073a;
import p444k4.C7854k;
import p444k4.InterfaceC7855l;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b(\u0010\u001cJ\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010\u001cJ\u0017\u0010*\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010\u001cJ!\u0010,\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b/\u0010-J!\u00101\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b1\u0010-J!\u00102\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b2\u0010-J\u001f\u00105\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u00104\u001a\u000203H\u0017¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b8\u0010-J!\u0010:\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b:\u0010-J\u001f\u0010=\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;H\u0017¢\u0006\u0004\b=\u0010>J\u001f\u0010A\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010@\u001a\u00020?H\u0017¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010C\u001a\u000203H\u0017¢\u0006\u0004\bD\u00106J\u001f\u0010F\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010E\u001a\u000203H\u0017¢\u0006\u0004\bF\u00106J!\u0010H\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010G\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\bH\u0010-J\u001f\u0010J\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010I\u001a\u000203H\u0017¢\u0006\u0004\bJ\u00106J\u001f\u0010L\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010K\u001a\u000203H\u0017¢\u0006\u0004\bL\u00106J\u001f\u0010N\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010M\u001a\u000203H\u0017¢\u0006\u0004\bN\u00106J\u001f\u0010P\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010O\u001a\u000203H\u0017¢\u0006\u0004\bP\u00106J!\u0010R\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\bR\u0010SJ!\u0010U\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010T\u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\bU\u0010SJ#\u0010W\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bW\u0010SJ!\u0010Y\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010V\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bY\u0010ZR \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006`"}, m34231d2 = {"Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "LS0/j;", "Lk4/l;", "<init>", "()V", "view", "Lcom/airbnb/android/react/lottie/h;", "getOrCreatePropertyManager", "(LS0/j;)Lcom/airbnb/android/react/lottie/h;", "Lcom/facebook/react/uimanager/f0;", "getDelegate", "()Lcom/facebook/react/uimanager/f0;", "", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/X;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)LS0/j;", "", "getExportedCustomDirectEventTypeConstants", "", "onAfterUpdateTransaction", "(LS0/j;)V", "root", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(LS0/j;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "", "startFrame", "endFrame", "play", "(LS0/j;II)V", "reset", "pause", "resume", AppMeasurementSdk.ConditionalUserProperty.NAME, "setSourceName", "(LS0/j;Ljava/lang/String;)V", "json", "setSourceJson", "urlString", "setSourceURL", "setSourceDotLottieURI", "", "cacheComposition", "setCacheComposition", "(LS0/j;Z)V", "resizeMode", "setResizeMode", "renderMode", "setRenderMode", "", ReactProgressBarViewManager.PROP_PROGRESS, "setProgress", "(LS0/j;F)V", "", "speed", "setSpeed", "(LS0/j;D)V", "loop", "setLoop", "autoPlay", "setAutoPlay", "imageAssetsFolder", "setImageAssetsFolder", "enableMergePaths", "setEnableMergePathsAndroidForKitKatAndAbove", "applyOpacityToLayers", "setApplyOpacityToLayersAndroid", "enableSafeMode", "setEnableSafeModeAndroid", "hardwareAccelerationAndroid", "setHardwareAccelerationAndroid", "colorFilters", "setColorFilters", "(LS0/j;Lcom/facebook/react/bridge/ReadableArray;)V", "textFilters", "setTextFiltersAndroid", "value", "setTextFiltersIOS", "Lcom/facebook/react/bridge/ReadableMap;", "setDummy", "(LS0/j;Lcom/facebook/react/bridge/ReadableMap;)V", "Ljava/util/WeakHashMap;", "propManagersMap", "Ljava/util/WeakHashMap;", "delegate", "Lcom/facebook/react/uimanager/f0;", "lottie-react-native_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = "LottieAnimationView")
public final class LottieAnimationViewManager extends SimpleViewManager<C2276j> implements InterfaceC7855l {
    private final WeakHashMap<C2276j, C4178h> propManagersMap = new WeakHashMap<>();
    private final InterfaceC4845f0 delegate = new C7854k(this);

    /* JADX INFO: renamed from: com.airbnb.android.react.lottie.LottieAnimationViewManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4170a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C2276j f16964a;

        C4170a(C2276j c2276j) {
            this.f16964a = c2276j;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            C4177g.m18776r(this.f16964a, true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            C4177g.m18776r(this.f16964a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$0(C2276j c2276j, Throwable th) {
        Intrinsics.m34619d(th);
        C4177g.m18774p(c2276j, th);
    }

    private final C4178h getOrCreatePropertyManager(C2276j view) {
        C4178h c4178h = this.propManagersMap.get(view);
        if (c4178h != null) {
            return c4178h;
        }
        C4178h c4178h2 = new C4178h(view);
        this.propManagersMap.put(view, c4178h2);
        return c4178h2;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected InterfaceC4845f0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return C4177g.m18764f();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return C4177g.m18765g();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "LottieAnimationView";
    }

    @Override // p444k4.InterfaceC7855l
    public void setDummy(C2276j view, ReadableMap value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C2276j createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final C2276j c2276jM18763e = C4177g.m18763e(context);
        c2276jM18763e.setFailureListener(new InterfaceC2254P() { // from class: com.airbnb.android.react.lottie.a
            @Override // p217S0.InterfaceC2254P
            public final void onResult(Object obj) {
                LottieAnimationViewManager.createViewInstance$lambda$0(c2276jM18763e, (Throwable) obj);
            }
        });
        c2276jM18763e.m8873j(new InterfaceC2256S() { // from class: com.airbnb.android.react.lottie.b
            @Override // p217S0.InterfaceC2256S
            /* JADX INFO: renamed from: a */
            public final void mo8816a(C2277k c2277k) {
                C4177g.m18775q(c2276jM18763e);
            }
        });
        c2276jM18763e.m8872i(new C4170a(c2276jM18763e));
        return c2276jM18763e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterUpdateTransaction(view);
        getOrCreatePropertyManager(view).m18786a();
    }

    @Override // p444k4.InterfaceC7855l
    public void pause(C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18766h(view);
    }

    @Override // p444k4.InterfaceC7855l
    public void play(C2276j view, int startFrame, int endFrame) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18768j(view, startFrame, endFrame);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C2276j root, String commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        this.delegate.m21139c(root, commandId, args);
    }

    @Override // p444k4.InterfaceC7855l
    public void reset(C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18770l(view);
    }

    @Override // p444k4.InterfaceC7855l
    public void resume(C2276j view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18772n(view);
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "applyOpacityToLayersAndroid")
    public void setApplyOpacityToLayersAndroid(C2276j view, boolean applyOpacityToLayers) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18777s(applyOpacityToLayers, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "autoPlay")
    public void setAutoPlay(C2276j view, boolean autoPlay) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18778t(autoPlay, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "cacheComposition")
    public void setCacheComposition(C2276j view, boolean cacheComposition) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18779u(view, cacheComposition);
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "colorFilters")
    public void setColorFilters(C2276j view, ReadableArray colorFilters) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18780v(colorFilters, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "enableMergePathsAndroidForKitKatAndAbove")
    public void setEnableMergePathsAndroidForKitKatAndAbove(C2276j view, boolean enableMergePaths) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18781w(enableMergePaths, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "enableSafeModeAndroid")
    public void setEnableSafeModeAndroid(C2276j view, boolean enableSafeMode) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18782x(enableSafeMode, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "hardwareAccelerationAndroid")
    public void setHardwareAccelerationAndroid(C2276j view, boolean hardwareAccelerationAndroid) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18783y(hardwareAccelerationAndroid, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "imageAssetsFolder")
    public void setImageAssetsFolder(C2276j view, String imageAssetsFolder) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18784z(imageAssetsFolder, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "loop")
    public void setLoop(C2276j view, boolean loop) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18749A(loop, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = ReactProgressBarViewManager.PROP_PROGRESS)
    public void setProgress(C2276j view, float progress) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18750B(progress, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "renderMode")
    public void setRenderMode(C2276j view, String renderMode) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18751C(renderMode, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "resizeMode")
    public void setResizeMode(C2276j view, String resizeMode) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18752D(resizeMode, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "sourceDotLottieURI")
    public void setSourceDotLottieURI(C2276j view, String urlString) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18753E(urlString, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "sourceJson")
    public void setSourceJson(C2276j view, String json) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18754F(json, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "sourceName")
    public void setSourceName(C2276j view, String name) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18755G(name, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "sourceURL")
    public void setSourceURL(C2276j view, String urlString) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18756H(urlString, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "speed")
    public void setSpeed(C2276j view, double speed) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18757I(speed, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    @InterfaceC4073a(name = "textFiltersAndroid")
    public void setTextFiltersAndroid(C2276j view, ReadableArray textFilters) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4177g.m18758J(textFilters, getOrCreatePropertyManager(view));
    }

    @Override // p444k4.InterfaceC7855l
    public void setTextFiltersIOS(C2276j view, ReadableArray value) {
    }
}
