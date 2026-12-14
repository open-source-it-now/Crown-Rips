package com.facebook.react;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.facebook.react.bridge.MemoryPressureListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C4676h implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    private final CopyOnWriteArrayList f18769a;

    public ComponentCallbacks2C4676h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18769a = new CopyOnWriteArrayList();
        context.getApplicationContext().registerComponentCallbacks(this);
    }

    /* JADX INFO: renamed from: c */
    private final void m20555c(int i10) {
        Iterator it = this.f18769a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ((MemoryPressureListener) it.next()).handleMemoryPressure(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m20556a(MemoryPressureListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f18769a.contains(listener)) {
            return;
        }
        this.f18769a.add(listener);
    }

    /* JADX INFO: renamed from: b */
    public final void m20557b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getApplicationContext().unregisterComponentCallbacks(this);
    }

    /* JADX INFO: renamed from: d */
    public final void m20558d(MemoryPressureListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f18769a.remove(listener);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        m20555c(i10);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
