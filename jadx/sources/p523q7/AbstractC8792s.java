package p523q7;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.types.AbstractC6297a;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;

/* JADX INFO: renamed from: q7.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8792s extends AbstractC6297a {
    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: d */
    public Object mo26962d(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value instanceof Dynamic ? mo34122f((Dynamic) value, c2676d, z10) : mo34121e(value, c2676d, z10);
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo34121e(Object obj, C2676d c2676d, boolean z10);

    /* JADX INFO: renamed from: f */
    public abstract Object mo34122f(Dynamic dynamic, C2676d c2676d, boolean z10);
}
