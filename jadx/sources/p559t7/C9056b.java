package p559t7;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p384f7.EnumC6485a;
import p523q7.AbstractC8792s;

/* JADX INFO: renamed from: t7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9056b extends AbstractC8792s {
    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(EnumC6485a.f25045o);
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Path mo34121e(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        Path path = Paths.get((String) value, new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Path mo34122f(Dynamic value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        Path path = Paths.get(value.asString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }
}
