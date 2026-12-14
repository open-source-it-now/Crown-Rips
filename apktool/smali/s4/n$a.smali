.class public final Ls4/n$a;
.super Ls4/e$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls4/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private g:Ljava/lang/String;

.field private h:Ljava/lang/String;

.field private i:Ls4/j;

.field private j:Ls4/m;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls4/e$a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public n()Ls4/n;
    .locals 2

    .line 1
    new-instance v0, Ls4/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ls4/n;-><init>(Ls4/n$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final o()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/n$a;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/n$a;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q()Ls4/j;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/n$a;->i:Ls4/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final r()Ls4/m;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/n$a;->j:Ls4/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public final s(Ljava/lang/String;)Ls4/n$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ls4/n$a;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final t(Ljava/lang/String;)Ls4/n$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ls4/n$a;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final u(Ls4/j;)Ls4/n$a;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ls4/j$a;

    .line 4
    .line 5
    invoke-direct {v0}, Ls4/j$a;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ls4/j$a;->i(Ls4/j;)Ls4/j$a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ls4/j$a;->d()Ls4/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    iput-object p1, p0, Ls4/n$a;->i:Ls4/j;

    .line 19
    .line 20
    return-object p0
.end method

.method public final v(Ls4/m;)Ls4/n$a;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    new-instance v0, Ls4/m$a;

    .line 5
    .line 6
    invoke-direct {v0}, Ls4/m$a;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ls4/m$a;->f(Ls4/m;)Ls4/m$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ls4/m$a;->d()Ls4/m;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Ls4/n$a;->j:Ls4/m;

    .line 18
    .line 19
    return-object p0
.end method
