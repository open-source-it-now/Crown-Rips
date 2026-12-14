package com.google.android.recaptcha.internal;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1971W;
import p190P9.InterfaceC2001h0;
import p190P9.InterfaceC2027u;
import p190P9.InterfaceC2031w;
import p190P9.InterfaceC2033x;
import p286X9.InterfaceC2879a;
import p286X9.InterfaceC2881c;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzde implements InterfaceC1971W {
    private final /* synthetic */ InterfaceC2033x zza;

    zzde(InterfaceC2033x interfaceC2033x) {
        this.zza = interfaceC2033x;
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC2027u attachChild(InterfaceC2031w interfaceC2031w) {
        return this.zza.attachChild(interfaceC2031w);
    }

    @Override // p190P9.InterfaceC1971W
    public final Object await(InterfaceC8486c interfaceC8486c) {
        return this.zza.await(interfaceC8486c);
    }

    @Override // p190P9.InterfaceC1931B0
    public final /* synthetic */ void cancel() {
        this.zza.cancel();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return this.zza.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return this.zza.get(interfaceC7986b);
    }

    @Override // p190P9.InterfaceC1931B0
    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    @Override // p190P9.InterfaceC1931B0
    public final Sequence getChildren() {
        return this.zza.getChildren();
    }

    @Override // p190P9.InterfaceC1971W
    public final Object getCompleted() {
        return this.zza.getCompleted();
    }

    @Override // p190P9.InterfaceC1971W
    public final Throwable getCompletionExceptionOrNull() {
        return this.zza.getCompletionExceptionOrNull();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.InterfaceC7986b getKey() {
        return this.zza.getKey();
    }

    @Override // p190P9.InterfaceC1971W
    public final InterfaceC2881c getOnAwait() {
        return this.zza.getOnAwait();
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC2879a getOnJoin() {
        return this.zza.getOnJoin();
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC1931B0 getParent() {
        return this.zza.getParent();
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC2001h0 invokeOnCompletion(Function1 function1) {
        return this.zza.invokeOnCompletion(function1);
    }

    @Override // p190P9.InterfaceC1931B0
    public final boolean isActive() {
        return this.zza.isActive();
    }

    @Override // p190P9.InterfaceC1931B0
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // p190P9.InterfaceC1931B0
    public final boolean isCompleted() {
        return this.zza.isCompleted();
    }

    @Override // p190P9.InterfaceC1931B0
    public final Object join(InterfaceC8486c interfaceC8486c) {
        return this.zza.join(interfaceC8486c);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return this.zza.minusKey(interfaceC7986b);
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC1931B0 plus(InterfaceC1931B0 interfaceC1931B0) {
        return this.zza.plus(interfaceC1931B0);
    }

    @Override // p190P9.InterfaceC1931B0
    public final boolean start() {
        return this.zza.start();
    }

    @Override // p190P9.InterfaceC1931B0
    public final void cancel(CancellationException cancellationException) {
        this.zza.cancel(cancellationException);
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC2001h0 invokeOnCompletion(boolean z10, boolean z11, Function1 function1) {
        return this.zza.invokeOnCompletion(z10, z11, function1);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return this.zza.plus(coroutineContext);
    }

    @Override // p190P9.InterfaceC1931B0
    public final /* synthetic */ boolean cancel(Throwable th) {
        return this.zza.cancel(th);
    }
}
