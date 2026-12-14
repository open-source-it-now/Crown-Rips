package io.sentry;

import io.sentry.util.AbstractC7693o;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: renamed from: io.sentry.A0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6916A0 {

    /* JADX INFO: renamed from: a */
    private final Set f27480a = new HashSet();

    /* JADX INFO: renamed from: b */
    private final int f27481b;

    C6916A0(int i10) {
        this.f27481b = i10;
    }

    /* JADX INFO: renamed from: a */
    private List m30231a(Collection collection, ILogger iLogger) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(m30234d(it.next(), iLogger));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private List m30232b(Object[] objArr, ILogger iLogger) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(m30234d(obj, iLogger));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private Map m30233c(Map map, ILogger iLogger) {
        HashMap map2 = new HashMap();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                map2.put(obj.toString(), m30234d(obj2, iLogger));
            } else {
                map2.put(obj.toString(), null);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: d */
    public Object m30234d(Object obj, ILogger iLogger) {
        Object string;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) {
            return obj;
        }
        if (obj instanceof Locale) {
            return obj.toString();
        }
        if (obj instanceof AtomicIntegerArray) {
            return AbstractC7693o.m33413a((AtomicIntegerArray) obj);
        }
        if (obj instanceof AtomicBoolean) {
            return Boolean.valueOf(((AtomicBoolean) obj).get());
        }
        if (obj instanceof URI) {
            return obj.toString();
        }
        if (obj instanceof InetAddress) {
            return obj.toString();
        }
        if (obj instanceof UUID) {
            return obj.toString();
        }
        if (obj instanceof Currency) {
            return obj.toString();
        }
        if (obj instanceof Calendar) {
            return AbstractC7693o.m33416d((Calendar) obj);
        }
        if (obj.getClass().isEnum()) {
            return obj.toString();
        }
        if (this.f27480a.contains(obj)) {
            iLogger.mo30530c(EnumC7422f3.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
            return obj.toString();
        }
        this.f27480a.add(obj);
        try {
            if (this.f27480a.size() > this.f27481b) {
                this.f27480a.remove(obj);
                iLogger.mo30530c(EnumC7422f3.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            try {
                if (obj.getClass().isArray()) {
                    string = m30232b((Object[]) obj, iLogger);
                } else if (obj instanceof Collection) {
                    string = m30231a((Collection) obj, iLogger);
                } else if (obj instanceof Map) {
                    string = m30233c((Map) obj, iLogger);
                } else {
                    Map mapM30235e = m30235e(obj, iLogger);
                    string = mapM30235e.isEmpty() ? obj.toString() : mapM30235e;
                }
                return string;
            } catch (Exception e10) {
                iLogger.mo30529b(EnumC7422f3.INFO, "Not serializing object due to throwing sub-path.", e10);
                return null;
            }
        } finally {
            this.f27480a.remove(obj);
        }
    }

    /* JADX INFO: renamed from: e */
    public Map m30235e(Object obj, ILogger iLogger) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap map = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    map.put(name, m30234d(field.get(obj), iLogger));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    iLogger.mo30530c(EnumC7422f3.INFO, "Cannot access field " + name + ".", new Object[0]);
                }
            }
        }
        return map;
    }
}
