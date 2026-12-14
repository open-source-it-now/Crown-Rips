.class public final Lcom/facebook/k$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/k$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lcom/facebook/k$a;Lcom/facebook/a;Lcom/facebook/Q$b;)Lcom/facebook/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/facebook/k$a;->c(Lcom/facebook/a;Lcom/facebook/Q$b;)Lcom/facebook/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lcom/facebook/k$a;Lcom/facebook/a;Lcom/facebook/Q$b;)Lcom/facebook/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/facebook/k$a;->d(Lcom/facebook/a;Lcom/facebook/Q$b;)Lcom/facebook/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final c(Lcom/facebook/a;Lcom/facebook/Q$b;)Lcom/facebook/Q;
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/k$a;->f(Lcom/facebook/a;)Lcom/facebook/k$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "grant_type"

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/facebook/k$e;->a()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "client_id"

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/facebook/a;->c()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "fields"

    .line 29
    .line 30
    const-string v2, "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain"

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sget-object v1, Lcom/facebook/Q;->n:Lcom/facebook/Q$c;

    .line 36
    .line 37
    invoke-interface {p0}, Lcom/facebook/k$e;->b()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v1, p1, p0, p2}, Lcom/facebook/Q$c;->x(Lcom/facebook/a;Ljava/lang/String;Lcom/facebook/Q$b;)Lcom/facebook/Q;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0, v0}, Lcom/facebook/Q;->J(Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    sget-object p1, Lcom/facebook/X;->a:Lcom/facebook/X;

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lcom/facebook/Q;->I(Lcom/facebook/X;)V

    .line 51
    .line 52
    .line 53
    return-object p0
.end method

.method private final d(Lcom/facebook/a;Lcom/facebook/Q$b;)Lcom/facebook/Q;
    .locals 2

    .line 1
    new-instance p0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "fields"

    .line 7
    .line 8
    const-string v1, "permission,status"

    .line 9
    .line 10
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/facebook/Q;->n:Lcom/facebook/Q$c;

    .line 14
    .line 15
    const-string v1, "me/permissions"

    .line 16
    .line 17
    invoke-virtual {v0, p1, v1, p2}, Lcom/facebook/Q$c;->x(Lcom/facebook/a;Ljava/lang/String;Lcom/facebook/Q$b;)Lcom/facebook/Q;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p0}, Lcom/facebook/Q;->J(Landroid/os/Bundle;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lcom/facebook/X;->a:Lcom/facebook/X;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Lcom/facebook/Q;->I(Lcom/facebook/X;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method

.method private final f(Lcom/facebook/a;)Lcom/facebook/k$e;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/facebook/a;->i()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const-string p0, "facebook"

    .line 8
    .line 9
    :cond_0
    const-string p1, "instagram"

    .line 10
    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    new-instance p0, Lcom/facebook/k$c;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/facebook/k$c;-><init>()V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance p0, Lcom/facebook/k$b;

    .line 24
    .line 25
    invoke-direct {p0}, Lcom/facebook/k$b;-><init>()V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method


# virtual methods
.method public final e()Lcom/facebook/k;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/k;->i()Lcom/facebook/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    invoke-static {}, Lcom/facebook/k;->i()Lcom/facebook/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/facebook/M;->m()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Ll0/a;->b(Landroid/content/Context;)Ll0/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "getInstance(applicationContext)"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lcom/facebook/b;

    .line 28
    .line 29
    invoke-direct {v1}, Lcom/facebook/b;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v2, Lcom/facebook/k;

    .line 33
    .line 34
    invoke-direct {v2, v0, v1}, Lcom/facebook/k;-><init>(Ll0/a;Lcom/facebook/b;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v2}, Lcom/facebook/k;->j(Lcom/facebook/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    move-object v0, v2

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    monitor-exit p0

    .line 45
    return-object v0

    .line 46
    :goto_1
    monitor-exit p0

    .line 47
    throw v0

    .line 48
    :cond_1
    return-object v0
.end method
