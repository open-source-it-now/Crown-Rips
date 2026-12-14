.class public final LY7/h$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS7/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY7/h;->A()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LY7/h;


# direct methods
.method constructor <init>(LY7/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/h$b;->a:LY7/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    const-string p0, "exception"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public b(LU7/b$a;)V
    .locals 1

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LY7/h$b;->a:LY7/h;

    .line 7
    .line 8
    invoke-static {p0}, LY7/h;->c(LY7/h;)LY7/h$a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p0, v0, p1}, LY7/h$a;->a(ZLU7/b$a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public c()V
    .locals 11

    .line 1
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 2
    .line 3
    invoke-static {v0}, LY7/h;->h(LY7/h;)LV7/p;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV7/p;->j()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 15
    .line 16
    sget-object v1, LS7/d$a;->b:LS7/d$a;

    .line 17
    .line 18
    invoke-static {v0, v1}, LY7/h;->t(LY7/h;LS7/d$a;)V

    .line 19
    .line 20
    .line 21
    new-instance v2, LV7/u;

    .line 22
    .line 23
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 24
    .line 25
    invoke-static {v0}, LY7/h;->d(LY7/h;)Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 30
    .line 31
    invoke-static {v0}, LY7/h;->n(LY7/h;)Lexpo/modules/updates/d;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 36
    .line 37
    invoke-static {v0}, LY7/h;->i(LY7/h;)LW7/g;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 42
    .line 43
    invoke-static {v0}, LY7/h;->e(LY7/h;)LO7/c;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 52
    .line 53
    invoke-static {v0}, LY7/h;->g(LY7/h;)LV7/h;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 58
    .line 59
    invoke-static {v0}, LY7/h;->o(LY7/h;)Ljava/io/File;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 64
    .line 65
    invoke-virtual {v0}, LY7/h;->x()LQ7/d;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 70
    .line 71
    invoke-static {v0}, LY7/h;->k(LY7/h;)LP9/O;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    invoke-direct/range {v2 .. v10}, LV7/u;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;LV7/h;Ljava/io/File;LQ7/d;LP9/O;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 79
    .line 80
    invoke-static {v0}, LY7/h;->k(LY7/h;)LP9/O;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    new-instance v6, LY7/h$b$a;

    .line 85
    .line 86
    iget-object p0, p0, LY7/h$b;->a:LY7/h;

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    invoke-direct {v6, v2, p0, v0}, LY7/h$b$a;-><init>(LV7/u;LY7/h;Lo8/c;)V

    .line 90
    .line 91
    .line 92
    const/4 v7, 0x3

    .line 93
    const/4 v8, 0x0

    .line 94
    const/4 v4, 0x0

    .line 95
    const/4 v5, 0x0

    .line 96
    invoke-static/range {v3 .. v8}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public d()V
    .locals 7

    .line 1
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 2
    .line 3
    invoke-virtual {v0}, LY7/h;->v()Ljava/lang/Exception;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 11
    .line 12
    invoke-static {v0}, LY7/h;->k(LY7/h;)LP9/O;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v4, LY7/h$b$c;

    .line 17
    .line 18
    iget-object p0, p0, LY7/h$b;->a:LY7/h;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-direct {v4, p0, v0}, LY7/h$b$c;-><init>(LY7/h;Lo8/c;)V

    .line 22
    .line 23
    .line 24
    const/4 v5, 0x3

    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-static/range {v1 .. v6}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public e()I
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h$b;->a:LY7/h;

    .line 2
    .line 3
    invoke-virtual {p0}, LY7/h;->x()LQ7/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LQ7/d;->n()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public f()V
    .locals 7

    .line 1
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 2
    .line 3
    invoke-virtual {v0}, LY7/h;->v()Ljava/lang/Exception;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, LY7/h$b;->a:LY7/h;

    .line 11
    .line 12
    invoke-static {v0}, LY7/h;->k(LY7/h;)LP9/O;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v4, LY7/h$b$b;

    .line 17
    .line 18
    iget-object p0, p0, LY7/h$b;->a:LY7/h;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-direct {v4, p0, v0}, LY7/h$b$b;-><init>(LY7/h;Lo8/c;)V

    .line 22
    .line 23
    .line 24
    const/4 v5, 0x3

    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-static/range {v1 .. v6}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public g()LS7/d$a;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h$b;->a:LY7/h;

    .line 2
    .line 3
    invoke-static {p0}, LY7/h;->l(LY7/h;)LS7/d$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public h()Lexpo/modules/updates/d$a;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h$b;->a:LY7/h;

    .line 2
    .line 3
    invoke-static {p0}, LY7/h;->n(LY7/h;)Lexpo/modules/updates/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lexpo/modules/updates/d;->e()Lexpo/modules/updates/d$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
