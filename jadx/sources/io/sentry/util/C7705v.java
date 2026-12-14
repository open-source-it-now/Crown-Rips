package io.sentry.util;

import io.sentry.AbstractC7487l;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7484k1;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: renamed from: io.sentry.util.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7705v implements InterfaceC7484k1 {

    /* JADX INFO: renamed from: a */
    final Map f29852a;

    /* JADX INFO: renamed from: b */
    final ArrayDeque f29853b;

    public C7705v(Map map) {
        this.f29852a = map;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f29853b = arrayDeque;
        arrayDeque.addLast(map);
    }

    /* JADX INFO: renamed from: A */
    private void m33437A(ILogger iLogger, Date date) {
        try {
            mo32388c(AbstractC7487l.m32411h(date));
        } catch (Exception e10) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error when serializing Date", e10);
            mo32396k();
        }
    }

    /* JADX INFO: renamed from: B */
    private void m33438B(ILogger iLogger, Map map) {
        mo32400u();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                mo32397l((String) obj);
                mo32394i(iLogger, map.get(obj));
            }
        }
        mo32399q();
    }

    /* JADX INFO: renamed from: C */
    private void m33439C(ILogger iLogger, TimeZone timeZone) {
        try {
            mo32388c(timeZone.getID());
        } catch (Exception e10) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error when serializing TimeZone", e10);
            mo32396k();
        }
    }

    /* JADX INFO: renamed from: v */
    private Map m33440v() {
        Object objPeekLast = this.f29853b.peekLast();
        if (objPeekLast == null) {
            throw new IllegalStateException("Stack is empty.");
        }
        if (objPeekLast instanceof Map) {
            return (Map) objPeekLast;
        }
        throw new IllegalStateException("Stack element is not a Map.");
    }

    /* JADX INFO: renamed from: x */
    private void m33441x(Object obj) {
        Object objPeekLast = this.f29853b.peekLast();
        if (objPeekLast instanceof List) {
            ((List) objPeekLast).add(obj);
        } else {
            if (!(objPeekLast instanceof String)) {
                throw new IllegalStateException("Invalid stack state, expected array or string on top");
            }
            m33440v().put((String) this.f29853b.removeLast(), obj);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m33442y(ILogger iLogger, Collection collection) {
        mo32402z();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            mo32394i(iLogger, it.next());
        }
        mo32401w();
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public C7705v mo32387b(double d10) {
        m33441x(Double.valueOf(d10));
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C7705v mo32386a(long j10) {
        m33441x(Long.valueOf(j10));
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public C7705v mo32394i(ILogger iLogger, Object obj) {
        if (obj == null) {
            mo32396k();
            return this;
        }
        if (obj instanceof Character) {
            mo32388c(Character.toString(((Character) obj).charValue()));
            return this;
        }
        if (obj instanceof String) {
            mo32388c((String) obj);
            return this;
        }
        if (obj instanceof Boolean) {
            mo32390e(((Boolean) obj).booleanValue());
            return this;
        }
        if (obj instanceof Number) {
            mo32393h((Number) obj);
            return this;
        }
        if (obj instanceof Date) {
            m33437A(iLogger, (Date) obj);
            return this;
        }
        if (obj instanceof TimeZone) {
            m33439C(iLogger, (TimeZone) obj);
            return this;
        }
        if (obj instanceof InterfaceC6921B0) {
            ((InterfaceC6921B0) obj).serialize(this, iLogger);
            return this;
        }
        if (obj instanceof Collection) {
            m33442y(iLogger, (Collection) obj);
            return this;
        }
        if (obj.getClass().isArray()) {
            m33442y(iLogger, Arrays.asList((Object[]) obj));
            return this;
        }
        if (obj instanceof Map) {
            m33438B(iLogger, (Map) obj);
            return this;
        }
        if (obj instanceof Locale) {
            mo32388c(obj.toString());
            return this;
        }
        if (obj instanceof AtomicIntegerArray) {
            m33442y(iLogger, AbstractC7693o.m33413a((AtomicIntegerArray) obj));
            return this;
        }
        if (obj instanceof AtomicBoolean) {
            mo32390e(((AtomicBoolean) obj).get());
            return this;
        }
        if (obj instanceof URI) {
            mo32388c(obj.toString());
            return this;
        }
        if (obj instanceof InetAddress) {
            mo32388c(obj.toString());
            return this;
        }
        if (obj instanceof UUID) {
            mo32388c(obj.toString());
            return this;
        }
        if (obj instanceof Currency) {
            mo32388c(obj.toString());
            return this;
        }
        if (obj instanceof Calendar) {
            m33438B(iLogger, AbstractC7693o.m33416d((Calendar) obj));
            return this;
        }
        if (obj.getClass().isEnum()) {
            mo32388c(obj.toString());
            return this;
        }
        iLogger.mo30530c(EnumC7422f3.WARNING, "Failed serializing unknown object.", obj);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public C7705v mo32395j(Boolean bool) {
        m33441x(bool);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public C7705v mo32393h(Number number) {
        m33441x(number);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public C7705v mo32388c(String str) {
        m33441x(str);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C7705v mo32390e(boolean z10) {
        m33441x(Boolean.valueOf(z10));
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: d */
    public String mo32389d() {
        return null;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C7705v mo32402z() {
        this.f29853b.add(new ArrayList());
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C7705v mo32400u() {
        this.f29853b.addLast(new HashMap());
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public C7705v mo32401w() {
        mo32399q();
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C7705v mo32399q() {
        m33441x(this.f29853b.removeLast());
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C7705v mo32397l(String str) {
        this.f29853b.add(str);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C7705v mo32396k() {
        m33441x(null);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: f */
    public InterfaceC7484k1 mo32391f(String str) {
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: g */
    public void mo32392g(String str) {
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: m */
    public void mo32398m(boolean z10) {
    }
}
