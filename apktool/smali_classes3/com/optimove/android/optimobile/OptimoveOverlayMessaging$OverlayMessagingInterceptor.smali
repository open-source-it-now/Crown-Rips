.class public interface abstract Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OverlayMessagingInterceptor"
.end annotation


# virtual methods
.method public getTimeoutMs()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x1388

    .line 2
    .line 3
    return-wide v0
.end method

.method public abstract onMessageLoaded(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptorCallback;)V
.end method
