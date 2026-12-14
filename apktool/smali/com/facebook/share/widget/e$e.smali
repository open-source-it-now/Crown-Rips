.class final Lcom/facebook/share/widget/e$e;
.super Le3/k$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/share/widget/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "e"
.end annotation


# instance fields
.field private c:Ljava/lang/Object;

.field final synthetic d:Lcom/facebook/share/widget/e;


# direct methods
.method public constructor <init>(Lcom/facebook/share/widget/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/share/widget/e$e;->d:Lcom/facebook/share/widget/e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Le3/k$b;-><init>(Le3/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/facebook/share/widget/e$d;->b:Lcom/facebook/share/widget/e$d;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/facebook/share/widget/e$e;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Z)Z
    .locals 0

    .line 1
    check-cast p1, Ls4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/facebook/share/widget/e$e;->d(Ls4/e;Z)Z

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
    invoke-virtual {p0, p1}, Lcom/facebook/share/widget/e$e;->e(Ls4/e;)Le3/a;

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
    iget-object p0, p0, Lcom/facebook/share/widget/e$e;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Ls4/e;Z)Z
    .locals 2

    .line 1
    const-string p0, "content"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p0, p1, Ls4/d;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-nez p0, :cond_6

    .line 10
    .line 11
    instance-of p0, p1, Ls4/l;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    goto :goto_3

    .line 16
    :cond_0
    const/4 p0, 0x1

    .line 17
    if-nez p2, :cond_4

    .line 18
    .line 19
    invoke-virtual {p1}, Ls4/e;->f()Ls4/f;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    sget-object p2, Lr4/i;->f:Lr4/i;

    .line 26
    .line 27
    invoke-static {p2}, Le3/j;->b(Le3/h;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move p2, p0

    .line 33
    :goto_0
    instance-of v1, p1, Ls4/g;

    .line 34
    .line 35
    if-eqz v1, :cond_5

    .line 36
    .line 37
    move-object v1, p1

    .line 38
    check-cast v1, Ls4/g;

    .line 39
    .line 40
    invoke-virtual {v1}, Ls4/g;->h()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_5

    .line 45
    .line 46
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    if-eqz p2, :cond_3

    .line 54
    .line 55
    sget-object p2, Lr4/i;->i:Lr4/i;

    .line 56
    .line 57
    invoke-static {p2}, Le3/j;->b(Le3/h;)Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-eqz p2, :cond_3

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move p2, v0

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    :goto_1
    move p2, p0

    .line 67
    :cond_5
    :goto_2
    if-eqz p2, :cond_6

    .line 68
    .line 69
    sget-object p2, Lcom/facebook/share/widget/e;->k:Lcom/facebook/share/widget/e$b;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {p2, p1}, Lcom/facebook/share/widget/e$b;->a(Lcom/facebook/share/widget/e$b;Ljava/lang/Class;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_6

    .line 80
    .line 81
    return p0

    .line 82
    :cond_6
    :goto_3
    return v0
.end method

.method public e(Ls4/e;)Le3/a;
    .locals 3

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/share/widget/e$e;->d:Lcom/facebook/share/widget/e;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/facebook/share/widget/e;->o(Lcom/facebook/share/widget/e;)Landroid/app/Activity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lcom/facebook/share/widget/e$d;->b:Lcom/facebook/share/widget/e$d;

    .line 13
    .line 14
    invoke-static {v0, v1, p1, v2}, Lcom/facebook/share/widget/e;->p(Lcom/facebook/share/widget/e;Landroid/content/Context;Ls4/e;Lcom/facebook/share/widget/e$d;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, Lr4/h;->n(Ls4/e;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/facebook/share/widget/e$e;->d:Lcom/facebook/share/widget/e;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/facebook/share/widget/e;->e()Le3/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object p0, p0, Lcom/facebook/share/widget/e$e;->d:Lcom/facebook/share/widget/e;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/facebook/share/widget/e;->r()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    sget-object v1, Lcom/facebook/share/widget/e;->k:Lcom/facebook/share/widget/e$b;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v1, v2}, Lcom/facebook/share/widget/e$b;->c(Lcom/facebook/share/widget/e$b;Ljava/lang/Class;)Le3/h;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-nez v1, :cond_0

    .line 43
    .line 44
    const/4 p0, 0x0

    .line 45
    return-object p0

    .line 46
    :cond_0
    new-instance v2, Lcom/facebook/share/widget/e$e$a;

    .line 47
    .line 48
    invoke-direct {v2, v0, p1, p0}, Lcom/facebook/share/widget/e$e$a;-><init>(Le3/a;Ls4/e;Z)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0, v2, v1}, Le3/j;->k(Le3/a;Le3/j$a;Le3/h;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method
