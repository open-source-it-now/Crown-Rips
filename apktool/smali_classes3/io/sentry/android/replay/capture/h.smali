.class public interface abstract Lio/sentry/android/replay/capture/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/android/replay/capture/h$a;,
        Lio/sentry/android/replay/capture/h$b;,
        Lio/sentry/android/replay/capture/h$c;
    }
.end annotation


# static fields
.field public static final a:Lio/sentry/android/replay/capture/h$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/android/replay/capture/h$a;->a:Lio/sentry/android/replay/capture/h$a;

    .line 2
    .line 3
    sput-object v0, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/android/replay/capture/h$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract a()Lio/sentry/protocol/x;
.end method

.method public abstract b()Lio/sentry/android/replay/capture/h;
.end method

.method public abstract c(Landroid/view/MotionEvent;)V
.end method

.method public abstract d(ILio/sentry/protocol/x;Lio/sentry/x3$b;)V
.end method

.method public abstract e(Ljava/util/Date;)V
.end method

.method public abstract f(I)V
.end method

.method public abstract g()I
.end method

.method public abstract h(ZLkotlin/jvm/functions/Function1;)V
.end method

.method public abstract i(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;)V
.end method

.method public abstract k(Lio/sentry/android/replay/s;)V
.end method

.method public abstract pause()V
.end method

.method public abstract resume()V
.end method

.method public abstract stop()V
.end method
