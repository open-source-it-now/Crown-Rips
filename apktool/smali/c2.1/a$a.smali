.class Lc2/a$a;
.super LS1/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc2/a;->h0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Z

.field final synthetic c:Lc2/a;


# direct methods
.method constructor <init>(Lc2/a;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc2/a$a;->c:Lc2/a;

    .line 2
    .line 3
    iput-object p2, p0, Lc2/a$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-boolean p3, p0, Lc2/a$a;->b:Z

    .line 6
    .line 7
    invoke-direct {p0}, LS1/b;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public d(LS1/c;)V
    .locals 3

    .line 1
    invoke-interface {p1}, LS1/c;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p1}, LS1/c;->d()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lc2/a$a;->c:Lc2/a;

    .line 10
    .line 11
    iget-object p0, p0, Lc2/a$a;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v2, p0, p1, v1, v0}, Lc2/a;->i(Lc2/a;Ljava/lang/String;LS1/c;FZ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public e(LS1/c;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lc2/a$a;->c:Lc2/a;

    .line 2
    .line 3
    iget-object p0, p0, Lc2/a$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p1}, LS1/c;->c()Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-static {v0, p0, p1, v1, v2}, Lc2/a;->b(Lc2/a;Ljava/lang/String;LS1/c;Ljava/lang/Throwable;Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public f(LS1/c;)V
    .locals 8

    .line 1
    invoke-interface {p1}, LS1/c;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v5

    .line 5
    invoke-interface {p1}, LS1/c;->f()Z

    .line 6
    .line 7
    .line 8
    move-result v7

    .line 9
    invoke-interface {p1}, LS1/c;->d()F

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    invoke-interface {p1}, LS1/c;->getResult()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lc2/a$a;->c:Lc2/a;

    .line 20
    .line 21
    iget-object v1, p0, Lc2/a$a;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-boolean v6, p0, Lc2/a$a;->b:Z

    .line 24
    .line 25
    move-object v2, p1

    .line 26
    invoke-static/range {v0 .. v7}, Lc2/a;->h(Lc2/a;Ljava/lang/String;LS1/c;Ljava/lang/Object;FZZZ)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    move-object v2, p1

    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    iget-object p1, p0, Lc2/a$a;->c:Lc2/a;

    .line 34
    .line 35
    iget-object p0, p0, Lc2/a$a;->a:Ljava/lang/String;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/NullPointerException;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/NullPointerException;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    invoke-static {p1, p0, v2, v0, v1}, Lc2/a;->b(Lc2/a;Ljava/lang/String;LS1/c;Ljava/lang/Throwable;Z)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method
