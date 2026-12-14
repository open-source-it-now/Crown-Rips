.class public final LY2/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY2/b$a;,
        LY2/b$b;,
        LY2/b$c;
    }
.end annotation


# static fields
.field public static final a:LY2/b;

.field public static final b:LY2/b$a;

.field private static c:LY2/b$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY2/b;

    .line 2
    .line 3
    invoke-direct {v0}, LY2/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY2/b;->a:LY2/b;

    .line 7
    .line 8
    new-instance v0, LY2/b$b;

    .line 9
    .line 10
    invoke-direct {v0}, LY2/b$b;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LY2/b;->b:LY2/b$a;

    .line 14
    .line 15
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

.method public static final a(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LY2/b;->a:LY2/b;

    .line 7
    .line 8
    invoke-direct {v0}, LY2/b;->c()LY2/b$c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p0}, LY2/b$c;->a(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final b()V
    .locals 1

    .line 1
    sget-object v0, LY2/b;->a:LY2/b;

    .line 2
    .line 3
    invoke-direct {v0}, LY2/b;->c()LY2/b$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LY2/b$c;->b()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final c()LY2/b$c;
    .locals 1

    .line 1
    sget-object p0, LY2/b;->c:LY2/b$c;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-class p0, LY2/b;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    new-instance v0, LY2/a;

    .line 9
    .line 10
    invoke-direct {v0}, LY2/a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LY2/b;->c:LY2/b$c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-object v0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    monitor-exit p0

    .line 19
    throw v0

    .line 20
    :cond_0
    return-object p0
.end method

.method public static final d()Z
    .locals 1

    .line 1
    sget-object v0, LY2/b;->a:LY2/b;

    .line 2
    .line 3
    invoke-direct {v0}, LY2/b;->c()LY2/b$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LY2/b$c;->isTracing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method
