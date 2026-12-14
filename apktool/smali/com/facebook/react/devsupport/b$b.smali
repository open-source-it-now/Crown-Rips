.class public final Lcom/facebook/react/devsupport/b$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/devsupport/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/devsupport/b$b;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lcom/facebook/react/devsupport/b$b;Ljava/lang/String;Lokhttp3/Headers;Lcom/facebook/react/devsupport/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/devsupport/b$b;->c(Ljava/lang/String;Lokhttp3/Headers;Lcom/facebook/react/devsupport/b$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/facebook/react/devsupport/b$b;Lokio/j;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/devsupport/b$b;->d(Lokio/j;Ljava/io/File;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final c(Ljava/lang/String;Lokhttp3/Headers;Lcom/facebook/react/devsupport/b$a;)V
    .locals 0

    .line 1
    invoke-virtual {p3, p1}, Lcom/facebook/react/devsupport/b$a;->b(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const-string p0, "X-Metro-Files-Changed-Count"

    .line 5
    .line 6
    invoke-virtual {p2, p0}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    :try_start_0
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-virtual {p3, p0}, Lcom/facebook/react/devsupport/b$a;->a(I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p0

    .line 21
    const/4 p1, -0x2

    .line 22
    invoke-virtual {p3, p1}, Lcom/facebook/react/devsupport/b$a;->a(I)V

    .line 23
    .line 24
    .line 25
    const-string p1, "BundleDownloader"

    .line 26
    .line 27
    const-string p2, "Can\'t populate bundle info: "

    .line 28
    .line 29
    invoke-static {p1, p2, p0}, LJ1/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method private final d(Lokio/j;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-static {}, Lokio/c;->a()Lokio/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p2}, Lokio/b;->c(Ljava/io/File;)Lokio/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :try_start_0
    invoke-interface {p1, p0}, Lokio/j;->s1(Lokio/E;)J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-static {p0, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 20
    :catchall_1
    move-exception p2

    .line 21
    invoke-static {p0, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    throw p2
.end method
