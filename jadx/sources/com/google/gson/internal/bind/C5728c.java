package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;

/* JADX INFO: renamed from: com.google.gson.internal.bind.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5728c extends AbstractC5741r {

    /* JADX INFO: renamed from: a */
    private final C5671d f22173a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5741r f22174b;

    /* JADX INFO: renamed from: c */
    private final Type f22175c;

    C5728c(C5671d c5671d, AbstractC5741r abstractC5741r, Type type) {
        this.f22173a = c5671d;
        this.f22174b = abstractC5741r;
        this.f22175c = type;
    }

    /* JADX INFO: renamed from: e */
    private Type m24464e(Type type, Object obj) {
        return (obj == null || !(type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) ? type : obj.getClass();
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: b */
    public Object mo24341b(C0799a c0799a) {
        return this.f22174b.mo24341b(c0799a);
    }

    @Override // com.google.gson.AbstractC5741r
    /* JADX INFO: renamed from: d */
    public void mo24342d(C0801c c0801c, Object obj) {
        AbstractC5741r abstractC5741rM24329k = this.f22174b;
        Type typeM24464e = m24464e(this.f22175c, obj);
        if (typeM24464e != this.f22175c) {
            abstractC5741rM24329k = this.f22173a.m24329k(C0617a.m2535b(typeM24464e));
            if (abstractC5741rM24329k instanceof ReflectiveTypeAdapterFactory.C5687b) {
                AbstractC5741r abstractC5741r = this.f22174b;
                if (!(abstractC5741r instanceof ReflectiveTypeAdapterFactory.C5687b)) {
                    abstractC5741rM24329k = abstractC5741r;
                }
            }
        }
        abstractC5741rM24329k.mo24342d(c0801c, obj);
    }
}
