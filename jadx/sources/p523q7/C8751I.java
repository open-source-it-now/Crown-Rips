package p523q7;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.C8135a;
import p178O9.EnumC1888b;
import p447k7.InterfaceC7910e;
import p511p7.InterfaceC8630i;

/* JADX INFO: renamed from: q7.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8751I {

    /* JADX INFO: renamed from: a */
    public static final C8751I f32801a = new C8751I();

    /* JADX INFO: renamed from: q7.I$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        WritableArray mo37505a();

        /* JADX INFO: renamed from: b */
        WritableMap mo37506b();
    }

    /* JADX INFO: renamed from: q7.I$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements a {

        /* JADX INFO: renamed from: a */
        public static final b f32802a = new b();

        private b() {
        }

        @Override // p523q7.C8751I.a
        /* JADX INFO: renamed from: a */
        public WritableArray mo37505a() {
            return Arguments.createArray();
        }

        @Override // p523q7.C8751I.a
        /* JADX INFO: renamed from: b */
        public WritableMap mo37506b() {
            return Arguments.createMap();
        }
    }

    private C8751I() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m37501b(C8751I c8751i, Object obj, a aVar, boolean z10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            aVar = b.f32802a;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return c8751i.m37503a(obj, aVar, z10);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m37502d(C8751I c8751i, Object obj, a aVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            aVar = b.f32802a;
        }
        return c8751i.m37504c(obj, aVar);
    }

    /* JADX INFO: renamed from: a */
    public final Object m37503a(Object obj, a containerProvider, boolean z10) {
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        if (obj == null || (obj instanceof Unit)) {
            return null;
        }
        if (obj instanceof Bundle) {
            return AbstractC8750H.m37488m((Bundle) obj, containerProvider);
        }
        if (obj instanceof Object[]) {
            return AbstractC8750H.m37486k((Object[]) obj, containerProvider);
        }
        if ((obj instanceof int[]) || (obj instanceof float[]) || (obj instanceof double[]) || (obj instanceof boolean[]) || (obj instanceof long[])) {
            return obj;
        }
        if (obj instanceof byte[]) {
            return FollyDynamicExtensionConverter.INSTANCE.put(obj);
        }
        if (obj instanceof Map) {
            return z10 ? AbstractC8750H.m37499x((Map) obj) : AbstractC8750H.m37489n((Map) obj, containerProvider);
        }
        if (obj instanceof Enum) {
            return AbstractC8750H.m37491p((Enum) obj);
        }
        if (obj instanceof InterfaceC7910e) {
            return AbstractC8750H.m37496u((InterfaceC7910e) obj, containerProvider, null, 2, null);
        }
        if (obj instanceof URI) {
            return AbstractC8750H.m37494s((URI) obj);
        }
        if (obj instanceof URL) {
            return AbstractC8750H.m37495t((URL) obj);
        }
        if (obj instanceof Uri) {
            return AbstractC8750H.m37492q((Uri) obj);
        }
        if (obj instanceof File) {
            return AbstractC8750H.m37493r((File) obj);
        }
        if (obj instanceof Pair) {
            return AbstractC8750H.m37481f((Pair) obj, containerProvider);
        }
        if (obj instanceof Long) {
            return Double.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof C8135a) {
            return Double.valueOf(C8135a.m35031B(((C8135a) obj).m35058F(), EnumC1888b.SECONDS));
        }
        if (obj instanceof InterfaceC8630i) {
            return ((InterfaceC8630i) obj).mo37167a();
        }
        if (obj instanceof Collection) {
            return z10 ? AbstractC8750H.m37497v((Collection) obj) : AbstractC8750H.m37480e((Collection) obj, containerProvider);
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public final Object m37504c(Object obj, a containerProvider) {
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        if (obj == null || (obj instanceof Unit)) {
            return null;
        }
        if (obj instanceof Bundle) {
            return AbstractC8750H.m37488m((Bundle) obj, containerProvider);
        }
        if (obj instanceof Object[]) {
            return AbstractC8750H.m37486k((Object[]) obj, containerProvider);
        }
        if (obj instanceof int[]) {
            return AbstractC8750H.m37484i((int[]) obj, containerProvider);
        }
        if (obj instanceof long[]) {
            return AbstractC8750H.m37485j((long[]) obj, containerProvider);
        }
        if (obj instanceof float[]) {
            return AbstractC8750H.m37483h((float[]) obj, containerProvider);
        }
        if (obj instanceof double[]) {
            return AbstractC8750H.m37482g((double[]) obj, containerProvider);
        }
        if (obj instanceof boolean[]) {
            return AbstractC8750H.m37487l((boolean[]) obj, containerProvider);
        }
        if (obj instanceof byte[]) {
            return FollyDynamicExtensionConverter.INSTANCE.put(obj);
        }
        if (obj instanceof Map) {
            return AbstractC8750H.m37489n((Map) obj, containerProvider);
        }
        if (obj instanceof Enum) {
            return AbstractC8750H.m37491p((Enum) obj);
        }
        if (obj instanceof InterfaceC7910e) {
            return AbstractC8750H.m37496u((InterfaceC7910e) obj, containerProvider, null, 2, null);
        }
        if (obj instanceof URI) {
            return AbstractC8750H.m37494s((URI) obj);
        }
        if (obj instanceof URL) {
            return AbstractC8750H.m37495t((URL) obj);
        }
        if (obj instanceof Uri) {
            return AbstractC8750H.m37492q((Uri) obj);
        }
        if (obj instanceof File) {
            return AbstractC8750H.m37493r((File) obj);
        }
        if (obj instanceof Pair) {
            return AbstractC8750H.m37481f((Pair) obj, containerProvider);
        }
        if (obj instanceof Long) {
            return Double.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof C8135a) {
            return Double.valueOf(C8135a.m35031B(((C8135a) obj).m35058F(), EnumC1888b.SECONDS));
        }
        if (obj instanceof InterfaceC8630i) {
            return ((InterfaceC8630i) obj).mo37167a();
        }
        return obj instanceof Collection ? AbstractC8750H.m37480e((Collection) obj, containerProvider) : obj;
    }
}
