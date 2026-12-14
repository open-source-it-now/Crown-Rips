.class final Lcom/facebook/share/widget/e$c;
.super Le3/k$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/share/widget/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field private c:Ljava/lang/Object;

.field final synthetic d:Lcom/facebook/share/widget/e;


# direct methods
.method public constructor <init>(Lcom/facebook/share/widget/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/share/widget/e$c;->d:Lcom/facebook/share/widget/e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Le3/k$b;-><init>(Le3/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/facebook/share/widget/e$d;->d:Lcom/facebook/share/widget/e$d;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/facebook/share/widget/e$c;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/facebook/share/widget/e$c;->d(Ls4/e;Z)Z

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
    invoke-virtual {p0, p1}, Lcom/facebook/share/widget/e$c;->e(Ls4/e;)Le3/a;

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
    iget-object p0, p0, Lcom/facebook/share/widget/e$c;->c:Ljava/lang/Object;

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
    instance-of p0, p1, Ls4/g;

    .line 7
    .line 8
    if-nez p0, :cond_1

    .line 9
    .line 10
    instance-of p0, p1, Lr4/j;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 18
    return p0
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
    iget-object v0, p0, Lcom/facebook/share/widget/e$c;->d:Lcom/facebook/share/widget/e;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/facebook/share/widget/e;->o(Lcom/facebook/share/widget/e;)Landroid/app/Activity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lcom/facebook/share/widget/e$d;->d:Lcom/facebook/share/widget/e$d;

    .line 13
    .line 14
    invoke-static {v0, v1, p1, v2}, Lcom/facebook/share/widget/e;->p(Lcom/facebook/share/widget/e;Landroid/content/Context;Ls4/e;Lcom/facebook/share/widget/e$d;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/facebook/share/widget/e$c;->d:Lcom/facebook/share/widget/e;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/facebook/share/widget/e;->e()Le3/a;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    instance-of v0, p1, Ls4/g;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-static {p1}, Lr4/h;->p(Ls4/e;)V

    .line 28
    .line 29
    .line 30
    check-cast p1, Ls4/g;

    .line 31
    .line 32
    invoke-static {p1}, Lr4/o;->f(Ls4/g;)Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    instance-of v0, p1, Lr4/j;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    check-cast p1, Lr4/j;

    .line 42
    .line 43
    invoke-static {p1}, Lr4/o;->e(Lr4/j;)Landroid/os/Bundle;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_0
    const-string v0, "feed"

    .line 48
    .line 49
    invoke-static {p0, v0, p1}, Le3/j;->m(Le3/a;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_1
    const/4 p0, 0x0

    .line 54
    return-object p0
.end method
