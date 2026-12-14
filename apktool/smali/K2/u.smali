.class public LK2/u;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LK2/x;


# instance fields
.field private final a:LK2/x;

.field private final b:LK2/z;


# direct methods
.method public constructor <init>(LK2/x;LK2/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK2/u;->a:LK2/x;

    .line 5
    .line 6
    iput-object p2, p0, LK2/u;->b:LK2/z;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK2/u;->a:LK2/x;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LK2/x;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(LI1/l;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LK2/u;->a:LK2/x;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LK2/x;->c(LI1/l;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public e(Ljava/lang/Object;LM1/a;)LM1/a;
    .locals 1

    .line 1
    iget-object v0, p0, LK2/u;->b:LK2/z;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK2/z;->c(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK2/u;->a:LK2/x;

    .line 7
    .line 8
    invoke-interface {p0, p1, p2}, LK2/x;->e(Ljava/lang/Object;LM1/a;)LM1/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public g(LI1/l;)I
    .locals 0

    .line 1
    iget-object p0, p0, LK2/u;->a:LK2/x;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LK2/x;->g(LI1/l;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public get(Ljava/lang/Object;)LM1/a;
    .locals 1

    .line 1
    iget-object v0, p0, LK2/u;->a:LK2/x;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK2/x;->get(Ljava/lang/Object;)LM1/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LK2/u;->b:LK2/z;

    .line 10
    .line 11
    invoke-interface {p0, p1}, LK2/z;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    iget-object p0, p0, LK2/u;->b:LK2/z;

    .line 16
    .line 17
    invoke-interface {p0, p1}, LK2/z;->a(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method
