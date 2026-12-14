package com.facebook.imagepipeline.memory;

import java.util.LinkedList;
import p098I1.AbstractC0924k;
import p146M1.C1465f;

/* JADX INFO: renamed from: com.facebook.imagepipeline.memory.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C4374h extends C4368b {

    /* JADX INFO: renamed from: f */
    private LinkedList f17677f;

    public C4374h(int i10, int i11, int i12) {
        super(i10, i11, i12, false);
        this.f17677f = new LinkedList();
    }

    @Override // com.facebook.imagepipeline.memory.C4368b
    /* JADX INFO: renamed from: a */
    void mo19422a(Object obj) {
        C1465f c1465f = (C1465f) this.f17677f.poll();
        if (c1465f == null) {
            c1465f = new C1465f();
        }
        c1465f.m5402c(obj);
        this.f17666c.add(c1465f);
    }

    @Override // com.facebook.imagepipeline.memory.C4368b
    /* JADX INFO: renamed from: g */
    public Object mo19428g() {
        C1465f c1465f = (C1465f) this.f17666c.poll();
        AbstractC0924k.m3502g(c1465f);
        Object objM5401b = c1465f.m5401b();
        c1465f.m5400a();
        this.f17677f.add(c1465f);
        return objM5401b;
    }
}
