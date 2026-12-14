.class public final LL6/n$v;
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

.field final synthetic c:Lkotlin/jvm/internal/E;


# direct methods
.method public constructor <init>(Lo8/c;Lkotlin/jvm/internal/E;)V
    .locals 0

    .line 1
    iput-object p2, p0, LL6/n$v;->c:Lkotlin/jvm/internal/E;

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
    new-instance p1, LL6/n$v;

    .line 2
    .line 3
    iget-object p0, p0, LL6/n$v;->c:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    invoke-direct {p1, p3, p0}, LL6/n$v;-><init>(Lo8/c;Lkotlin/jvm/internal/E;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, LL6/n$v;->b:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LL6/n$v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LL6/n$v;->a:I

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
    goto :goto_1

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
    iget-object p1, p0, LL6/n$v;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    aget-object p1, p1, v1

    .line 33
    .line 34
    check-cast p1, Landroid/net/Uri;

    .line 35
    .line 36
    iget-object v3, p0, LL6/n$v;->c:Lkotlin/jvm/internal/E;

    .line 37
    .line 38
    iget-object v3, v3, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 39
    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    const-string v3, "filePickerLauncher"

    .line 43
    .line 44
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    check-cast v3, LX6/f;

    .line 50
    .line 51
    :goto_0
    new-instance v4, LL6/g;

    .line 52
    .line 53
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    sget-object v6, LL6/A;->b:LL6/A;

    .line 58
    .line 59
    invoke-direct {v4, p1, v5, v1, v6}, LL6/g;-><init>(Landroid/net/Uri;Ljava/util/List;ZLL6/A;)V

    .line 60
    .line 61
    .line 62
    iput v2, p0, LL6/n$v;->a:I

    .line 63
    .line 64
    invoke-virtual {v3, v4, p0}, LX6/f;->a(Ljava/io/Serializable;Lo8/c;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v0, :cond_3

    .line 69
    .line 70
    return-object v0

    .line 71
    :cond_3
    :goto_1
    check-cast p1, LL6/h;

    .line 72
    .line 73
    instance-of p0, p1, LL6/h$b;

    .line 74
    .line 75
    if-eqz p0, :cond_4

    .line 76
    .line 77
    check-cast p1, LL6/h$b;

    .line 78
    .line 79
    invoke-virtual {p1}, LL6/h$b;->a()Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    const-string p1, "null cannot be cast to non-null type expo.modules.filesystem.FileSystemDirectory"

    .line 88
    .line 89
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    check-cast p0, Lexpo/modules/filesystem/FileSystemDirectory;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_4
    instance-of p0, p1, LL6/h$a;

    .line 96
    .line 97
    if-eqz p0, :cond_5

    .line 98
    .line 99
    new-instance p0, LL6/z;

    .line 100
    .line 101
    invoke-direct {p0}, LL6/z;-><init>()V

    .line 102
    .line 103
    .line 104
    throw p0

    .line 105
    :cond_5
    new-instance p0, Ll8/k;

    .line 106
    .line 107
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 108
    .line 109
    .line 110
    throw p0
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
    invoke-virtual {p0, p1, p2, p3}, LL6/n$v;->a(LP9/O;[Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
