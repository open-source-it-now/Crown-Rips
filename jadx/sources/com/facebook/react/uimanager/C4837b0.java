package com.facebook.react.uimanager;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.EditText;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;
import p156N.AbstractC1618W;
import p381f4.InterfaceC6459g;

/* JADX INFO: renamed from: com.facebook.react.uimanager.b0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4837b0 {

    /* JADX INFO: renamed from: a */
    public static final C4837b0 f19293a = new C4837b0();

    private C4837b0() {
    }

    /* JADX INFO: renamed from: a */
    public static final float[] m21108a(Context context) {
        EditText editText = new EditText(context);
        return new float[]{C4878z.m21279g(AbstractC1618W.m6060B(editText)), C4878z.m21279g(AbstractC1618W.m6058A(editText)), C4878z.m21279g(editText.getPaddingTop()), C4878z.m21279g(editText.getPaddingBottom())};
    }

    /* JADX INFO: renamed from: b */
    public static final EventDispatcher m21109b(ReactContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z10 = context instanceof C4831X;
        Object objM21061b = context;
        if (z10) {
            objM21061b = ((C4831X) context).m21061b();
        }
        Intrinsics.m34620e(objM21061b, "null cannot be cast to non-null type com.facebook.react.uimanager.events.EventDispatcherProvider");
        return ((InterfaceC6459g) objM21061b).getEventDispatcher();
    }

    /* JADX INFO: renamed from: c */
    public static final EventDispatcher m21110c(ReactContext context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m21109b(context);
    }

    /* JADX INFO: renamed from: d */
    public static final ReactContext m21111d(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        return (ReactContext) context;
    }

    /* JADX INFO: renamed from: e */
    public static final int m21112e(Context context) {
        if (context instanceof C4831X) {
            return ((C4831X) context).m21062c();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final int m21113f(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof InterfaceC4811J) {
            return ((InterfaceC4811J) view).getRootViewTag();
        }
        Context context = view.getContext();
        if (!(context instanceof C4831X) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        int iM21112e = m21112e(context);
        if (iM21112e == -1) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException("Fabric View [" + view.getId() + "] does not have SurfaceId associated with it"));
        }
        return iM21112e;
    }

    /* JADX INFO: renamed from: g */
    public static final UIManager m21114g(ReactContext context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!context.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain an active React instance."));
            return null;
        }
        UIManager fabricUIManager = context.getFabricUIManager();
        if (fabricUIManager == null) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the instance hasn't been initialized yet."));
        }
        return fabricUIManager;
    }

    /* JADX INFO: renamed from: h */
    public static final UIManager m21115h(ReactContext context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m21114g(context, 2);
    }
}
