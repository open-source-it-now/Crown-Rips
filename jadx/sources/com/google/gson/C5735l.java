package com.google.gson;

import java.math.BigInteger;
import p030C5.AbstractC0312a;
import p030C5.C0317f;

/* JADX INFO: renamed from: com.google.gson.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5735l extends AbstractC5674g {

    /* JADX INFO: renamed from: a */
    private final Object f22189a;

    public C5735l(Boolean bool) {
        this.f22189a = AbstractC0312a.m1169b(bool);
    }

    /* JADX INFO: renamed from: q */
    private static boolean m24473q(C5735l c5735l) {
        Object obj = c5735l.f22189a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5735l.class != obj.getClass()) {
            return false;
        }
        C5735l c5735l = (C5735l) obj;
        if (this.f22189a == null) {
            return c5735l.f22189a == null;
        }
        if (m24473q(this) && m24473q(c5735l)) {
            return m24475l().longValue() == c5735l.m24475l().longValue();
        }
        Object obj2 = this.f22189a;
        if (!(obj2 instanceof Number) || !(c5735l.f22189a instanceof Number)) {
            return obj2.equals(c5735l.f22189a);
        }
        double dDoubleValue = m24475l().doubleValue();
        double dDoubleValue2 = c5735l.m24475l().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f22189a == null) {
            return 31;
        }
        if (m24473q(this)) {
            jDoubleToLongBits = m24475l().longValue();
        } else {
            Object obj = this.f22189a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m24475l().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    /* JADX INFO: renamed from: k */
    public boolean m24474k() {
        return m24477n() ? ((Boolean) this.f22189a).booleanValue() : Boolean.parseBoolean(m24476m());
    }

    /* JADX INFO: renamed from: l */
    public Number m24475l() {
        Object obj = this.f22189a;
        return obj instanceof String ? new C0317f((String) obj) : (Number) obj;
    }

    /* JADX INFO: renamed from: m */
    public String m24476m() {
        if (m24478r()) {
            return m24475l().toString();
        }
        return m24477n() ? ((Boolean) this.f22189a).toString() : (String) this.f22189a;
    }

    /* JADX INFO: renamed from: n */
    public boolean m24477n() {
        return this.f22189a instanceof Boolean;
    }

    /* JADX INFO: renamed from: r */
    public boolean m24478r() {
        return this.f22189a instanceof Number;
    }

    /* JADX INFO: renamed from: s */
    public boolean m24479s() {
        return this.f22189a instanceof String;
    }

    public C5735l(Number number) {
        this.f22189a = AbstractC0312a.m1169b(number);
    }

    public C5735l(String str) {
        this.f22189a = AbstractC0312a.m1169b(str);
    }
}
