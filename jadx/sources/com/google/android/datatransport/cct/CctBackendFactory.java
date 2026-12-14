package com.google.android.datatransport.cct;

import p029C4.AbstractC0306h;
import p029C4.InterfaceC0302d;
import p029C4.InterfaceC0311m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory implements InterfaceC0302d {
    @Override // p029C4.InterfaceC0302d
    public InterfaceC0311m create(AbstractC0306h abstractC0306h) {
        return new C5110d(abstractC0306h.mo1144b(), abstractC0306h.mo1147e(), abstractC0306h.mo1146d());
    }
}
