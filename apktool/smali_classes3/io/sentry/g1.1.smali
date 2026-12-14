.class public final Lio/sentry/g1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/k0;


# static fields
.field private static final a:Lio/sentry/g1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/g1;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/g1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/g1;->a:Lio/sentry/g1;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c()Lio/sentry/g1;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/g1;->a:Lio/sentry/g1;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Lio/sentry/j0;Ljava/util/List;Lio/sentry/w3;)Lio/sentry/v1;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public b(Lio/sentry/j0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public close()V
    .locals 0

    .line 1
    return-void
.end method

.method public isRunning()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public start()V
    .locals 0

    .line 1
    return-void
.end method
