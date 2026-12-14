.class final Lcom/facebook/share/widget/e$a;
.super Le3/k$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/share/widget/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private c:Ljava/lang/Object;

.field final synthetic d:Lcom/facebook/share/widget/e;


# direct methods
.method public constructor <init>(Lcom/facebook/share/widget/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/share/widget/e$a;->d:Lcom/facebook/share/widget/e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Le3/k$b;-><init>(Le3/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/facebook/share/widget/e$d;->b:Lcom/facebook/share/widget/e$d;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/facebook/share/widget/e$a;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/facebook/share/widget/e$a;->d(Ls4/e;Z)Z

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
    invoke-virtual {p0, p1}, Lcom/facebook/share/widget/e$a;->e(Ls4/e;)Le3/a;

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
    iget-object p0, p0, Lcom/facebook/share/widget/e$a;->c:Ljava/lang/Object;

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
    instance-of p0, p1, Ls4/d;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    sget-object p0, Lcom/facebook/share/widget/e;->k:Lcom/facebook/share/widget/e$b;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p0, p1}, Lcom/facebook/share/widget/e$b;->a(Lcom/facebook/share/widget/e$b;Ljava/lang/Class;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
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
    invoke-static {p1}, Lr4/h;->n(Ls4/e;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/facebook/share/widget/e$a;->d:Lcom/facebook/share/widget/e;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/facebook/share/widget/e;->e()Le3/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object p0, p0, Lcom/facebook/share/widget/e$a;->d:Lcom/facebook/share/widget/e;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/facebook/share/widget/e;->r()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    sget-object v1, Lcom/facebook/share/widget/e;->k:Lcom/facebook/share/widget/e$b;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v1, v2}, Lcom/facebook/share/widget/e$b;->c(Lcom/facebook/share/widget/e$b;Ljava/lang/Class;)Le3/h;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    return-object p0

    .line 35
    :cond_0
    new-instance v2, Lcom/facebook/share/widget/e$a$a;

    .line 36
    .line 37
    invoke-direct {v2, v0, p1, p0}, Lcom/facebook/share/widget/e$a$a;-><init>(Le3/a;Ls4/e;Z)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0, v2, v1}, Le3/j;->k(Le3/a;Le3/j$a;Le3/h;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method
