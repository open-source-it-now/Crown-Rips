package expo.modules.kotlin.jni.fabric;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\u000e\u0010\u0003J(\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0016\u0010\u0013J(\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u0001H\u0086 ¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34231d2 = {"Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;", "", "<init>", "()V", "", "tag", "", "x", "y", "", "setContentOriginImpl", "(IDD)V", "clearContentOriginImpl", "(I)V", "clearAllContentOriginsImpl", "stateWrapper", "styleWidth", "styleHeight", "updateStyleSizeImmediateImpl", "(Ljava/lang/Object;DD)V", "width", "height", "updateViewSizeImmediateImpl", "", "", "getStateProps", "(Ljava/lang/Object;)Ljava/util/Map;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class NativeStatePropsGetter {
    private final native void clearAllContentOriginsImpl();

    private final native void clearContentOriginImpl(int tag);

    private final native void setContentOriginImpl(int tag, double x10, double y10);

    private final native void updateStyleSizeImmediateImpl(Object stateWrapper, double styleWidth, double styleHeight);

    private final native void updateViewSizeImmediateImpl(Object stateWrapper, double width, double height);

    public final native Map<String, Object> getStateProps(Object stateWrapper);
}
