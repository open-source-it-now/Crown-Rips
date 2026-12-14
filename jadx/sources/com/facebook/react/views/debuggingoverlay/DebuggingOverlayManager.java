package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.SimpleViewManager;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p160N3.InterfaceC1700a;
import p444k4.C7852i;
import p444k4.InterfaceC7853j;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m34231d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/facebook/react/views/debuggingoverlay/b;", "Lk4/j;", "<init>", "()V", "Lcom/facebook/react/uimanager/f0;", "getDelegate", "()Lcom/facebook/react/uimanager/f0;", "view", "Lcom/facebook/react/bridge/ReadableArray;", "updates", "", "highlightTraceUpdates", "(Lcom/facebook/react/views/debuggingoverlay/b;Lcom/facebook/react/bridge/ReadableArray;)V", "elements", "highlightElements", "clearElementsHighlights", "(Lcom/facebook/react/views/debuggingoverlay/b;)V", "Lcom/facebook/react/uimanager/X;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/debuggingoverlay/b;", "", "getName", "()Ljava/lang/String;", "delegate", "Lcom/facebook/react/uimanager/f0;", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = DebuggingOverlayManager.REACT_CLASS)
public final class DebuggingOverlayManager extends SimpleViewManager<C4882b> implements InterfaceC7853j {
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final InterfaceC4845f0 delegate = new C7852i(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected InterfaceC4845f0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // p444k4.InterfaceC7853j
    public void clearElementsHighlights(C4882b view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.m21293b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C4882b createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C4882b(context);
    }

    @Override // p444k4.InterfaceC7853j
    public void highlightElements(C4882b view, ReadableArray elements) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList arrayList = new ArrayList();
        int size = elements.size();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = elements.getMap(i10);
            if (map != null) {
                try {
                    float f10 = (float) map.getDouble("x");
                    float f11 = (float) map.getDouble("y");
                    float f12 = (float) (((double) f10) + map.getDouble("width"));
                    float f13 = (float) (((double) f11) + map.getDouble("height"));
                    C4878z c4878z = C4878z.f19384a;
                    arrayList.add(new RectF(c4878z.m21287b(f10), c4878z.m21287b(f11), c4878z.m21287b(f12), c4878z.m21287b(f13)));
                } catch (Exception e10) {
                    if (!(e10 instanceof NoSuchKeyException) && !(e10 instanceof UnexpectedNativeTypeException)) {
                        throw e10;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                    Unit unit = Unit.f30640a;
                    z10 = false;
                }
            }
        }
        if (z10) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    @Override // p444k4.InterfaceC7853j
    public void highlightTraceUpdates(C4882b view, ReadableArray updates) throws Exception {
        boolean z10;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(updates, "updates");
        ArrayList arrayList = new ArrayList();
        int size = updates.size();
        boolean z11 = true;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = z11;
                break;
            }
            ReadableMap map = updates.getMap(i10);
            if (map != null) {
                ReadableMap map2 = map.getMap("rectangle");
                if (map2 == null) {
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field is null"));
                    z10 = false;
                    break;
                }
                int i11 = map.getInt("id");
                int i12 = map.getInt("color");
                try {
                    float f10 = (float) map2.getDouble("x");
                    float f11 = (float) map2.getDouble("y");
                    float f12 = (float) (((double) f10) + map2.getDouble("width"));
                    float f13 = (float) (((double) f11) + map2.getDouble("height"));
                    C4878z c4878z = C4878z.f19384a;
                    arrayList.add(new C4883c(i11, new RectF(c4878z.m21287b(f10), c4878z.m21287b(f11), c4878z.m21287b(f12), c4878z.m21287b(f13)), i12));
                } catch (Exception e10) {
                    if (!(e10 instanceof NoSuchKeyException) && !(e10 instanceof UnexpectedNativeTypeException)) {
                        throw e10;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"));
                    Unit unit = Unit.f30640a;
                    z11 = false;
                }
            }
            i10++;
        }
        if (z10) {
            view.setTraceUpdates(arrayList);
        }
    }
}
