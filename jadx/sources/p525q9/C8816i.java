package p525q9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p105I8.EnumC0992l;
import p141L8.InterfaceC1367H;

/* JADX INFO: renamed from: q9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8816i {

    /* JADX INFO: renamed from: a */
    public static final C8816i f32987a = new C8816i();

    private C8816i() {
    }

    /* JADX INFO: renamed from: c */
    private final C8809b m37704c(List list, InterfaceC1367H interfaceC1367H, EnumC0992l enumC0992l) {
        List listT0 = CollectionsKt.m34262T0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            AbstractC8814g abstractC8814gM37706f = m37706f(this, it.next(), null, 2, null);
            if (abstractC8814gM37706f != null) {
                arrayList.add(abstractC8814gM37706f);
            }
        }
        if (interfaceC1367H == null) {
            return new C8809b(arrayList, new C8815h(enumC0992l));
        }
        AbstractC0382d0 abstractC0382d0M3769P = interfaceC1367H.mo2265o().m3769P(enumC0992l);
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3769P, "getPrimitiveArrayKotlinType(...)");
        return new C8833z(arrayList, abstractC0382d0M3769P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final AbstractC0367S m37705d(EnumC0992l enumC0992l, InterfaceC1367H it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC0382d0 abstractC0382d0M3769P = it.mo2265o().m3769P(enumC0992l);
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3769P, "getPrimitiveArrayKotlinType(...)");
        return abstractC0382d0M3769P;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ AbstractC8814g m37706f(C8816i c8816i, Object obj, InterfaceC1367H interfaceC1367H, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            interfaceC1367H = null;
        }
        return c8816i.m37708e(obj, interfaceC1367H);
    }

    /* JADX INFO: renamed from: b */
    public final C8809b m37707b(List value, AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        return new C8833z(value, type);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC8814g m37708e(Object obj, InterfaceC1367H interfaceC1367H) {
        if (obj instanceof Byte) {
            return new C8811d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new C8830w(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new C8821n(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C8827t(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new C8812e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new C8820m(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new C8817j(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C8810c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new C8831x((String) obj);
        }
        if (obj instanceof byte[]) {
            return m37704c(AbstractC7967j.m34437C0((byte[]) obj), interfaceC1367H, EnumC0992l.BYTE);
        }
        if (obj instanceof short[]) {
            return m37704c(AbstractC7967j.m34451J0((short[]) obj), interfaceC1367H, EnumC0992l.SHORT);
        }
        if (obj instanceof int[]) {
            return m37704c(AbstractC7967j.m34445G0((int[]) obj), interfaceC1367H, EnumC0992l.INT);
        }
        if (obj instanceof long[]) {
            return m37704c(AbstractC7967j.m34447H0((long[]) obj), interfaceC1367H, EnumC0992l.LONG);
        }
        if (obj instanceof char[]) {
            return m37704c(AbstractC7967j.m34439D0((char[]) obj), interfaceC1367H, EnumC0992l.CHAR);
        }
        if (obj instanceof float[]) {
            return m37704c(AbstractC7967j.m34443F0((float[]) obj), interfaceC1367H, EnumC0992l.FLOAT);
        }
        if (obj instanceof double[]) {
            return m37704c(AbstractC7967j.m34441E0((double[]) obj), interfaceC1367H, EnumC0992l.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return m37704c(AbstractC7967j.m34453K0((boolean[]) obj), interfaceC1367H, EnumC0992l.BOOLEAN);
        }
        if (obj == null) {
            return new C8828u();
        }
        return null;
    }
}
