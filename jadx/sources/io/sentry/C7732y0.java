package io.sentry;

import io.sentry.util.AbstractC7693o;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: renamed from: io.sentry.y0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7732y0 {

    /* JADX INFO: renamed from: a */
    public final C6916A0 f30000a;

    public C7732y0(int i10) {
        this.f30000a = new C6916A0(i10);
    }

    /* JADX INFO: renamed from: b */
    private void m33658b(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger, Collection collection) {
        interfaceC7484k1.mo32402z();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m33662a(interfaceC7484k1, iLogger, it.next());
        }
        interfaceC7484k1.mo32401w();
    }

    /* JADX INFO: renamed from: c */
    private void m33659c(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger, Date date) {
        try {
            interfaceC7484k1.mo32388c(AbstractC7487l.m32411h(date));
        } catch (Exception e10) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error when serializing Date", e10);
            interfaceC7484k1.mo32396k();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m33660d(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger, Map map) {
        interfaceC7484k1.mo32400u();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                interfaceC7484k1.mo32397l((String) obj);
                m33662a(interfaceC7484k1, iLogger, map.get(obj));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: e */
    private void m33661e(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger, TimeZone timeZone) {
        try {
            interfaceC7484k1.mo32388c(timeZone.getID());
        } catch (Exception e10) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error when serializing TimeZone", e10);
            interfaceC7484k1.mo32396k();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33662a(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger, Object obj) {
        if (obj == null) {
            interfaceC7484k1.mo32396k();
            return;
        }
        if (obj instanceof Character) {
            interfaceC7484k1.mo32388c(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            interfaceC7484k1.mo32388c((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            interfaceC7484k1.mo32390e(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            interfaceC7484k1.mo32393h((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            m33659c(interfaceC7484k1, iLogger, (Date) obj);
            return;
        }
        if (obj instanceof TimeZone) {
            m33661e(interfaceC7484k1, iLogger, (TimeZone) obj);
            return;
        }
        if (obj instanceof InterfaceC6921B0) {
            ((InterfaceC6921B0) obj).serialize(interfaceC7484k1, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            m33658b(interfaceC7484k1, iLogger, (Collection) obj);
            return;
        }
        int i10 = 0;
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            ArrayList arrayList = new ArrayList(zArr.length);
            int length = zArr.length;
            while (i10 < length) {
                arrayList.add(Boolean.valueOf(zArr[i10]));
                i10++;
            }
            m33658b(interfaceC7484k1, iLogger, arrayList);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            ArrayList arrayList2 = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i10 < length2) {
                arrayList2.add(Byte.valueOf(bArr[i10]));
                i10++;
            }
            m33658b(interfaceC7484k1, iLogger, arrayList2);
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            ArrayList arrayList3 = new ArrayList(sArr.length);
            int length3 = sArr.length;
            while (i10 < length3) {
                arrayList3.add(Short.valueOf(sArr[i10]));
                i10++;
            }
            m33658b(interfaceC7484k1, iLogger, arrayList3);
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            ArrayList arrayList4 = new ArrayList(cArr.length);
            int length4 = cArr.length;
            while (i10 < length4) {
                arrayList4.add(Character.valueOf(cArr[i10]));
                i10++;
            }
            m33658b(interfaceC7484k1, iLogger, arrayList4);
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            ArrayList arrayList5 = new ArrayList(iArr.length);
            int length5 = iArr.length;
            while (i10 < length5) {
                arrayList5.add(Integer.valueOf(iArr[i10]));
                i10++;
            }
            m33658b(interfaceC7484k1, iLogger, arrayList5);
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            ArrayList arrayList6 = new ArrayList(jArr.length);
            int length6 = jArr.length;
            while (i10 < length6) {
                arrayList6.add(Long.valueOf(jArr[i10]));
                i10++;
            }
            m33658b(interfaceC7484k1, iLogger, arrayList6);
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            ArrayList arrayList7 = new ArrayList(fArr.length);
            int length7 = fArr.length;
            while (i10 < length7) {
                arrayList7.add(Float.valueOf(fArr[i10]));
                i10++;
            }
            m33658b(interfaceC7484k1, iLogger, arrayList7);
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            ArrayList arrayList8 = new ArrayList(dArr.length);
            int length8 = dArr.length;
            while (i10 < length8) {
                arrayList8.add(Double.valueOf(dArr[i10]));
                i10++;
            }
            m33658b(interfaceC7484k1, iLogger, arrayList8);
            return;
        }
        if (obj.getClass().isArray()) {
            m33658b(interfaceC7484k1, iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            m33660d(interfaceC7484k1, iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            interfaceC7484k1.mo32388c(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            m33658b(interfaceC7484k1, iLogger, AbstractC7693o.m33413a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            interfaceC7484k1.mo32390e(((AtomicBoolean) obj).get());
            return;
        }
        if (obj instanceof URI) {
            interfaceC7484k1.mo32388c(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            interfaceC7484k1.mo32388c(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            interfaceC7484k1.mo32388c(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            interfaceC7484k1.mo32388c(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            m33660d(interfaceC7484k1, iLogger, AbstractC7693o.m33416d((Calendar) obj));
            return;
        }
        if (obj.getClass().isEnum()) {
            interfaceC7484k1.mo32388c(obj.toString());
            return;
        }
        try {
            m33662a(interfaceC7484k1, iLogger, this.f30000a.m30234d(obj, iLogger));
        } catch (Exception e10) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Failed serializing unknown object.", e10);
            interfaceC7484k1.mo32388c("[OBJECT]");
        }
    }
}
