.class final Lio/sentry/android/replay/i$d;
.super Lkotlin/jvm/internal/o;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/sentry/android/replay/i;-><init>(Lio/sentry/w3;Lio/sentry/protocol/x;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lio/sentry/android/replay/i;


# direct methods
.method constructor <init>(Lio/sentry/android/replay/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/android/replay/i$d;->a:Lio/sentry/android/replay/i;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/o;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Ljava/io/File;
    .locals 2

    .line 1
    sget-object v0, Lio/sentry/android/replay/i;->r:Lio/sentry/android/replay/i$a;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/replay/i$d;->a:Lio/sentry/android/replay/i;

    .line 4
    .line 5
    invoke-static {v1}, Lio/sentry/android/replay/i;->g(Lio/sentry/android/replay/i;)Lio/sentry/w3;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, Lio/sentry/android/replay/i$d;->a:Lio/sentry/android/replay/i;

    .line 10
    .line 11
    invoke-static {p0}, Lio/sentry/android/replay/i;->h(Lio/sentry/android/replay/i;)Lio/sentry/protocol/x;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, v1, p0}, Lio/sentry/android/replay/i$a;->d(Lio/sentry/w3;Lio/sentry/protocol/x;)Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/replay/i$d;->a()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
