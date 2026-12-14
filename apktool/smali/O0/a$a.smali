.class LO0/a$a;
.super LO0/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO0/a;->b(Ljava/util/UUID;LG0/i;)LO0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:LG0/i;

.field final synthetic c:Ljava/util/UUID;


# direct methods
.method constructor <init>(LG0/i;Ljava/util/UUID;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/a$a;->b:LG0/i;

    .line 2
    .line 3
    iput-object p2, p0, LO0/a$a;->c:Ljava/util/UUID;

    .line 4
    .line 5
    invoke-direct {p0}, LO0/a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method g()V
    .locals 3

    .line 1
    iget-object v0, p0, LO0/a$a;->b:LG0/i;

    .line 2
    .line 3
    invoke-virtual {v0}, LG0/i;->s()Landroidx/work/impl/WorkDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget-object v1, p0, LO0/a$a;->b:LG0/i;

    .line 11
    .line 12
    iget-object v2, p0, LO0/a$a;->c:Ljava/util/UUID;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p0, v1, v2}, LO0/a;->a(LG0/i;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lq0/q;->i()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LO0/a$a;->b:LG0/i;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, LO0/a;->f(LG0/i;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    invoke-virtual {v0}, Lq0/q;->i()V

    .line 35
    .line 36
    .line 37
    throw p0
.end method
