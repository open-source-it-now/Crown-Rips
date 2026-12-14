.class public final LN0/u;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LN0/t;


# instance fields
.field private final a:Lq0/q;

.field private final b:Lq0/i;


# direct methods
.method public constructor <init>(Lq0/q;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN0/u;->a:Lq0/q;

    .line 5
    .line 6
    new-instance v0, LN0/u$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LN0/u$a;-><init>(LN0/u;Lq0/q;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LN0/u;->b:Lq0/i;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/util/List;
    .locals 3

    .line 1
    const-string v0, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lq0/u;->c1(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0, v1, p1}, Lq0/u;->M(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object p1, p0, LN0/u;->a:Lq0/q;

    .line 18
    .line 19
    invoke-virtual {p1}, Lq0/q;->d()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LN0/u;->a:Lq0/q;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {p0, v0, v1, p1}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :try_start_0
    new-instance p1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :goto_2
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public b(LN0/s;)V
    .locals 1

    .line 1
    iget-object v0, p0, LN0/u;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/u;->a:Lq0/q;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, LN0/u;->b:Lq0/i;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lq0/i;->j(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LN0/u;->a:Lq0/q;

    .line 17
    .line 18
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LN0/u;->a:Lq0/q;

    .line 22
    .line 23
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object p0, p0, LN0/u;->a:Lq0/q;

    .line 29
    .line 30
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 31
    .line 32
    .line 33
    throw p1
.end method
