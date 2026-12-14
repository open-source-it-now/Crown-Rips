.class interface abstract Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/AppStateWatcher;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x608
    name = "AppStateChangedListener"
.end annotation


# virtual methods
.method public abstract activityAvailable(Landroid/app/Activity;)V
.end method

.method public abstract activityUnavailable(Landroid/app/Activity;)V
.end method

.method public abstract appEnteredBackground()V
.end method

.method public abstract appEnteredForeground()V
.end method
