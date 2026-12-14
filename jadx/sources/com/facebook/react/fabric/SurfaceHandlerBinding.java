package com.facebook.react.fabric;

import com.facebook.jni.HybridClassBase;
import com.facebook.react.bridge.NativeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p064F3.InterfaceC0602a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0010\u0018\u0000 02\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0082 ¢\u0006\u0004\b\u0010\u0010\u0011J`\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b \u0010!JM\u0010$\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&H\u0086 ¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u000f¢\u0006\u0004\b+\u0010,R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u0010\fR\u0011\u0010/\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b.\u0010\u0011R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b0\u0010\u000e¨\u00061"}, m34231d2 = {"Lcom/facebook/react/fabric/SurfaceHandlerBinding;", "Lcom/facebook/jni/HybridClassBase;", "", "moduleName", "<init>", "(Ljava/lang/String;)V", "", "surfaceId", "", "initHybrid", "(ILjava/lang/String;)V", "_getSurfaceId", "()I", "_getModuleName", "()Ljava/lang/String;", "", "_isRunning", "()Z", "", "minWidth", "maxWidth", "minHeight", "maxHeight", "offsetX", "offsetY", "doLeftAndRightSwapInRTL", "isRTL", "pixelDensity", "fontScale", "setLayoutConstraintsNative", "(FFFFFFZZFF)V", "mode", "setDisplayMode", "(I)V", "widthMeasureSpec", "heightMeasureSpec", "f", "(IIIIZZFF)V", "Lcom/facebook/react/bridge/NativeMap;", "props", "setProps", "(Lcom/facebook/react/bridge/NativeMap;)V", "mountable", "g", "(Z)V", "d", "e", "isRunning", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class SurfaceHandlerBinding extends HybridClassBase {

    /* JADX INFO: renamed from: a */
    private static final C4658a f18713a = new C4658a(null);

    /* JADX INFO: renamed from: com.facebook.react.fabric.SurfaceHandlerBinding$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4658a {
        public /* synthetic */ C4658a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C4658a() {
        }
    }

    static {
        C4661c.m20519a();
    }

    public SurfaceHandlerBinding(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        initHybrid(0, moduleName);
    }

    private final native String _getModuleName();

    private final native int _getSurfaceId();

    private final native boolean _isRunning();

    private final native void initHybrid(int surfaceId, String moduleName);

    private final native void setDisplayMode(int mode);

    private final native void setLayoutConstraintsNative(float minWidth, float maxWidth, float minHeight, float maxHeight, float offsetX, float offsetY, boolean doLeftAndRightSwapInRTL, boolean isRTL, float pixelDensity, float fontScale);

    /* JADX INFO: renamed from: a */
    public final String m20488a() {
        return _getModuleName();
    }

    /* JADX INFO: renamed from: d */
    public final int m20489d() {
        return _getSurfaceId();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m20490e() {
        return _isRunning();
    }

    /* JADX INFO: renamed from: f */
    public final void m20491f(int widthMeasureSpec, int heightMeasureSpec, int offsetX, int offsetY, boolean doLeftAndRightSwapInRTL, boolean isRTL, float pixelDensity, float fontScale) {
        InterfaceC0602a.a aVar = InterfaceC0602a.f2035a;
        setLayoutConstraintsNative(aVar.m2392b(widthMeasureSpec) / pixelDensity, aVar.m2391a(widthMeasureSpec) / pixelDensity, aVar.m2392b(heightMeasureSpec) / pixelDensity, aVar.m2391a(heightMeasureSpec) / pixelDensity, offsetX / pixelDensity, offsetY / pixelDensity, doLeftAndRightSwapInRTL, isRTL, pixelDensity, fontScale);
    }

    /* JADX INFO: renamed from: g */
    public final void m20492g(boolean mountable) {
        setDisplayMode(!mountable ? 1 : 0);
    }

    public final native void setProps(NativeMap props);
}
