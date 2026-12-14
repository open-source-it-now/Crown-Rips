.class public final Lio/sentry/w3$i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/w3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "i"
.end annotation


# instance fields
.field private a:Z

.field private b:Lio/sentry/metrics/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lio/sentry/w3$i;->a:Z

    .line 6
    .line 7
    new-instance v0, Lio/sentry/metrics/a;

    .line 8
    .line 9
    invoke-direct {v0}, Lio/sentry/metrics/a;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lio/sentry/w3$i;->b:Lio/sentry/metrics/d;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()Lio/sentry/metrics/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/w3$i;->b:Lio/sentry/metrics/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lio/sentry/w3$i;->a:Z

    .line 2
    .line 3
    return p0
.end method

.method public c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lio/sentry/w3$i;->a:Z

    .line 2
    .line 3
    return-void
.end method

.method public d(Lio/sentry/metrics/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/w3$i;->b:Lio/sentry/metrics/d;

    .line 2
    .line 3
    return-void
.end method
