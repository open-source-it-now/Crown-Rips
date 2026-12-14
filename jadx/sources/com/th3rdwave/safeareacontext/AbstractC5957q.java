package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4878z;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5957q {
    /* JADX INFO: renamed from: a */
    public static final Map m25399a(C5941a insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("top", Float.valueOf(C4878z.m21279g(insets.m25374d()))), AbstractC8213r.m35247a("right", Float.valueOf(C4878z.m21279g(insets.m25373c()))), AbstractC8213r.m35247a("bottom", Float.valueOf(C4878z.m21279g(insets.m25371a()))), AbstractC8213r.m35247a("left", Float.valueOf(C4878z.m21279g(insets.m25372b()))));
    }

    /* JADX INFO: renamed from: b */
    public static final WritableMap m25400b(C5941a insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("top", C4878z.m21279g(insets.m25374d()));
        writableMapCreateMap.putDouble("right", C4878z.m21279g(insets.m25373c()));
        writableMapCreateMap.putDouble("bottom", C4878z.m21279g(insets.m25371a()));
        writableMapCreateMap.putDouble("left", C4878z.m21279g(insets.m25372b()));
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: c */
    public static final Map m25401c(C5943c rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("x", Float.valueOf(C4878z.m21279g(rect.m25377c()))), AbstractC8213r.m35247a("y", Float.valueOf(C4878z.m21279g(rect.m25378d()))), AbstractC8213r.m35247a("width", Float.valueOf(C4878z.m21279g(rect.m25376b()))), AbstractC8213r.m35247a("height", Float.valueOf(C4878z.m21279g(rect.m25375a()))));
    }

    /* JADX INFO: renamed from: d */
    public static final WritableMap m25402d(C5943c rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", C4878z.m21279g(rect.m25377c()));
        writableMapCreateMap.putDouble("y", C4878z.m21279g(rect.m25378d()));
        writableMapCreateMap.putDouble("width", C4878z.m21279g(rect.m25376b()));
        writableMapCreateMap.putDouble("height", C4878z.m21279g(rect.m25375a()));
        return writableMapCreateMap;
    }
}
