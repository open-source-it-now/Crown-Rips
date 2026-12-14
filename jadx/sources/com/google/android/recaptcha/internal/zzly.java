package com.google.android.recaptcha.internal;

import android.app.Application;
import android.webkit.WebView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC2003i;
import p190P9.C1981a1;
import p190P9.InterfaceC2033x;
import p462l8.AbstractC8202g;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzly extends zzg {
    public InterfaceC2033x zza;
    public zzik zzb;
    private zzxn zze;
    private final Lazy zzi;
    private final Lazy zzj;
    private final Lazy zzk;
    private final Lazy zzl;
    private final Lazy zzm;
    private final Lazy zzn;
    private final Lazy zzo;
    private final Map zzc = zzlz.zza();
    private final Map zzd = new LinkedHashMap();
    private final zzdj zzf = new zzdj(zzmc.zza);
    private final zzmf zzg = zzmf.zzc();
    private final zzld zzh = new zzld(this);

    public zzly() {
        int i10 = zzby.zza;
        this.zzi = AbstractC8202g.m35228a(zzlm.zza);
        this.zzj = AbstractC8202g.m35228a(zzln.zza);
        this.zzk = AbstractC8202g.m35228a(zzlo.zza);
        this.zzl = AbstractC8202g.m35228a(zzlp.zza);
        this.zzm = AbstractC8202g.m35228a(zzlq.zza);
        this.zzn = AbstractC8202g.m35228a(zzlr.zza);
        this.zzo = AbstractC8202g.m35228a(zzls.zza);
    }

    private final Application zzC() {
        return (Application) this.zzm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzcr zzD() {
        return (zzcr) this.zzn.getValue();
    }

    public static final /* synthetic */ zzcy zzm(zzly zzlyVar) {
        return (zzcy) zzlyVar.zzj.getValue();
    }

    public static final /* synthetic */ zzgs zzo(zzly zzlyVar) {
        return (zzgs) zzlyVar.zzo.getValue();
    }

    public static final /* synthetic */ zzib zzp(zzly zzlyVar) {
        return (zzib) zzlyVar.zzl.getValue();
    }

    public static final /* synthetic */ zzig zzq(zzly zzlyVar) {
        return (zzig) zzlyVar.zzk.getValue();
    }

    public static final /* synthetic */ Object zzu(zzly zzlyVar, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzlu(zzlyVar, null));
    }

    public final zzip zzB(zzxn zzxnVar, zzdo zzdoVar, WebView webView) {
        zzis zzisVar = new zzis(webView, zzD().zzb());
        zzku zzkuVar = new zzku();
        zzkuVar.zzb(CollectionsKt.m34264U0(zzxnVar.zzQ()));
        zzjb zzjbVar = new zzjb(zzisVar, zzdoVar, new zzct());
        zzkv zzkvVar = new zzkv(zzkuVar, new zzks());
        zzjbVar.zze(3, zzC());
        zzjbVar.zze(5, zzlb.class.getMethod("cs", new Object[0].getClass()));
        zzjbVar.zze(6, new zzkw(zzC()));
        zzjbVar.zze(7, new zzky());
        zzjbVar.zze(8, new zzlc(zzC()));
        zzjbVar.zze(9, new zzkz(zzC()));
        zzjbVar.zze(10, new zzkx(zzC()));
        return new zzip(zzD().zzd(), zzjbVar, zzkvVar, zzij.zza());
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zza(String str, InterfaceC8486c interfaceC8486c) {
        zzxw zzxwVarZzf = zzxx.zzf();
        zzxwVarZzf.zze(str);
        return zzxwVarZzf.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzb(String str, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzlk(this, str, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzc(zzcg zzcgVar, InterfaceC8486c interfaceC8486c) {
        Intrinsics.m34617b(zzcgVar.zza(), zzcd.zzb);
        return Unit.f30640a;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzd(zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzll(zzxnVar, this, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zze(String str, long j10, Exception exc, InterfaceC8486c interfaceC8486c) {
        exc.getMessage();
        InterfaceC2033x interfaceC2033x = (InterfaceC2033x) this.zzd.remove(str);
        if (interfaceC2033x != null) {
            AbstractC7993b.m34579a(interfaceC2033x.mo7849p(exc));
        }
        return Unit.f30640a;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzf(Exception exc, InterfaceC8486c interfaceC8486c) {
        return ((exc instanceof C1981a1) && this.zzh.zza() == null) ? new zzcg(zzce.zzc, zzcd.zzH, null, null, 12, null) : zzh.zza(exc, new zzcg(zzce.zzb, zzcd.zzV, exc.getMessage(), null, 8, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final int zzj() {
        return 33;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final int zzk() {
        return 32;
    }

    public final zzdj zzn() {
        return this.zzf;
    }

    public final zzld zzr() {
        return this.zzh;
    }

    public final Object zzv(InterfaceC8486c interfaceC8486c) {
        return AbstractC2003i.m7749g(zzD().zzb().getCoroutineContext(), new zzma((zzmb) this.zzi.getValue(), zzC(), null), interfaceC8486c);
    }

    public final Object zzw(InterfaceC8486c interfaceC8486c) {
        Object objM7749g = AbstractC2003i.m7749g(zzD().zzb().getCoroutineContext(), new zzlf(this, null), interfaceC8486c);
        return objM7749g == AbstractC8638b.m37196e() ? objM7749g : Unit.f30640a;
    }

    public final InterfaceC2033x zzz() {
        InterfaceC2033x interfaceC2033x = this.zza;
        if (interfaceC2033x != null) {
            return interfaceC2033x;
        }
        return null;
    }
}
