package com.facebook.react.uimanager;

import android.widget.ImageView;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import p381f4.EnumC6477y;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: com.facebook.react.uimanager.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4841d0 {

    /* JADX INFO: renamed from: a */
    public static final C4841d0 f19296a = new C4841d0();

    /* JADX INFO: renamed from: b */
    public static final Map f19297b;

    /* JADX INFO: renamed from: c */
    public static final Map f19298c;

    /* JADX INFO: renamed from: d */
    public static final Map f19299d;

    static {
        Pair pairM35247a = AbstractC8213r.m35247a("topChange", AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onChange"), AbstractC8213r.m35247a("captured", "onChangeCapture")))));
        Pair pairM35247a2 = AbstractC8213r.m35247a("topSelect", AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onSelect"), AbstractC8213r.m35247a("captured", "onSelectCapture")))));
        EnumC6477y.a aVar = EnumC6477y.f24991b;
        f19297b = AbstractC7944L.m34336l(pairM35247a, pairM35247a2, AbstractC8213r.m35247a(aVar.m27570a(EnumC6477y.START), AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onTouchStart"), AbstractC8213r.m35247a("captured", "onTouchStartCapture"))))), AbstractC8213r.m35247a(aVar.m27570a(EnumC6477y.MOVE), AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onTouchMove"), AbstractC8213r.m35247a("captured", "onTouchMoveCapture"))))), AbstractC8213r.m35247a(aVar.m27570a(EnumC6477y.END), AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onTouchEnd"), AbstractC8213r.m35247a("captured", "onTouchEndCapture"))))), AbstractC8213r.m35247a(aVar.m27570a(EnumC6477y.CANCEL), AbstractC7944L.m34330f(AbstractC8213r.m35247a("phasedRegistrationNames", AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubbled", "onTouchCancel"), AbstractC8213r.m35247a("captured", "onTouchCancelCapture"))))));
        f19298c = AbstractC7944L.m34336l(AbstractC8213r.m35247a("topContentSizeChange", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onContentSizeChange"))), AbstractC8213r.m35247a("topLayout", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onLayout"))), AbstractC8213r.m35247a("topLoadingError", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onLoadingError"))), AbstractC8213r.m35247a("topLoadingFinish", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onLoadingFinish"))), AbstractC8213r.m35247a("topLoadingStart", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onLoadingStart"))), AbstractC8213r.m35247a("topSelectionChange", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onSelectionChange"))), AbstractC8213r.m35247a("topMessage", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onMessage"))), AbstractC8213r.m35247a("topScrollBeginDrag", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onScrollBeginDrag"))), AbstractC8213r.m35247a("topScrollEndDrag", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onScrollEndDrag"))), AbstractC8213r.m35247a("topScroll", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onScroll"))), AbstractC8213r.m35247a("topMomentumScrollBegin", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onMomentumScrollBegin"))), AbstractC8213r.m35247a("topMomentumScrollEnd", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onMomentumScrollEnd"))));
        f19299d = AbstractC7944L.m34336l(AbstractC8213r.m35247a("UIView", AbstractC7944L.m34330f(AbstractC8213r.m35247a("ContentMode", AbstractC7944L.m34336l(AbstractC8213r.m35247a("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal())), AbstractC8213r.m35247a("ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal())), AbstractC8213r.m35247a("ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal())))))), AbstractC8213r.m35247a("StyleConstants", AbstractC7944L.m34330f(AbstractC8213r.m35247a("PointerEventsValues", AbstractC7944L.m34336l(AbstractC8213r.m35247a(DevicePublicKeyStringDef.NONE, Integer.valueOf(EnumC4800A.NONE.ordinal())), AbstractC8213r.m35247a("boxNone", Integer.valueOf(EnumC4800A.BOX_NONE.ordinal())), AbstractC8213r.m35247a("boxOnly", Integer.valueOf(EnumC4800A.BOX_ONLY.ordinal())), AbstractC8213r.m35247a("unspecified", Integer.valueOf(EnumC4800A.AUTO.ordinal())))))), AbstractC8213r.m35247a("AccessibilityEventTypes", AbstractC7944L.m34336l(AbstractC8213r.m35247a("typeWindowStateChanged", 32), AbstractC8213r.m35247a("typeViewFocused", 8), AbstractC8213r.m35247a("typeViewClicked", 1))));
    }

    private C4841d0() {
    }
}
