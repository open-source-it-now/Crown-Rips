.class Ly2/a$g;
.super Le3/k$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "g"
.end annotation


# instance fields
.field final synthetic c:Ly2/a;


# direct methods
.method private constructor <init>(Ly2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly2/a$g;->c:Ly2/a;

    invoke-direct {p0, p1}, Le3/k$b;-><init>(Le3/k;)V

    return-void
.end method

.method synthetic constructor <init>(Ly2/a;Ly2/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ly2/a$g;-><init>(Ly2/a;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Z)Z
    .locals 0

    .line 1
    check-cast p1, Ls4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Ly2/a$g;->d(Ls4/c;Z)Z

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
    invoke-virtual {p0, p1}, Ly2/a$g;->e(Ls4/c;)Le3/a;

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
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public e(Ls4/c;)Le3/a;
    .locals 1

    .line 1
    invoke-static {p1}, Lr4/c;->a(Ls4/c;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Ly2/a$g;->c:Ly2/a;

    .line 5
    .line 6
    invoke-virtual {p0}, Ly2/a;->e()Le3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "apprequests"

    .line 11
    .line 12
    invoke-static {p1}, Lr4/o;->a(Ls4/c;)Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p0, v0, p1}, Le3/j;->m(Le3/a;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method
