package com.facebook.react.views.image;

import android.graphics.Shader;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p379f2.InterfaceC6441q;

/* JADX INFO: renamed from: com.facebook.react.views.image.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4891d {

    /* JADX INFO: renamed from: a */
    public static final C4891d f19417a = new C4891d();

    private C4891d() {
    }

    /* JADX INFO: renamed from: a */
    public static final Shader.TileMode m21309a() {
        return Shader.TileMode.CLAMP;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC6441q m21310b() {
        InterfaceC6441q CENTER_CROP = InterfaceC6441q.f24887i;
        Intrinsics.checkNotNullExpressionValue(CENTER_CROP, "CENTER_CROP");
        return CENTER_CROP;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public static final InterfaceC6441q m21311c(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1881872635:
                    if (str.equals("stretch")) {
                        InterfaceC6441q FIT_XY = InterfaceC6441q.f24879a;
                        Intrinsics.checkNotNullExpressionValue(FIT_XY, "FIT_XY");
                        return FIT_XY;
                    }
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        InterfaceC6441q CENTER_INSIDE = InterfaceC6441q.f24886h;
                        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_INSIDE");
                        return CENTER_INSIDE;
                    }
                    break;
                case -934531685:
                    if (str.equals("repeat")) {
                        return C4897j.f19450l.m21334a();
                    }
                    break;
                case 3387192:
                    if (str.equals(DevicePublicKeyStringDef.NONE)) {
                        return C4897j.f19450l.m21334a();
                    }
                    break;
                case 94852023:
                    if (str.equals("cover")) {
                        InterfaceC6441q CENTER_CROP = InterfaceC6441q.f24887i;
                        Intrinsics.checkNotNullExpressionValue(CENTER_CROP, "CENTER_CROP");
                        return CENTER_CROP;
                    }
                    break;
                case 951526612:
                    if (str.equals("contain")) {
                        InterfaceC6441q FIT_CENTER = InterfaceC6441q.f24883e;
                        Intrinsics.checkNotNullExpressionValue(FIT_CENTER, "FIT_CENTER");
                        return FIT_CENTER;
                    }
                    break;
            }
        }
        if (str != null) {
            AbstractC1026a.m3944F("ReactNative", "Invalid resize mode: '" + str + "'");
        }
        return m21310b();
    }

    /* JADX INFO: renamed from: d */
    public static final Shader.TileMode m21312d(String str) {
        if (Intrinsics.m34617b("contain", str) || Intrinsics.m34617b("cover", str) || Intrinsics.m34617b("stretch", str) || Intrinsics.m34617b("center", str) || Intrinsics.m34617b(DevicePublicKeyStringDef.NONE, str)) {
            return Shader.TileMode.CLAMP;
        }
        if (Intrinsics.m34617b("repeat", str)) {
            return Shader.TileMode.REPEAT;
        }
        if (str != null) {
            AbstractC1026a.m3944F("ReactNative", "Invalid resize mode: '" + str + "'");
        }
        return m21309a();
    }
}
