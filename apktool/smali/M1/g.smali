.class public LM1/g;
.super LM1/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method private constructor <init>(LM1/i;LM1/a$c;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LM1/a;-><init>(LM1/i;LM1/a$c;Ljava/lang/Throwable;)V

    return-void
.end method

.method constructor <init>(Ljava/lang/Object;LM1/h;LM1/a$c;Ljava/lang/Throwable;)V
    .locals 6

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, LM1/a;-><init>(Ljava/lang/Object;LM1/h;LM1/a$c;Ljava/lang/Throwable;Z)V

    return-void
.end method


# virtual methods
.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM1/g;->h()LM1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public h()LM1/a;
    .locals 3

    .line 1
    invoke-virtual {p0}, LM1/a;->U()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, LI1/k;->i(Z)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LM1/g;

    .line 9
    .line 10
    iget-object v1, p0, LM1/a;->b:LM1/i;

    .line 11
    .line 12
    iget-object v2, p0, LM1/a;->c:LM1/a$c;

    .line 13
    .line 14
    iget-object p0, p0, LM1/a;->d:Ljava/lang/Throwable;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, p0}, LM1/g;-><init>(LM1/i;LM1/a$c;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
