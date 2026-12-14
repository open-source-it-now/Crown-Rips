.class public final synthetic Lio/sentry/android/replay/screenshot/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/view/PixelCopy$OnPixelCopyFinishedListener;


# instance fields
.field public final synthetic a:Lio/sentry/android/replay/screenshot/d;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/screenshot/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/replay/screenshot/c;->a:Lio/sentry/android/replay/screenshot/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onPixelCopyFinished(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/replay/screenshot/c;->a:Lio/sentry/android/replay/screenshot/d;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lio/sentry/android/replay/screenshot/d;->e(Lio/sentry/android/replay/screenshot/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
