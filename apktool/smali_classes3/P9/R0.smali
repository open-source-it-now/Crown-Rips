.class final LP9/R0;
.super LP9/G0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final e:LP9/p;


# direct methods
.method public constructor <init>(LP9/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP9/G0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP9/R0;->e:LP9/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public v()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public w(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LP9/G0;->u()LP9/H0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, LP9/H0;->W()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    instance-of v0, p1, LP9/C;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LP9/R0;->e:LP9/p;

    .line 14
    .line 15
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 16
    .line 17
    check-cast p1, LP9/C;

    .line 18
    .line 19
    iget-object p1, p1, LP9/C;->a:Ljava/lang/Throwable;

    .line 20
    .line 21
    invoke-static {p1}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p0, p1}, Lo8/c;->resumeWith(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object p0, p0, LP9/R0;->e:LP9/p;

    .line 34
    .line 35
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 36
    .line 37
    invoke-static {p1}, LP9/I0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p0, p1}, Lo8/c;->resumeWith(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
