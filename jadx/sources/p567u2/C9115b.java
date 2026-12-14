package p567u2;

import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p579v2.InterfaceC9214b;

/* JADX INFO: renamed from: u2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9115b {

    /* JADX INFO: renamed from: a */
    public static final C9115b f34270a = new C9115b();

    private C9115b() {
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC9214b.a m39217a(Map componentAttribution, Map shortcutAttribution, Map map, Map map2, Rect rect, String str, PointF pointF, Map map3, Object obj, boolean z10, Uri uri) {
        Intrinsics.checkNotNullParameter(componentAttribution, "componentAttribution");
        Intrinsics.checkNotNullParameter(shortcutAttribution, "shortcutAttribution");
        InterfaceC9214b.a aVar = new InterfaceC9214b.a();
        if (rect != null) {
            aVar.f34611h = rect.width();
            aVar.f34612i = rect.height();
        }
        aVar.f34613j = str;
        if (pointF != null) {
            aVar.f34614k = Float.valueOf(pointF.x);
            aVar.f34615l = Float.valueOf(pointF.y);
        }
        aVar.f34609f = obj;
        aVar.f34616m = z10;
        aVar.f34610g = uri;
        aVar.f34606c = map;
        aVar.f34607d = map3;
        aVar.f34605b = shortcutAttribution;
        aVar.f34604a = componentAttribution;
        aVar.f34608e = map2;
        return aVar;
    }
}
