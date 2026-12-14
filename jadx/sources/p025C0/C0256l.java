package p025C0;

import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import p013B0.AbstractC0113i;
import p013B0.C0107c;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0256l implements WebMessageListenerBoundaryInterface {

    /* JADX INFO: renamed from: a */
    private final AbstractC0113i.b f930a;

    public C0256l(AbstractC0113i.b bVar) {
        this.f930a = bVar;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z10, InvocationHandler invocationHandler2) {
        C0107c c0107cM972b = AbstractC0255k.m972b((WebMessageBoundaryInterface) AbstractC9469a.m40245a(WebMessageBoundaryInterface.class, invocationHandler));
        if (c0107cM972b != null) {
            this.f930a.mo498a(webView, c0107cM972b, uri, z10, C0252h.m969b(invocationHandler2));
        }
    }
}
