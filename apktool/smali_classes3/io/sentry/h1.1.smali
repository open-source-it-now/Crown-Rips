.class public final Lio/sentry/h1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/l0;


# static fields
.field private static final a:Lio/sentry/h1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/h1;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/h1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/h1;->a:Lio/sentry/h1;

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

.method public static b()Lio/sentry/h1;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/h1;->a:Lio/sentry/h1;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Lio/sentry/w3;Lio/sentry/B1;)Lio/sentry/transport/p;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/transport/s;->c()Lio/sentry/transport/s;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
