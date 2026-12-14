package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzlf extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlf(zzly zzlyVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = zzlyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzlf(this.zzc, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlf) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057 A[PHI: r7
  0x0057: PHI (r7v14 java.lang.Object) = (r7v11 java.lang.Object), (r7v0 java.lang.Object) binds: [B:16:0x0055, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r7 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzb;
        if (i10 == 0) {
            AbstractC8209n.m35242b(obj);
            zzly zzlyVar = this.zzc;
            this.zzb = 1;
            obj = zzlyVar.zzv(this);
            if (obj != objE) {
            }
            return objE;
        }
        if (i10 == 1) {
            AbstractC8209n.m35242b(obj);
        } else {
            if (i10 == 2) {
                AbstractC8209n.m35242b(obj);
                ((WebView) obj).getSettings().setJavaScriptEnabled(true);
                zzly zzlyVar2 = this.zzc;
                this.zza = null;
                this.zzb = 3;
                obj = zzlyVar2.zzv(this);
                if (obj != objE) {
                    zzly zzlyVar3 = this.zzc;
                    ((WebView) obj).addJavascriptInterface(zzlyVar3.zzr(), "RN");
                    this.zzb = 4;
                    obj = zzlyVar3.zzv(this);
                }
                return objE;
            }
            AbstractC8209n.m35242b(obj);
            if (i10 == 3) {
                zzly zzlyVar4 = this.zzc;
                ((WebView) obj).addJavascriptInterface(zzlyVar4.zzr(), "RN");
                this.zzb = 4;
                obj = zzlyVar4.zzv(this);
            }
        }
        ((WebView) obj).setWebViewClient(new zzle(this.zzc));
        return Unit.f30640a;
        ((WebView) obj).removeJavascriptInterface("RN");
        zzly zzlyVar5 = this.zzc;
        this.zza = zzlyVar5;
        this.zzb = 2;
        obj = zzlyVar5.zzv(this);
        if (obj != objE) {
            ((WebView) obj).getSettings().setJavaScriptEnabled(true);
            zzly zzlyVar6 = this.zzc;
            this.zza = null;
            this.zzb = 3;
            obj = zzlyVar6.zzv(this);
            if (obj != objE) {
                zzly zzlyVar7 = this.zzc;
                ((WebView) obj).addJavascriptInterface(zzlyVar7.zzr(), "RN");
                this.zzb = 4;
                obj = zzlyVar7.zzv(this);
            }
        }
        return objE;
    }
}
