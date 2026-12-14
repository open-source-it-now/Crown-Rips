package p447k7;

import android.util.Log;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import java.util.Map;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p259V6.C2676d;
import p357d7.C6042w;
import p384f7.EnumC6485a;
import p523q7.AbstractC8792s;
import p523q7.InterfaceC8764W;
import p535r7.C8884d;

/* JADX INFO: renamed from: k7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7912g extends AbstractC8792s {

    /* JADX INFO: renamed from: a */
    private final C8884d f30479a;

    /* JADX INFO: renamed from: b */
    private final AbstractC7911f f30480b;

    public C7912g(InterfaceC8764W converterProvider, C8884d typeDescriptor) {
        AbstractC7911f c7914i;
        Intrinsics.checkNotNullParameter(converterProvider, "converterProvider");
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.f30479a = typeDescriptor;
        if (typeDescriptor.m38010c().mo38004c() != null) {
            c7914i = new C7909d(converterProvider, typeDescriptor);
        } else {
            Log.w("ExpoModulesCore", "Introspectable data is missing for " + typeDescriptor.m38010c().mo38003b() + ". Falling back to reflection-based conversion, which may have performance implications. To fix this, ensure that the Record class is properly annotated with expo.modules.kotlin.types.Introspectable and that the necessary metadata is available at runtime.");
            c7914i = new C7914i(converterProvider, typeDescriptor);
        }
        this.f30480b = c7914i;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(EnumC6485a.f25049s);
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public InterfaceC7910e mo34121e(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof ReadableMap) {
            return this.f30480b.mo34111b((ReadableMap) value, c2676d, z10);
        }
        return value instanceof Map ? this.f30480b.mo34110a((Map) value, c2676d, z10) : (InterfaceC7910e) value;
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public InterfaceC7910e mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws C6042w {
        CodedException unexpectedException;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            ReadableMap readableMapAsMap = value.asMap();
            if (readableMapAsMap != null) {
                return m34125i().mo34111b(readableMapAsMap, c2676d, z10);
            }
            throw new DynamicCastException(C8010F.m34599b(ReadableMap.class));
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof AbstractC0324a) {
                AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            throw new C6042w(m34126j(), unexpectedException);
        }
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC7911f m34125i() {
        return this.f30480b;
    }

    /* JADX INFO: renamed from: j */
    public final C8884d m34126j() {
        return this.f30479a;
    }
}
