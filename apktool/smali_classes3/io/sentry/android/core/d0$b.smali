.class public final Lio/sentry/android/core/d0$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/android/core/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Lio/sentry/V2;

.field private final b:Lio/sentry/H;

.field private final c:Lio/sentry/hints/d;


# direct methods
.method constructor <init>(Lio/sentry/V2;Lio/sentry/H;Lio/sentry/hints/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/d0$b;->a:Lio/sentry/V2;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/d0$b;->b:Lio/sentry/H;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/android/core/d0$b;->c:Lio/sentry/hints/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Lio/sentry/V2;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/d0$b;->a:Lio/sentry/V2;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Lio/sentry/hints/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/d0$b;->c:Lio/sentry/hints/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Lio/sentry/H;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/d0$b;->b:Lio/sentry/H;

    .line 2
    .line 3
    return-object p0
.end method
