package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.mapbuffer.InterfaceC4545a;
import com.facebook.react.uimanager.InterfaceC4813L;
import com.facebook.yoga.EnumC5097n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p124K3.C1219i;
import p331b4.C3985a;
import p331b4.InterfaceC3988d;
import p605x3.C9327a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewManager<T extends View, C extends InterfaceC4813L> extends BaseJavaModule {
    private static final String TAG = "ViewManager";
    private InterfaceC4845f0 mDelegate;
    private Map<Integer, Stack<T>> mRecyclableViews;

    public ViewManager() {
        super(null);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    private InterfaceC4845f0 getOrCreateViewManagerDelegate() {
        InterfaceC4845f0 interfaceC4845f0 = this.mDelegate;
        if (interfaceC4845f0 != null) {
            return interfaceC4845f0;
        }
        InterfaceC4845f0 delegate = getDelegate();
        this.mDelegate = delegate;
        return delegate;
    }

    private Stack<T> getRecyclableViewStack(int i10, boolean z10) {
        Map<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map == null) {
            return null;
        }
        if (z10 && !map.containsKey(Integer.valueOf(i10))) {
            this.mRecyclableViews.put(Integer.valueOf(i10), new Stack<>());
        }
        return this.mRecyclableViews.get(Integer.valueOf(i10));
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    public T createView(int i10, C4831X c4831x, C4815N c4815n, InterfaceC4830W interfaceC4830W, C3985a c3985a) {
        T t10 = (T) createViewInstance(i10, c4831x, c4815n, interfaceC4830W);
        if (t10 instanceof InterfaceC3988d) {
            ((InterfaceC3988d) t10).setOnInterceptTouchEventListener(c3985a);
        }
        return t10;
    }

    protected T createViewInstance(int i10, C4831X c4831x, C4815N c4815n, InterfaceC4830W interfaceC4830W) {
        T t10;
        Object objUpdateState;
        Stack<T> recyclableViewStack = getRecyclableViewStack(c4831x.m21062c(), true);
        if (recyclableViewStack == null || recyclableViewStack.empty()) {
            t10 = (T) createViewInstance(c4831x);
        } else {
            T tPop = recyclableViewStack.pop();
            if (C1212b.m4564w() && tPop.getParent() != null) {
                ((ViewGroup) tPop.getParent()).removeView(tPop);
            }
            t10 = (T) recycleView(c4831x, tPop);
        }
        t10.setId(i10);
        addEventEmitters(c4831x, t10);
        if (c4815n != null) {
            updateProperties(t10, c4815n);
        }
        if (interfaceC4830W != null && (objUpdateState = updateState(t10, c4815n, interfaceC4830W)) != null) {
            updateExtraData(t10, objUpdateState);
        }
        return t10;
    }

    protected abstract T createViewInstance(C4831X c4831x);

    protected boolean experimental_isPrefetchingEnabled() {
        return C1212b.m4557p();
    }

    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    protected InterfaceC4845f0 getDelegate() {
        if (this instanceof InterfaceC4865p0) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("ViewManager using codegen must override getDelegate method (name: " + getName() + ")."));
        }
        return new C4847g0.c(this);
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public abstract String getName();

    public Map<String, String> getNativeProps() {
        return (C9327a.f34966f && C1219i.m4569a()) ? C4847g0.m21146f(getClass(), null) : C4847g0.m21146f(getClass(), getShadowNodeClass());
    }

    public abstract Class<? extends C> getShadowNodeClass();

    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f10, EnumC5097n enumC5097n, float f11, EnumC5097n enumC5097n2, float[] fArr) {
        return 0L;
    }

    public void onDropViewInstance(T t10) {
        View viewPrepareToRecycleView;
        Context context = t10.getContext();
        if (context == null) {
            AbstractC1026a.m3959j(TAG, "onDropViewInstance: view [" + t10.getId() + "] has a null context");
            return;
        }
        if (context instanceof C4831X) {
            C4831X c4831x = (C4831X) context;
            Stack<T> recyclableViewStack = getRecyclableViewStack(c4831x.m21062c(), false);
            if (recyclableViewStack == null || (viewPrepareToRecycleView = prepareToRecycleView(c4831x, t10)) == null) {
                return;
            }
            recyclableViewStack.push(viewPrepareToRecycleView);
            return;
        }
        AbstractC1026a.m3959j(TAG, "onDropViewInstance: view [" + t10.getId() + "] has a context that is not a ThemedReactContext: " + context);
    }

    public void onSurfaceStopped(int i10) {
        Map<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map != null) {
            map.remove(Integer.valueOf(i10));
        }
    }

    protected abstract T prepareToRecycleView(C4831X c4831x, T t10);

    protected void setupViewRecycling() {
        if (C1212b.m4564w()) {
            this.mRecyclableViews = new HashMap();
        }
    }

    void trimMemory() {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews = new HashMap();
        }
    }

    public abstract void updateExtraData(T t10, Object obj);

    public void updateProperties(T t10, C4815N c4815n) {
        InterfaceC4845f0 orCreateViewManagerDelegate = getOrCreateViewManagerDelegate();
        Iterator<Map.Entry<String, Object>> entryIterator = c4815n.m21043c().getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            orCreateViewManagerDelegate.mo21118d(t10, next.getKey(), next.getValue());
        }
        onAfterUpdateTransaction(t10);
    }

    public Object updateState(T t10, C4815N c4815n, InterfaceC4830W interfaceC4830W) {
        return null;
    }

    public C createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        return (C) createShadowNodeInstance();
    }

    public void receiveCommand(T t10, String str, ReadableArray readableArray) {
        getOrCreateViewManagerDelegate().mo21117b(t10, str, readableArray);
    }

    public ViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    public void setPadding(T t10, int i10, int i11, int i12, int i13) {
    }

    protected void addEventEmitters(C4831X c4831x, T t10) {
    }

    protected T recycleView(C4831X c4831x, T t10) {
        return t10;
    }

    protected void onAfterUpdateTransaction(T t10) {
    }

    public void experimental_prefetchResources(int i10, C4831X c4831x, InterfaceC4545a interfaceC4545a) {
    }

    @Deprecated
    public void receiveCommand(T t10, int i10, ReadableArray readableArray) {
    }
}
