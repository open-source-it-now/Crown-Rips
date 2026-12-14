.class final Lcom/facebook/share/widget/e$g;
.super Le3/k$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/share/widget/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "g"
.end annotation


# instance fields
.field private c:Ljava/lang/Object;

.field final synthetic d:Lcom/facebook/share/widget/e;


# direct methods
.method public constructor <init>(Lcom/facebook/share/widget/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/share/widget/e$g;->d:Lcom/facebook/share/widget/e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Le3/k$b;-><init>(Le3/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/facebook/share/widget/e$d;->c:Lcom/facebook/share/widget/e$d;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/facebook/share/widget/e$g;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method

.method private final e(Ls4/k;Ljava/util/UUID;)Ls4/k;
    .locals 7

    .line 1
    new-instance p0, Ls4/k$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ls4/k$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Ls4/k$a;->r(Ls4/k;)Ls4/k$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ls4/k;->h()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    :goto_0
    if-ge v3, v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Ls4/k;->h()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ls4/j;

    .line 40
    .line 41
    invoke-virtual {v4}, Ls4/j;->c()Landroid/graphics/Bitmap;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    invoke-static {p2, v5}, Le3/K;->d(Ljava/util/UUID;Landroid/graphics/Bitmap;)Le3/K$a;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    new-instance v6, Ls4/j$a;

    .line 52
    .line 53
    invoke-direct {v6}, Ls4/j$a;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6, v4}, Ls4/j$a;->i(Ls4/j;)Ls4/j$a;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v5}, Le3/K$a;->b()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v4, v6}, Ls4/j$a;->m(Landroid/net/Uri;)Ls4/j$a;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    const/4 v6, 0x0

    .line 73
    invoke-virtual {v4, v6}, Ls4/j$a;->k(Landroid/graphics/Bitmap;)Ls4/j$a;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Ls4/j$a;->d()Ls4/j;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    :cond_0
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    add-int/lit8 v3, v3, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    invoke-virtual {p0, v0}, Ls4/k$a;->s(Ljava/util/List;)Ls4/k$a;

    .line 91
    .line 92
    .line 93
    invoke-static {v1}, Le3/K;->a(Ljava/util/Collection;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Ls4/k$a;->p()Ls4/k;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0
.end method

.method private final g(Ls4/e;)Ljava/lang/String;
    .locals 0

    .line 1
    instance-of p0, p1, Ls4/g;

    .line 2
    .line 3
    if-nez p0, :cond_1

    .line 4
    .line 5
    instance-of p0, p1, Ls4/k;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_1
    :goto_0
    const-string p0, "share"

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Z)Z
    .locals 0

    .line 1
    check-cast p1, Ls4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/facebook/share/widget/e$g;->d(Ls4/e;Z)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Le3/a;
    .locals 0

    .line 1
    check-cast p1, Ls4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/share/widget/e$g;->f(Ls4/e;)Le3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public c()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/share/widget/e$g;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Ls4/e;Z)Z
    .locals 0

    .line 1
    const-string p0, "content"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/facebook/share/widget/e;->k:Lcom/facebook/share/widget/e$b;

    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/facebook/share/widget/e$b;->b(Lcom/facebook/share/widget/e$b;Ls4/e;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public f(Ls4/e;)Le3/a;
    .locals 3

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/share/widget/e$g;->d:Lcom/facebook/share/widget/e;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/facebook/share/widget/e;->o(Lcom/facebook/share/widget/e;)Landroid/app/Activity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lcom/facebook/share/widget/e$d;->c:Lcom/facebook/share/widget/e$d;

    .line 13
    .line 14
    invoke-static {v0, v1, p1, v2}, Lcom/facebook/share/widget/e;->p(Lcom/facebook/share/widget/e;Landroid/content/Context;Ls4/e;Lcom/facebook/share/widget/e$d;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/facebook/share/widget/e$g;->d:Lcom/facebook/share/widget/e;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/facebook/share/widget/e;->e()Le3/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1}, Lr4/h;->p(Ls4/e;)V

    .line 24
    .line 25
    .line 26
    instance-of v1, p1, Ls4/g;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    move-object v1, p1

    .line 31
    check-cast v1, Ls4/g;

    .line 32
    .line 33
    invoke-static {v1}, Lr4/o;->b(Ls4/g;)Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    instance-of v1, p1, Ls4/k;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    move-object v1, p1

    .line 43
    check-cast v1, Ls4/k;

    .line 44
    .line 45
    invoke-virtual {v0}, Le3/a;->c()Ljava/util/UUID;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-direct {p0, v1, v2}, Lcom/facebook/share/widget/e$g;->e(Ls4/k;Ljava/util/UUID;)Ls4/k;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Lr4/o;->c(Ls4/k;)Landroid/os/Bundle;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :goto_0
    invoke-direct {p0, p1}, Lcom/facebook/share/widget/e$g;->g(Ls4/e;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {v0, p0, v1}, Le3/j;->m(Le3/a;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 62
    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_1
    const/4 p0, 0x0

    .line 66
    return-object p0
.end method
