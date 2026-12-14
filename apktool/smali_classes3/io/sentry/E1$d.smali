.class final Lio/sentry/E1$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/E1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "d"
.end annotation


# instance fields
.field private final a:Lio/sentry/L3;

.field private final b:Lio/sentry/L3;


# direct methods
.method public constructor <init>(Lio/sentry/L3;Lio/sentry/L3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/E1$d;->b:Lio/sentry/L3;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/E1$d;->a:Lio/sentry/L3;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Lio/sentry/L3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1$d;->b:Lio/sentry/L3;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Lio/sentry/L3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1$d;->a:Lio/sentry/L3;

    .line 2
    .line 3
    return-object p0
.end method
