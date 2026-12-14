.class LZ/c;
.super LZ/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private b:Landroid/content/Context;

.field private c:Landroid/net/Uri;


# direct methods
.method constructor <init>(LZ/a;Landroid/content/Context;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LZ/a;-><init>(LZ/a;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LZ/c;->b:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p3, p0, LZ/c;->c:Landroid/net/Uri;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->a(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->b(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public c(Ljava/lang/String;)LZ/a;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)LZ/a;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public e()Z
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-static {v0, p0}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z

    .line 10
    .line 11
    .line 12
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return p0

    .line 14
    :catch_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->d(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->e(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->g(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public m()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public n()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->h(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->i(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public p()J
    .locals 2

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->j(Landroid/content/Context;Landroid/net/Uri;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public q()J
    .locals 2

    .line 1
    iget-object v0, p0, LZ/c;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, LZ/c;->c:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, p0}, LZ/b;->k(Landroid/content/Context;Landroid/net/Uri;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public r()[LZ/a;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method
