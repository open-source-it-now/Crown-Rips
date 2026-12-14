package com.facebook.imagepipeline.producers;

import android.net.Uri;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import p074G1.C0771a;
import p098I1.AbstractC0924k;
import p134L1.InterfaceC1297i;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4435o extends AbstractC4391L {
    public C4435o(InterfaceC1297i interfaceC1297i) {
        super(C0771a.m3083g(), interfaceC1297i);
    }

    /* JADX INFO: renamed from: g */
    static byte[] m19721g(String str) {
        AbstractC0924k.m3497b(Boolean.valueOf(str.substring(0, 5).equals("data:")));
        int iIndexOf = str.indexOf(44);
        String strSubstring = str.substring(iIndexOf + 1, str.length());
        if (m19722h(str.substring(0, iIndexOf))) {
            return Base64.decode(strSubstring, 0);
        }
        String strDecode = Uri.decode(strSubstring);
        AbstractC0924k.m3502g(strDecode);
        return strDecode.getBytes();
    }

    /* JADX INFO: renamed from: h */
    static boolean m19722h(String str) {
        if (!str.contains(";")) {
            return false;
        }
        String[] strArrSplit = str.split(";");
        return strArrSplit[strArrSplit.length - 1].equals("base64");
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: d */
    protected C2141k mo19512d(C2807b c2807b) {
        byte[] bArrM19721g = m19721g(c2807b.m10936v().toString());
        return m19523c(new ByteArrayInputStream(bArrM19721g), bArrM19721g.length);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: f */
    protected String mo19513f() {
        return "DataFetchProducer";
    }
}
