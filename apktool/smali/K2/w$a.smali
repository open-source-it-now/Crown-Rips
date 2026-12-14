.class LK2/w$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LK2/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/w;->B(LK2/D;)LK2/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LK2/D;

.field final synthetic b:LK2/w;


# direct methods
.method constructor <init>(LK2/w;LK2/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/w$a;->b:LK2/w;

    .line 2
    .line 3
    iput-object p2, p0, LK2/w$a;->a:LK2/D;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LK2/n$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK2/w$a;->b(LK2/n$a;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public b(LK2/n$a;)I
    .locals 1

    .line 1
    iget-object v0, p0, LK2/w$a;->b:LK2/w;

    .line 2
    .line 3
    invoke-static {v0}, LK2/w;->h(LK2/w;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget p0, p1, LK2/n$a;->g:I

    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, p0, LK2/w$a;->a:LK2/D;

    .line 13
    .line 14
    iget-object p1, p1, LK2/n$a;->b:LM1/a;

    .line 15
    .line 16
    invoke-virtual {p1}, LM1/a;->B()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, LK2/D;->a(Ljava/lang/Object;)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method
