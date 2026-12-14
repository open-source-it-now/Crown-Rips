.class public final LL6/n$t;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lx8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL6/n;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field a:I

.field synthetic b:Ljava/lang/Object;

.field final synthetic c:LL6/n;


# direct methods
.method public constructor <init>(Lo8/c;LL6/n;)V
    .locals 0

    .line 1
    iput-object p2, p0, LL6/n$t;->c:LL6/n;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LP9/O;[Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p1, LL6/n$t;

    .line 2
    .line 3
    iget-object p0, p0, LL6/n$t;->c:LL6/n;

    .line 4
    .line 5
    invoke-direct {p1, p3, p0}, LL6/n$t;-><init>(Lo8/c;LL6/n;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, LL6/n$t;->b:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LL6/n$t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LL6/n$t;->a:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LL6/n$t;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    aget-object v1, p1, v1

    .line 33
    .line 34
    aget-object v3, p1, v2

    .line 35
    .line 36
    const/4 v4, 0x2

    .line 37
    aget-object v4, p1, v4

    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    aget-object p1, p1, v5

    .line 41
    .line 42
    move-object v8, p1

    .line 43
    check-cast v8, Ljava/lang/String;

    .line 44
    .line 45
    move-object v7, v4

    .line 46
    check-cast v7, Lexpo/modules/filesystem/DownloadOptions;

    .line 47
    .line 48
    move-object v6, v3

    .line 49
    check-cast v6, Lexpo/modules/filesystem/FileSystemPath;

    .line 50
    .line 51
    move-object v5, v1

    .line 52
    check-cast v5, Ljava/net/URI;

    .line 53
    .line 54
    iget-object p1, p0, LL6/n$t;->c:LL6/n;

    .line 55
    .line 56
    invoke-static {p1}, LL6/n;->n(LL6/n;)LL6/e;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    new-instance v10, LL6/n$e;

    .line 61
    .line 62
    iget-object p1, p0, LL6/n$t;->c:LL6/n;

    .line 63
    .line 64
    invoke-direct {v10, p1}, LL6/n$e;-><init>(LL6/n;)V

    .line 65
    .line 66
    .line 67
    iput v2, p0, LL6/n$t;->a:I

    .line 68
    .line 69
    move-object v11, p0

    .line 70
    invoke-static/range {v5 .. v11}, LL6/k;->b(Ljava/net/URI;Lexpo/modules/filesystem/FileSystemPath;Lexpo/modules/filesystem/DownloadOptions;Ljava/lang/String;LL6/e;Lx8/n;Lo8/c;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-ne p0, v0, :cond_2

    .line 75
    .line 76
    return-object v0

    .line 77
    :cond_2
    return-object p0
.end method

.method public bridge synthetic k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP9/O;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, Lo8/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LL6/n$t;->a(LP9/O;[Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
