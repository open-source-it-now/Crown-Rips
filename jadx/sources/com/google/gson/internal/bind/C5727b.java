package com.google.gson.internal.bind;

import com.google.gson.AbstractC5674g;
import com.google.gson.C5672e;
import com.google.gson.C5676i;
import com.google.gson.C5733j;
import com.google.gson.C5735l;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import p078G5.C0801c;

/* JADX INFO: renamed from: com.google.gson.internal.bind.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5727b extends C0801c {

    /* JADX INFO: renamed from: u */
    private static final Writer f22168u = new a();

    /* JADX INFO: renamed from: v */
    private static final C5735l f22169v = new C5735l("closed");

    /* JADX INFO: renamed from: r */
    private final List f22170r;

    /* JADX INFO: renamed from: s */
    private String f22171s;

    /* JADX INFO: renamed from: t */
    private AbstractC5674g f22172t;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public C5727b() {
        super(f22168u);
        this.f22170r = new ArrayList();
        this.f22172t = C5676i.f22034a;
    }

    /* JADX INFO: renamed from: O1 */
    private AbstractC5674g m24461O1() {
        List list = this.f22170r;
        return (AbstractC5674g) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: P1 */
    private void m24462P1(AbstractC5674g abstractC5674g) {
        if (this.f22171s != null) {
            if (!abstractC5674g.m24359f() || m3203v()) {
                ((C5733j) m24461O1()).m24471k(this.f22171s, abstractC5674g);
            }
            this.f22171s = null;
            return;
        }
        if (this.f22170r.isEmpty()) {
            this.f22172t = abstractC5674g;
            return;
        }
        AbstractC5674g abstractC5674gM24461O1 = m24461O1();
        if (!(abstractC5674gM24461O1 instanceof C5672e)) {
            throw new IllegalStateException();
        }
        ((C5672e) abstractC5674gM24461O1).m24354k(abstractC5674g);
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: F */
    public C0801c mo3189F(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f22170r.isEmpty() || this.f22171s != null) {
            throw new IllegalStateException();
        }
        if (!(m24461O1() instanceof C5733j)) {
            throw new IllegalStateException();
        }
        this.f22171s = str;
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: H1 */
    public C0801c mo3190H1(long j10) {
        m24462P1(new C5735l(Long.valueOf(j10)));
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: I1 */
    public C0801c mo3191I1(Boolean bool) {
        if (bool == null) {
            return mo3204x0();
        }
        m24462P1(new C5735l(bool));
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: J1 */
    public C0801c mo3192J1(Number number) {
        if (number == null) {
            return mo3204x0();
        }
        if (!m3188B()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m24462P1(new C5735l(number));
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: K1 */
    public C0801c mo3193K1(String str) {
        if (str == null) {
            return mo3204x0();
        }
        m24462P1(new C5735l(str));
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: L1 */
    public C0801c mo3194L1(boolean z10) {
        m24462P1(new C5735l(Boolean.valueOf(z10)));
        return this;
    }

    /* JADX INFO: renamed from: N1 */
    public AbstractC5674g m24463N1() {
        if (this.f22170r.isEmpty()) {
            return this.f22172t;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f22170r);
    }

    @Override // p078G5.C0801c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f22170r.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f22170r.add(f22169v);
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: h */
    public C0801c mo3195h() {
        C5672e c5672e = new C5672e();
        m24462P1(c5672e);
        this.f22170r.add(c5672e);
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: i */
    public C0801c mo3196i() {
        C5733j c5733j = new C5733j();
        m24462P1(c5733j);
        this.f22170r.add(c5733j);
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: o */
    public C0801c mo3200o() {
        if (this.f22170r.isEmpty() || this.f22171s != null) {
            throw new IllegalStateException();
        }
        if (!(m24461O1() instanceof C5672e)) {
            throw new IllegalStateException();
        }
        List list = this.f22170r;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: p */
    public C0801c mo3201p() {
        if (this.f22170r.isEmpty() || this.f22171s != null) {
            throw new IllegalStateException();
        }
        if (!(m24461O1() instanceof C5733j)) {
            throw new IllegalStateException();
        }
        List list = this.f22170r;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p078G5.C0801c
    /* JADX INFO: renamed from: x0 */
    public C0801c mo3204x0() {
        m24462P1(C5676i.f22034a);
        return this;
    }

    @Override // p078G5.C0801c, java.io.Flushable
    public void flush() {
    }
}
