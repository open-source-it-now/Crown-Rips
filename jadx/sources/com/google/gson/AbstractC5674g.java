package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;
import p030C5.AbstractC0322k;
import p078G5.C0801c;

/* JADX INFO: renamed from: com.google.gson.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5674g {
    /* JADX INFO: renamed from: a */
    public C5672e m24355a() {
        if (m24358e()) {
            return (C5672e) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* JADX INFO: renamed from: b */
    public C5733j m24356b() {
        if (m24360g()) {
            return (C5733j) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* JADX INFO: renamed from: d */
    public C5735l m24357d() {
        if (m24361i()) {
            return (C5735l) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* JADX INFO: renamed from: e */
    public boolean m24358e() {
        return this instanceof C5672e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m24359f() {
        return this instanceof C5676i;
    }

    /* JADX INFO: renamed from: g */
    public boolean m24360g() {
        return this instanceof C5733j;
    }

    /* JADX INFO: renamed from: i */
    public boolean m24361i() {
        return this instanceof C5735l;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C0801c c0801c = new C0801c(stringWriter);
            c0801c.m3198m(true);
            AbstractC0322k.m1223a(this, c0801c);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
