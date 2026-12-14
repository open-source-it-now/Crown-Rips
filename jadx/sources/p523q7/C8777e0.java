package p523q7;

import expo.modules.kotlin.types.InterfaceC6298b;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;

/* JADX INFO: renamed from: q7.e0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8777e0 extends AbstractC8790q {

    /* JADX INFO: renamed from: a */
    private final Object f32921a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6298b f32922b;

    /* JADX INFO: renamed from: c */
    private final WeakReference f32923c;

    /* JADX INFO: renamed from: d */
    private Object f32924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8777e0(Object unconvertedValue, InterfaceC6298b typeConverter, C2676d c2676d) {
        super(null);
        Intrinsics.checkNotNullParameter(unconvertedValue, "unconvertedValue");
        Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
        this.f32921a = unconvertedValue;
        this.f32922b = typeConverter;
        this.f32923c = new WeakReference(c2676d);
    }

    /* JADX INFO: renamed from: a */
    public final Object m37632a() {
        if (this.f32924d == null) {
            this.f32924d = this.f32922b.mo26960a(this.f32921a, (C2676d) this.f32923c.get(), true);
        }
        Object obj = this.f32924d;
        Intrinsics.m34619d(obj);
        return obj;
    }
}
