.class Ly2/a$d;
.super Le3/k$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "d"
.end annotation


# instance fields
.field final synthetic c:Ly2/a;


# direct methods
.method private constructor <init>(Ly2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly2/a$d;->c:Ly2/a;

    invoke-direct {p0, p1}, Le3/k$b;-><init>(Le3/k;)V

    return-void
.end method

.method synthetic constructor <init>(Ly2/a;Ly2/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ly2/a$d;-><init>(Ly2/a;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Z)Z
    .locals 0

    .line 1
    check-cast p1, Ls4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Ly2/a$d;->d(Ls4/c;Z)Z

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
    check-cast p1, Ls4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly2/a$d;->e(Ls4/c;)Le3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public d(Ls4/c;Z)Z
    .locals 0

    .line 1
    invoke-static {}, Le3/g;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Ly2/a$d;->c:Ly2/a;

    .line 8
    .line 9
    invoke-static {p0}, Ly2/a;->p(Ly2/a;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {}, Le3/g;->b()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p0, p1}, Le3/V;->e(Landroid/content/Context;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public e(Ls4/c;)Le3/a;
    .locals 2

    .line 1
    invoke-static {p1}, Lr4/c;->a(Ls4/c;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Ly2/a$d;->c:Ly2/a;

    .line 5
    .line 6
    invoke-virtual {p0}, Ly2/a;->e()Le3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1}, Lr4/o;->a(Ls4/c;)Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {}, Lcom/facebook/a;->d()Lcom/facebook/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "app_id"

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/facebook/a;->c()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {}, Lcom/facebook/M;->n()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    const-string v0, "redirect_uri"

    .line 38
    .line 39
    invoke-static {}, Le3/g;->b()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "apprequests"

    .line 47
    .line 48
    invoke-static {p0, v0, p1}, Le3/j;->i(Le3/a;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    return-object p0
.end method
