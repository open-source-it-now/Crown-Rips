.class final Lio/sentry/android/replay/a$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/w3$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/android/replay/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field private final a:Lio/sentry/w3$a;

.field final synthetic b:Lio/sentry/android/replay/a;


# direct methods
.method public constructor <init>(Lio/sentry/android/replay/a;Lio/sentry/w3$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/android/replay/a$c;->b:Lio/sentry/android/replay/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/replay/a$c;->a:Lio/sentry/w3$a;

    .line 7
    .line 8
    return-void
.end method

.method private final b(Lio/sentry/e;Lio/sentry/H;)Lio/sentry/util/network/a;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lio/sentry/e;->s()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "http"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lio/sentry/e;->l()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_0
    const-string p0, "sentry:replayNetworkDetails"

    .line 26
    .line 27
    invoke-virtual {p2, p0}, Lio/sentry/H;->c(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-object v1
.end method


# virtual methods
.method public a(Lio/sentry/e;Lio/sentry/H;)Lio/sentry/e;
    .locals 1

    .line 1
    const-string v0, "breadcrumb"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "hint"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lio/sentry/android/replay/a$c;->a:Lio/sentry/w3$a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1, p2}, Lio/sentry/w3$a;->a(Lio/sentry/e;Lio/sentry/H;)Lio/sentry/e;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-direct {p0, p1, p2}, Lio/sentry/android/replay/a$c;->b(Lio/sentry/e;Lio/sentry/H;)Lio/sentry/util/network/a;

    .line 22
    .line 23
    .line 24
    :cond_1
    return-object p1
.end method
