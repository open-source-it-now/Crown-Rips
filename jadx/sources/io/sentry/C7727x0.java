package io.sentry;

import io.sentry.vendor.gson.stream.C7717a;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.x0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7727x0 implements InterfaceC7478j1 {

    /* JADX INFO: renamed from: a */
    private final C7717a f29981a;

    public C7727x0(Reader reader) {
        this.f29981a = new C7717a(reader);
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: I */
    public String mo32300I() {
        return this.f29981a.m33537I();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: I0 */
    public Date mo32301I0(ILogger iLogger) throws IOException {
        if (this.f29981a.peek() != EnumC7718b.NULL) {
            return InterfaceC7478j1.m32299t1(this.f29981a.m33537I(), iLogger);
        }
        this.f29981a.m33536A();
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: M0 */
    public Boolean mo32302M0() throws IOException {
        if (this.f29981a.peek() != EnumC7718b.NULL) {
            return Boolean.valueOf(this.f29981a.m33542p());
        }
        this.f29981a.m33536A();
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: O */
    public void mo32303O() throws IOException {
        this.f29981a.m33538O();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: Q */
    public Integer mo32304Q() throws IOException {
        if (this.f29981a.peek() != EnumC7718b.NULL) {
            return Integer.valueOf(this.f29981a.nextInt());
        }
        this.f29981a.m33536A();
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: V */
    public Long mo32305V() throws IOException {
        if (this.f29981a.peek() != EnumC7718b.NULL) {
            return Long.valueOf(this.f29981a.nextLong());
        }
        this.f29981a.m33536A();
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: a1 */
    public Float mo32306a1() throws IOException {
        if (this.f29981a.peek() != EnumC7718b.NULL) {
            return Float.valueOf(nextFloat());
        }
        this.f29981a.m33536A();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m33633c() {
        return this.f29981a.m33542p();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f29981a.close();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: d0 */
    public TimeZone mo32307d0(ILogger iLogger) throws IOException {
        if (this.f29981a.peek() == EnumC7718b.NULL) {
            this.f29981a.m33536A();
            return null;
        }
        try {
            return TimeZone.getTimeZone(this.f29981a.m33537I());
        } catch (Exception e10) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error when deserializing TimeZone", e10);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: d1 */
    public Object mo32308d1(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0) throws IOException {
        if (this.f29981a.peek() != EnumC7718b.NULL) {
            return interfaceC7583r0.mo30240a(this, iLogger);
        }
        this.f29981a.m33536A();
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: f0 */
    public String mo32309f0() throws IOException {
        if (this.f29981a.peek() != EnumC7718b.NULL) {
            return this.f29981a.m33537I();
        }
        this.f29981a.m33536A();
        return null;
    }

    /* JADX INFO: renamed from: g */
    public void m33634g() {
        this.f29981a.m33536A();
    }

    @Override // io.sentry.InterfaceC7478j1
    public boolean hasNext() {
        return this.f29981a.hasNext();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: m */
    public void mo32310m(boolean z10) {
        this.f29981a.m33540m(z10);
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: n0 */
    public Map mo32311n0(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0) throws IOException {
        if (this.f29981a.peek() == EnumC7718b.NULL) {
            this.f29981a.m33536A();
            return null;
        }
        this.f29981a.m33545u();
        HashMap map = new HashMap();
        if (this.f29981a.hasNext()) {
            while (true) {
                try {
                    map.put(this.f29981a.m33548z0(), interfaceC7583r0.mo30240a(this, iLogger));
                } catch (Exception e10) {
                    iLogger.mo30529b(EnumC7422f3.WARNING, "Failed to deserialize object in map.", e10);
                }
                if (this.f29981a.peek() != EnumC7718b.BEGIN_OBJECT && this.f29981a.peek() != EnumC7718b.NAME) {
                    break;
                }
            }
        }
        this.f29981a.m33543q();
        return map;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: n1 */
    public Object mo32312n1() {
        return new C7722w0().m33589e(this);
    }

    @Override // io.sentry.InterfaceC7478j1
    public double nextDouble() {
        return this.f29981a.nextDouble();
    }

    @Override // io.sentry.InterfaceC7478j1
    public float nextFloat() {
        return (float) this.f29981a.nextDouble();
    }

    @Override // io.sentry.InterfaceC7478j1
    public int nextInt() {
        return this.f29981a.nextInt();
    }

    @Override // io.sentry.InterfaceC7478j1
    public long nextLong() {
        return this.f29981a.nextLong();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: p0 */
    public void mo32313p0(ILogger iLogger, Map map, String str) {
        try {
            map.put(str, mo32312n1());
        } catch (Exception e10) {
            iLogger.mo30528a(EnumC7422f3.ERROR, e10, "Error deserializing unknown key: %s", str);
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    public EnumC7718b peek() {
        return this.f29981a.peek();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: q */
    public void mo32314q() {
        this.f29981a.m33543q();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: u */
    public void mo32315u() {
        this.f29981a.m33545u();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: u1 */
    public List mo32316u1(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0) throws IOException {
        if (this.f29981a.peek() == EnumC7718b.NULL) {
            this.f29981a.m33536A();
            return null;
        }
        this.f29981a.m33547z();
        ArrayList arrayList = new ArrayList();
        if (this.f29981a.hasNext()) {
            do {
                try {
                    arrayList.add(interfaceC7583r0.mo30240a(this, iLogger));
                } catch (Exception e10) {
                    iLogger.mo30529b(EnumC7422f3.WARNING, "Failed to deserialize object in list.", e10);
                }
            } while (this.f29981a.peek() == EnumC7718b.BEGIN_OBJECT);
        }
        this.f29981a.m33546w();
        return arrayList;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: v0 */
    public Double mo32317v0() throws IOException {
        if (this.f29981a.peek() != EnumC7718b.NULL) {
            return Double.valueOf(this.f29981a.nextDouble());
        }
        this.f29981a.m33536A();
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: w */
    public void mo32318w() {
        this.f29981a.m33546w();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: z */
    public void mo32319z() {
        this.f29981a.m33547z();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: z0 */
    public String mo32320z0() {
        return this.f29981a.m33548z0();
    }
}
