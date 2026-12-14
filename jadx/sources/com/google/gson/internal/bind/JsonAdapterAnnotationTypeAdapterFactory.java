package com.google.gson.internal.bind;

import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.InterfaceC5742s;
import p018B5.InterfaceC0174b;
import p030C5.C0314c;
import p066F5.C0617a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements InterfaceC5742s {

    /* JADX INFO: renamed from: a */
    private final C0314c f22056a;

    public JsonAdapterAnnotationTypeAdapterFactory(C0314c c0314c) {
        this.f22056a = c0314c;
    }

    @Override // com.google.gson.InterfaceC5742s
    /* JADX INFO: renamed from: a */
    public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
        InterfaceC0174b interfaceC0174b = (InterfaceC0174b) c0617a.m2536c().getAnnotation(InterfaceC0174b.class);
        if (interfaceC0174b == null) {
            return null;
        }
        return m24380b(this.f22056a, c5671d, c0617a, interfaceC0174b);
    }

    /* JADX INFO: renamed from: b */
    AbstractC5741r m24380b(C0314c c0314c, C5671d c5671d, C0617a c0617a, InterfaceC0174b interfaceC0174b) {
        AbstractC5741r abstractC5741rMo24370a;
        Object objMo1195a = c0314c.m1194a(C0617a.m2534a(interfaceC0174b.value())).mo1195a();
        if (objMo1195a instanceof AbstractC5741r) {
            abstractC5741rMo24370a = (AbstractC5741r) objMo1195a;
        } else {
            if (!(objMo1195a instanceof InterfaceC5742s)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objMo1195a.getClass().getName() + " as a @JsonAdapter for " + c0617a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            abstractC5741rMo24370a = ((InterfaceC5742s) objMo1195a).mo24370a(c5671d, c0617a);
        }
        return (abstractC5741rMo24370a == null || !interfaceC0174b.nullSafe()) ? abstractC5741rMo24370a : abstractC5741rMo24370a.m24483a();
    }
}
