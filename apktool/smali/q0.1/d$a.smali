.class public final Lq0/d$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lu0/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Lq0/c;


# direct methods
.method public constructor <init>(Lq0/c;)V
    .locals 1

    .line 1
    const-string v0, "autoCloser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lq0/d$a;->a:Lq0/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public D()V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/c;->j()Lu0/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-interface {v0}, Lu0/g;->D()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 13
    .line 14
    invoke-virtual {p0}, Lq0/c;->e()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public F0(Ljava/lang/String;)Landroid/database/Cursor;
    .locals 1

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lq0/d$a;->a:Lq0/c;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/c;->j()Lu0/g;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lu0/g;->F0(Ljava/lang/String;)Landroid/database/Cursor;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    new-instance v0, Lq0/d$c;

    .line 17
    .line 18
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 19
    .line 20
    invoke-direct {v0, p1, p0}, Lq0/d$c;-><init>(Landroid/database/Cursor;Lq0/c;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 26
    .line 27
    invoke-virtual {p0}, Lq0/c;->e()V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public H()Ljava/util/List;
    .locals 1

    .line 1
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    sget-object v0, Lq0/d$a$a;->a:Lq0/d$a$a;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lq0/c;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/util/List;

    .line 10
    .line 11
    return-object p0
.end method

.method public J0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/c;->h()Lu0/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Lq0/d$a;->a:Lq0/c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lq0/c;->h()Lu0/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0}, Lu0/g;->J0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 22
    .line 23
    invoke-virtual {p0}, Lq0/c;->e()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 29
    .line 30
    invoke-virtual {p0}, Lq0/c;->e()V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v0, "End transaction called but delegateDb is null"

    .line 37
    .line 38
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0
.end method

.method public L(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 7
    .line 8
    new-instance v0, Lq0/d$a$b;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lq0/d$a$b;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lq0/c;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public S(Ljava/lang/String;)Lu0/k;
    .locals 1

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lq0/d$b;

    .line 7
    .line 8
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 9
    .line 10
    invoke-direct {v0, p1, p0}, Lq0/d$b;-><init>(Ljava/lang/String;Lq0/c;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public V0(Lu0/j;)Landroid/database/Cursor;
    .locals 1

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lq0/d$a;->a:Lq0/c;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/c;->j()Lu0/g;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lu0/g;->V0(Lu0/j;)Landroid/database/Cursor;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    new-instance v0, Lq0/d$c;

    .line 17
    .line 18
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 19
    .line 20
    invoke-direct {v0, p1, p0}, Lq0/d$c;-><init>(Landroid/database/Cursor;Lq0/c;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 26
    .line 27
    invoke-virtual {p0}, Lq0/c;->e()V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public final c()V
    .locals 1

    .line 1
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    sget-object v0, Lq0/d$a$g;->a:Lq0/d$a$g;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lq0/c;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lq0/c;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e0(Lu0/j;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 1

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lq0/d$a;->a:Lq0/c;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/c;->j()Lu0/g;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Lu0/g;->e0(Lu0/j;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    new-instance p2, Lq0/d$c;

    .line 17
    .line 18
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 19
    .line 20
    invoke-direct {p2, p1, p0}, Lq0/d$c;-><init>(Landroid/database/Cursor;Lq0/c;)V

    .line 21
    .line 22
    .line 23
    return-object p2

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 26
    .line 27
    invoke-virtual {p0}, Lq0/c;->e()V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public isOpen()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lq0/c;->h()Lu0/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-interface {p0}, Lu0/g;->isOpen()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public j1()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/c;->h()Lu0/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 12
    .line 13
    sget-object v0, Lq0/d$a$d;->a:Lq0/d$a$d;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lq0/c;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public r1()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    sget-object v0, Lq0/d$a$e;->a:Lq0/d$a$e;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lq0/c;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public s0()V
    .locals 1

    .line 1
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lq0/c;->h()Lu0/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, Lu0/g;->s0()V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    if-eqz p0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "setTransactionSuccessful called but delegateDb is null"

    .line 22
    .line 23
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    sget-object v0, Lq0/d$a$f;->a:Lq0/d$a$f;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lq0/c;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/String;

    .line 10
    .line 11
    return-object p0
.end method

.method public t0(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bindArgs"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 12
    .line 13
    new-instance v0, Lq0/d$a$c;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, Lq0/d$a$c;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lq0/c;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public u0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/d$a;->a:Lq0/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/c;->j()Lu0/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-interface {v0}, Lu0/g;->u0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    iget-object p0, p0, Lq0/d$a;->a:Lq0/c;

    .line 13
    .line 14
    invoke-virtual {p0}, Lq0/c;->e()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method
