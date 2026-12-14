package p508p4;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4878z;

/* JADX INFO: renamed from: p4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8594d {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final ReadableMap m37137b(Rect rect) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        C4878z c4878z = C4878z.f19384a;
        writableMapCreateMap.putDouble("x", c4878z.m21289e(rect.left));
        writableMapCreateMap.putDouble("y", c4878z.m21289e(rect.top));
        writableMapCreateMap.putDouble("width", c4878z.m21289e(rect.width()));
        writableMapCreateMap.putDouble("height", c4878z.m21289e(rect.height()));
        return writableMapCreateMap;
    }
}
