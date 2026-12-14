package com.facebook.imagepipeline.memory;

import java.util.LinkedList;
import java.util.Queue;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.imagepipeline.memory.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C4368b {

    /* JADX INFO: renamed from: a */
    public final int f17664a;

    /* JADX INFO: renamed from: b */
    public final int f17665b;

    /* JADX INFO: renamed from: c */
    final Queue f17666c;

    /* JADX INFO: renamed from: d */
    private final boolean f17667d;

    /* JADX INFO: renamed from: e */
    private int f17668e;

    public C4368b(int i10, int i11, int i12, boolean z10) {
        AbstractC0924k.m3504i(i10 > 0);
        AbstractC0924k.m3504i(i11 >= 0);
        AbstractC0924k.m3504i(i12 >= 0);
        this.f17664a = i10;
        this.f17665b = i11;
        this.f17666c = new LinkedList();
        this.f17668e = i12;
        this.f17667d = z10;
    }

    /* JADX INFO: renamed from: a */
    void mo19422a(Object obj) {
        this.f17666c.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m19423b() {
        AbstractC0924k.m3504i(this.f17668e > 0);
        this.f17668e--;
    }

    /* JADX INFO: renamed from: c */
    public Object m19424c() {
        Object objMo19428g = mo19428g();
        if (objMo19428g != null) {
            this.f17668e++;
        }
        return objMo19428g;
    }

    /* JADX INFO: renamed from: d */
    int m19425d() {
        return this.f17666c.size();
    }

    /* JADX INFO: renamed from: e */
    public void m19426e() {
        this.f17668e++;
    }

    /* JADX INFO: renamed from: f */
    public boolean m19427f() {
        return this.f17668e + m19425d() > this.f17665b;
    }

    /* JADX INFO: renamed from: g */
    public Object mo19428g() {
        return this.f17666c.poll();
    }

    /* JADX INFO: renamed from: h */
    public void m19429h(Object obj) {
        AbstractC0924k.m3502g(obj);
        if (this.f17667d) {
            AbstractC0924k.m3504i(this.f17668e > 0);
            this.f17668e--;
            mo19422a(obj);
        } else {
            int i10 = this.f17668e;
            if (i10 <= 0) {
                AbstractC1026a.m3961l("BUCKET", "Tried to release value %s from an empty bucket!", obj);
            } else {
                this.f17668e = i10 - 1;
                mo19422a(obj);
            }
        }
    }
}
