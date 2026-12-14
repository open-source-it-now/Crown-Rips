package com.facebook.react.modules.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.AbstractC3714w;
import com.facebook.fbreact.specs.NativeDialogManagerAndroidSpec;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p160N3.InterfaceC1700a;
import p462l8.AbstractC8213r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0003\"#$B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000eR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0018\u00010\u001dR\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, m34231d2 = {"Lcom/facebook/react/modules/dialog/DialogModule;", "Lcom/facebook/fbreact/specs/NativeDialogManagerAndroidSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "", "", "getTypedExportedConstants", "()Ljava/util/Map;", "", "initialize", "()V", "onHostPause", "onHostDestroy", "onHostResume", "Lcom/facebook/react/bridge/ReadableMap;", "options", "Lcom/facebook/react/bridge/Callback;", "errorCallback", "actionCallback", "showAlert", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;Lcom/facebook/react/bridge/Callback;)V", "invalidate", "", "isInForeground", "Z", "Lcom/facebook/react/modules/dialog/DialogModule$c;", "getFragmentManagerHelper", "()Lcom/facebook/react/modules/dialog/DialogModule$c;", "fragmentManagerHelper", "Companion", "c", "a", "b", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = "DialogManagerAndroid")
public final class DialogModule extends NativeDialogManagerAndroidSpec implements LifecycleEventListener {
    public static final String FRAGMENT_TAG = "com.facebook.catalyst.react.dialog.DialogModule";
    private static final String KEY_CANCELABLE = "cancelable";
    private static final String KEY_ITEMS = "items";
    private static final String KEY_MESSAGE = "message";
    private static final String KEY_TITLE = "title";
    public static final String NAME = "DialogManagerAndroid";
    private boolean isInForeground;
    public static final String ACTION_BUTTON_CLICKED = "buttonClicked";
    public static final String ACTION_DISMISSED = "dismissed";
    private static final String KEY_BUTTON_POSITIVE = "buttonPositive";
    private static final String KEY_BUTTON_NEGATIVE = "buttonNegative";
    private static final String KEY_BUTTON_NEUTRAL = "buttonNeutral";
    private static final Map<String, Object> CONSTANTS = AbstractC7944L.m34336l(AbstractC8213r.m35247a(ACTION_BUTTON_CLICKED, ACTION_BUTTON_CLICKED), AbstractC8213r.m35247a(ACTION_DISMISSED, ACTION_DISMISSED), AbstractC8213r.m35247a(KEY_BUTTON_POSITIVE, -1), AbstractC8213r.m35247a(KEY_BUTTON_NEGATIVE, -2), AbstractC8213r.m35247a(KEY_BUTTON_NEUTRAL, -3));

    /* JADX INFO: renamed from: com.facebook.react.modules.dialog.DialogModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class DialogInterfaceOnClickListenerC4727a implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: a */
        private final Callback f18899a;

        /* JADX INFO: renamed from: b */
        private boolean f18900b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ DialogModule f18901c;

        public DialogInterfaceOnClickListenerC4727a(DialogModule dialogModule, Callback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f18901c = dialogModule;
            this.f18899a = callback;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int i10) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            if (this.f18900b || !this.f18901c.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            this.f18899a.invoke(DialogModule.ACTION_BUTTON_CLICKED, Integer.valueOf(i10));
            this.f18900b = true;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (this.f18900b || !this.f18901c.getReactApplicationContext().hasActiveReactInstance()) {
                return;
            }
            this.f18899a.invoke(DialogModule.ACTION_DISMISSED);
            this.f18900b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.react.modules.dialog.DialogModule$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class C4729c {

        /* JADX INFO: renamed from: a */
        private final AbstractC3714w f18902a;

        /* JADX INFO: renamed from: b */
        private DialogInterfaceOnClickListenerC4730a f18903b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ DialogModule f18904c;

        public C4729c(DialogModule dialogModule, AbstractC3714w fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            this.f18904c = dialogModule;
            this.f18902a = fragmentManager;
        }

        /* JADX INFO: renamed from: a */
        public final void m20667a() {
            DialogInterfaceOnClickListenerC4730a dialogInterfaceOnClickListenerC4730a;
            if (this.f18904c.isInForeground && (dialogInterfaceOnClickListenerC4730a = (DialogInterfaceOnClickListenerC4730a) this.f18902a.m16099j0(DialogModule.FRAGMENT_TAG)) != null && dialogInterfaceOnClickListenerC4730a.isResumed()) {
                dialogInterfaceOnClickListenerC4730a.dismiss();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m20668b(Bundle arguments, Callback callback) {
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            UiThreadUtil.assertOnUiThread();
            m20667a();
            DialogInterfaceOnClickListenerC4730a dialogInterfaceOnClickListenerC4730a = new DialogInterfaceOnClickListenerC4730a(callback != null ? new DialogInterfaceOnClickListenerC4727a(this.f18904c, callback) : null, arguments);
            if (!this.f18904c.isInForeground || this.f18902a.m16069P0()) {
                this.f18903b = dialogInterfaceOnClickListenerC4730a;
                return;
            }
            if (arguments.containsKey(DialogModule.KEY_CANCELABLE)) {
                dialogInterfaceOnClickListenerC4730a.setCancelable(arguments.getBoolean(DialogModule.KEY_CANCELABLE));
            }
            dialogInterfaceOnClickListenerC4730a.show(this.f18902a, DialogModule.FRAGMENT_TAG);
        }

        /* JADX INFO: renamed from: c */
        public final void m20669c() {
            UiThreadUtil.assertOnUiThread();
            SoftAssertions.assertCondition(this.f18904c.isInForeground, "showPendingAlert() called in background");
            DialogInterfaceOnClickListenerC4730a dialogInterfaceOnClickListenerC4730a = this.f18903b;
            if (dialogInterfaceOnClickListenerC4730a == null) {
                return;
            }
            m20667a();
            dialogInterfaceOnClickListenerC4730a.show(this.f18902a, DialogModule.FRAGMENT_TAG);
            this.f18903b = null;
        }
    }

    public DialogModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private final C4729c getFragmentManagerHelper() {
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (!(currentActivity instanceof AbstractActivityC3701j)) {
            return null;
        }
        AbstractC3714w supportFragmentManager = ((AbstractActivityC3701j) currentActivity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return new C4729c(this, supportFragmentManager);
    }

    @Override // com.facebook.fbreact.specs.NativeDialogManagerAndroidSpec
    public Map<String, Object> getTypedExportedConstants() {
        return CONSTANTS;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        getReactApplicationContext().addLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.isInForeground = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.isInForeground = true;
        C4729c fragmentManagerHelper = getFragmentManagerHelper();
        if (fragmentManagerHelper != null) {
            fragmentManagerHelper.m20669c();
        } else {
            AbstractC1026a.m3940B(DialogModule.class, "onHostResume called but no FragmentManager found");
        }
    }

    @Override // com.facebook.fbreact.specs.NativeDialogManagerAndroidSpec
    public void showAlert(ReadableMap options, Callback errorCallback, final Callback actionCallback) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        final C4729c fragmentManagerHelper = getFragmentManagerHelper();
        if (fragmentManagerHelper == null) {
            errorCallback.invoke("Tried to show an alert while not attached to an Activity");
            return;
        }
        final Bundle bundle = new Bundle();
        if (options.hasKey(KEY_TITLE)) {
            bundle.putString(KEY_TITLE, options.getString(KEY_TITLE));
        }
        if (options.hasKey(KEY_MESSAGE)) {
            bundle.putString(KEY_MESSAGE, options.getString(KEY_MESSAGE));
        }
        if (options.hasKey(KEY_BUTTON_POSITIVE)) {
            bundle.putString("button_positive", options.getString(KEY_BUTTON_POSITIVE));
        }
        if (options.hasKey(KEY_BUTTON_NEGATIVE)) {
            bundle.putString("button_negative", options.getString(KEY_BUTTON_NEGATIVE));
        }
        if (options.hasKey(KEY_BUTTON_NEUTRAL)) {
            bundle.putString("button_neutral", options.getString(KEY_BUTTON_NEUTRAL));
        }
        if (options.hasKey("items")) {
            ReadableArray array = options.getArray("items");
            if (array == null) {
                throw new IllegalStateException("Required value was null.");
            }
            CharSequence[] charSequenceArr = new CharSequence[array.size()];
            int size = array.size();
            for (int i10 = 0; i10 < size; i10++) {
                charSequenceArr[i10] = array.getString(i10);
            }
            bundle.putCharSequenceArray("items", charSequenceArr);
        }
        if (options.hasKey(KEY_CANCELABLE)) {
            bundle.putBoolean(KEY_CANCELABLE, options.getBoolean(KEY_CANCELABLE));
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.dialog.b
            @Override // java.lang.Runnable
            public final void run() {
                fragmentManagerHelper.m20668b(bundle, actionCallback);
            }
        });
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }
}
