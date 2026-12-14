package p076G3;

import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.text.SelectableTextViewManager;
import com.facebook.react.views.view.ReactViewManager;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: G3.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0789f {

    /* JADX INFO: renamed from: a */
    public static final C0789f f2585a = new C0789f();

    /* JADX INFO: renamed from: b */
    private static final Map f2586b = AbstractC7944L.m34336l(AbstractC8213r.m35247a("View", ReactViewManager.REACT_CLASS), AbstractC8213r.m35247a("Image", ReactImageManager.REACT_CLASS), AbstractC8213r.m35247a("ScrollView", "RCTScrollView"), AbstractC8213r.m35247a("Slider", "RCTSlider"), AbstractC8213r.m35247a("ModalHostView", ReactModalHostManager.REACT_CLASS), AbstractC8213r.m35247a("Paragraph", "RCTText"), AbstractC8213r.m35247a("SelectableParagraph", SelectableTextViewManager.REACT_CLASS), AbstractC8213r.m35247a("Text", "RCTText"), AbstractC8213r.m35247a("RawText", "RCTRawText"), AbstractC8213r.m35247a("ActivityIndicatorView", ReactProgressBarViewManager.REACT_CLASS), AbstractC8213r.m35247a("ShimmeringView", "RKShimmeringView"), AbstractC8213r.m35247a("TemplateView", "RCTTemplateView"), AbstractC8213r.m35247a("AxialGradientView", "RCTAxialGradientView"), AbstractC8213r.m35247a("Video", "RCTVideo"), AbstractC8213r.m35247a("Map", "RCTMap"), AbstractC8213r.m35247a("WebView", "RCTWebView"), AbstractC8213r.m35247a("Keyframes", "RCTKeyframes"), AbstractC8213r.m35247a("ImpressionTrackingView", "RCTImpressionTrackingView"));

    private C0789f() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m3133a(String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        String str = (String) f2586b.get(componentName);
        return str == null ? componentName : str;
    }
}
