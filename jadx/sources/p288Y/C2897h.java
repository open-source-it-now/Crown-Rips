package p288Y;

import androidx.datastore.preferences.protobuf.AbstractC3614f;
import androidx.datastore.preferences.protobuf.AbstractC3635t;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p240U.C2423d;
import p240U.InterfaceC2409A;
import p276X.AbstractC2797d;
import p276X.C2799f;
import p276X.C2800g;
import p276X.C2801h;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: Y.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2897h implements InterfaceC2409A {

    /* JADX INFO: renamed from: a */
    public static final C2897h f10382a = new C2897h();

    /* JADX INFO: renamed from: Y.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10383a;

        static {
            int[] iArr = new int[C2801h.b.values().length];
            try {
                iArr[C2801h.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2801h.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2801h.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2801h.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C2801h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C2801h.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C2801h.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C2801h.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C2801h.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f10383a = iArr;
        }
    }

    private C2897h() {
    }

    /* JADX INFO: renamed from: d */
    private final void m11331d(String str, C2801h c2801h, C2892c c2892c) throws C2423d {
        C2801h.b bVarM10883g0 = c2801h.m10883g0();
        switch (bVarM10883g0 == null ? -1 : a.f10383a[bVarM10883g0.ordinal()]) {
            case -1:
                throw new C2423d("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new C8206k();
            case 1:
                c2892c.m11319j(AbstractC2898i.m11335a(str), Boolean.valueOf(c2801h.m10875X()));
                return;
            case 2:
                c2892c.m11319j(AbstractC2898i.m11338d(str), Float.valueOf(c2801h.m10878b0()));
                return;
            case 3:
                c2892c.m11319j(AbstractC2898i.m11337c(str), Double.valueOf(c2801h.m10877a0()));
                return;
            case 4:
                c2892c.m11319j(AbstractC2898i.m11339e(str), Integer.valueOf(c2801h.m10879c0()));
                return;
            case 5:
                c2892c.m11319j(AbstractC2898i.m11340f(str), Long.valueOf(c2801h.m10880d0()));
                return;
            case 6:
                AbstractC2895f.a aVarM11341g = AbstractC2898i.m11341g(str);
                String strM10881e0 = c2801h.m10881e0();
                Intrinsics.checkNotNullExpressionValue(strM10881e0, "value.string");
                c2892c.m11319j(aVarM11341g, strM10881e0);
                return;
            case 7:
                AbstractC2895f.a aVarM11342h = AbstractC2898i.m11342h(str);
                List listM10854T = c2801h.m10882f0().m10854T();
                Intrinsics.checkNotNullExpressionValue(listM10854T, "value.stringSet.stringsList");
                c2892c.m11319j(aVarM11342h, CollectionsKt.m34272Y0(listM10854T));
                return;
            case 8:
                AbstractC2895f.a aVarM11336b = AbstractC2898i.m11336b(str);
                byte[] bArrM15098t = c2801h.m10876Y().m15098t();
                Intrinsics.checkNotNullExpressionValue(bArrM15098t, "value.bytes.toByteArray()");
                c2892c.m11319j(aVarM11336b, bArrM15098t);
                return;
            case 9:
                throw new C2423d("Value not set.", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: f */
    private final C2801h m11332f(Object obj) {
        if (obj instanceof Boolean) {
            AbstractC3635t abstractC3635tM15574j = C2801h.m10866h0().m10884r(((Boolean) obj).booleanValue()).m15574j();
            Intrinsics.checkNotNullExpressionValue(abstractC3635tM15574j, "newBuilder().setBoolean(value).build()");
            return (C2801h) abstractC3635tM15574j;
        }
        if (obj instanceof Float) {
            AbstractC3635t abstractC3635tM15574j2 = C2801h.m10866h0().m10887u(((Number) obj).floatValue()).m15574j();
            Intrinsics.checkNotNullExpressionValue(abstractC3635tM15574j2, "newBuilder().setFloat(value).build()");
            return (C2801h) abstractC3635tM15574j2;
        }
        if (obj instanceof Double) {
            AbstractC3635t abstractC3635tM15574j3 = C2801h.m10866h0().m10886t(((Number) obj).doubleValue()).m15574j();
            Intrinsics.checkNotNullExpressionValue(abstractC3635tM15574j3, "newBuilder().setDouble(value).build()");
            return (C2801h) abstractC3635tM15574j3;
        }
        if (obj instanceof Integer) {
            AbstractC3635t abstractC3635tM15574j4 = C2801h.m10866h0().m10888v(((Number) obj).intValue()).m15574j();
            Intrinsics.checkNotNullExpressionValue(abstractC3635tM15574j4, "newBuilder().setInteger(value).build()");
            return (C2801h) abstractC3635tM15574j4;
        }
        if (obj instanceof Long) {
            AbstractC3635t abstractC3635tM15574j5 = C2801h.m10866h0().m10889w(((Number) obj).longValue()).m15574j();
            Intrinsics.checkNotNullExpressionValue(abstractC3635tM15574j5, "newBuilder().setLong(value).build()");
            return (C2801h) abstractC3635tM15574j5;
        }
        if (obj instanceof String) {
            AbstractC3635t abstractC3635tM15574j6 = C2801h.m10866h0().m10890x((String) obj).m15574j();
            Intrinsics.checkNotNullExpressionValue(abstractC3635tM15574j6, "newBuilder().setString(value).build()");
            return (C2801h) abstractC3635tM15574j6;
        }
        if (obj instanceof Set) {
            C2801h.a aVarM10866h0 = C2801h.m10866h0();
            C2800g.a aVarM10853U = C2800g.m10853U();
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            AbstractC3635t abstractC3635tM15574j7 = aVarM10866h0.m10891y(aVarM10853U.m10855r((Set) obj)).m15574j();
            Intrinsics.checkNotNullExpressionValue(abstractC3635tM15574j7, "newBuilder()\n           …                 .build()");
            return (C2801h) abstractC3635tM15574j7;
        }
        if (obj instanceof byte[]) {
            AbstractC3635t abstractC3635tM15574j8 = C2801h.m10866h0().m10885s(AbstractC3614f.m15084f((byte[]) obj)).m15574j();
            Intrinsics.checkNotNullExpressionValue(abstractC3635tM15574j8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (C2801h) abstractC3635tM15574j8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // p240U.InterfaceC2409A
    /* JADX INFO: renamed from: c */
    public Object mo9353c(InputStream inputStream, InterfaceC8486c interfaceC8486c) throws C2423d {
        C2799f c2799fM10837a = AbstractC2797d.f9985a.m10837a(inputStream);
        C2892c c2892cM11330b = AbstractC2896g.m11330b(new AbstractC2895f.b[0]);
        Map mapM10845R = c2799fM10837a.m10845R();
        Intrinsics.checkNotNullExpressionValue(mapM10845R, "preferencesProto.preferencesMap");
        for (Map.Entry entry : mapM10845R.entrySet()) {
            String name = (String) entry.getKey();
            C2801h value = (C2801h) entry.getValue();
            C2897h c2897h = f10382a;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            c2897h.m11331d(name, value, c2892cM11330b);
        }
        return c2892cM11330b.m11327e();
    }

    @Override // p240U.InterfaceC2409A
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC2895f mo9351a() {
        return AbstractC2896g.m11329a();
    }

    @Override // p240U.InterfaceC2409A
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object mo9352b(AbstractC2895f abstractC2895f, OutputStream outputStream, InterfaceC8486c interfaceC8486c) {
        Map mapMo11312a = abstractC2895f.mo11312a();
        C2799f.a aVarM10843U = C2799f.m10843U();
        for (Map.Entry entry : mapMo11312a.entrySet()) {
            aVarM10843U.m10847r(((AbstractC2895f.a) entry.getKey()).m11328a(), m11332f(entry.getValue()));
        }
        ((C2799f) aVarM10843U.m15574j()).m14983i(outputStream);
        return Unit.f30640a;
    }
}
