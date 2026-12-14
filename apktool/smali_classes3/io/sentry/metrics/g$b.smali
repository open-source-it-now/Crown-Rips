.class Lio/sentry/metrics/g$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/metrics/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Lio/sentry/metrics/g;


# direct methods
.method private constructor <init>(Lio/sentry/metrics/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/metrics/g$b;->a:Lio/sentry/metrics/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lio/sentry/metrics/g;Lio/sentry/metrics/g$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lio/sentry/metrics/g$b;-><init>(Lio/sentry/metrics/g;)V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/metrics/g$b;->a:Lio/sentry/metrics/g;

    .line 2
    .line 3
    invoke-static {p0}, Lio/sentry/metrics/g;->e(Lio/sentry/metrics/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
