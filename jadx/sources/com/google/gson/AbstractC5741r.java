package com.google.gson;

import com.google.gson.internal.bind.C5727b;
import java.io.IOException;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: renamed from: com.google.gson.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5741r {

    /* JADX INFO: renamed from: com.google.gson.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC5741r {
        a() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: b */
        public Object mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return AbstractC5741r.this.mo24341b(c0799a);
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: d */
        public void mo24342d(C0801c c0801c, Object obj) throws IOException {
            if (obj == null) {
                c0801c.mo3204x0();
            } else {
                AbstractC5741r.this.mo24342d(c0801c, obj);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC5741r m24483a() {
        return new a();
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo24341b(C0799a c0799a);

    /* JADX INFO: renamed from: c */
    public final AbstractC5674g m24484c(Object obj) {
        try {
            C5727b c5727b = new C5727b();
            mo24342d(c5727b, obj);
            return c5727b.m24463N1();
        } catch (IOException e10) {
            throw new C5675h(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo24342d(C0801c c0801c, Object obj);
}
