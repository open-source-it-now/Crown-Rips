package p523q7;

import android.net.Uri;
import android.os.Bundle;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.C8135a;
import p409h8.C6753k;
import p447k7.InterfaceC7910e;
import p461l7.AbstractC8194a;
import p511p7.InterfaceC8630i;

/* JADX INFO: renamed from: q7.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8761T {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8749G m37529a(Class klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        if (Intrinsics.m34617b(klass, Unit.class)) {
            return InterfaceC8749G.s.f32796a;
        }
        if (Intrinsics.m34617b(klass, Bundle.class)) {
            return InterfaceC8749G.e.f32782a;
        }
        if (Intrinsics.m34617b(klass, int[].class)) {
            return InterfaceC8749G.n.f32791a;
        }
        if (Intrinsics.m34617b(klass, float[].class)) {
            return InterfaceC8749G.l.f32789a;
        }
        if (Intrinsics.m34617b(klass, double[].class)) {
            return InterfaceC8749G.h.f32785a;
        }
        if (Intrinsics.m34617b(klass, boolean[].class)) {
            return InterfaceC8749G.d.f32781a;
        }
        if (Intrinsics.m34617b(klass, byte[].class)) {
            return InterfaceC8749G.f.f32783a;
        }
        if (Intrinsics.m34617b(klass, URI.class)) {
            return InterfaceC8749G.v.f32799a;
        }
        if (Intrinsics.m34617b(klass, URL.class)) {
            return InterfaceC8749G.w.f32800a;
        }
        if (Intrinsics.m34617b(klass, Uri.class)) {
            return InterfaceC8749G.a.f32778a;
        }
        if (Intrinsics.m34617b(klass, File.class)) {
            return InterfaceC8749G.k.f32788a;
        }
        if (Intrinsics.m34617b(klass, Pair.class)) {
            return InterfaceC8749G.r.f32795a;
        }
        if (Intrinsics.m34617b(klass, Long.TYPE)) {
            return InterfaceC8749G.p.f32793a;
        }
        if (Intrinsics.m34617b(klass, C8135a.class)) {
            return InterfaceC8749G.i.f32786a;
        }
        if (Intrinsics.m34617b(klass, Object.class)) {
            return InterfaceC8749G.b.f32779a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC8749G m37530b(Class klass, C6753k c6753k) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        if (Map.class.isAssignableFrom(klass)) {
            return InterfaceC8749G.q.f32794a;
        }
        if (Enum.class.isAssignableFrom(klass)) {
            return InterfaceC8749G.j.f32787a;
        }
        if (InterfaceC7910e.class.isAssignableFrom(klass)) {
            return c6753k != null ? new InterfaceC8749G.o(c6753k) : InterfaceC8749G.u.f32798a;
        }
        if (AbstractC8194a.class.isAssignableFrom(klass)) {
            return InterfaceC8749G.m.f32790a;
        }
        if (InterfaceC8630i.class.isAssignableFrom(klass)) {
            return InterfaceC8749G.t.f32797a;
        }
        if (Object[].class.isAssignableFrom(klass)) {
            return InterfaceC8749G.c.f32780a;
        }
        return Collection.class.isAssignableFrom(klass) ? InterfaceC8749G.g.f32784a : InterfaceC8749G.s.f32796a;
    }
}
