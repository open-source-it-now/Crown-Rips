.class public LL0/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static e:LL0/g;


# instance fields
.field private a:LL0/a;

.field private b:LL0/b;

.field private c:LL0/e;

.field private d:LL0/f;


# direct methods
.method private constructor <init>(Landroid/content/Context;LP0/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    new-instance v0, LL0/a;

    .line 9
    .line 10
    invoke-direct {v0, p1, p2}, LL0/a;-><init>(Landroid/content/Context;LP0/a;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LL0/g;->a:LL0/a;

    .line 14
    .line 15
    new-instance v0, LL0/b;

    .line 16
    .line 17
    invoke-direct {v0, p1, p2}, LL0/b;-><init>(Landroid/content/Context;LP0/a;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LL0/g;->b:LL0/b;

    .line 21
    .line 22
    new-instance v0, LL0/e;

    .line 23
    .line 24
    invoke-direct {v0, p1, p2}, LL0/e;-><init>(Landroid/content/Context;LP0/a;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LL0/g;->c:LL0/e;

    .line 28
    .line 29
    new-instance v0, LL0/f;

    .line 30
    .line 31
    invoke-direct {v0, p1, p2}, LL0/f;-><init>(Landroid/content/Context;LP0/a;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, LL0/g;->d:LL0/f;

    .line 35
    .line 36
    return-void
.end method

.method public static declared-synchronized c(Landroid/content/Context;LP0/a;)LL0/g;
    .locals 2

    .line 1
    const-class v0, LL0/g;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LL0/g;->e:LL0/g;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, LL0/g;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LL0/g;-><init>(Landroid/content/Context;LP0/a;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, LL0/g;->e:LL0/g;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object p0, LL0/g;->e:LL0/g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object p0

    .line 22
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p0
.end method


# virtual methods
.method public a()LL0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LL0/g;->a:LL0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()LL0/b;
    .locals 0

    .line 1
    iget-object p0, p0, LL0/g;->b:LL0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()LL0/e;
    .locals 0

    .line 1
    iget-object p0, p0, LL0/g;->c:LL0/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()LL0/f;
    .locals 0

    .line 1
    iget-object p0, p0, LL0/g;->d:LL0/f;

    .line 2
    .line 3
    return-object p0
.end method
