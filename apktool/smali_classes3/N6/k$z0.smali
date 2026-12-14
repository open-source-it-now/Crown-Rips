.class public final LN6/k$z0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN6/k;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LN6/k;

.field final synthetic b:Lh7/d;


# direct methods
.method public constructor <init>(LN6/k;Lh7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/k$z0;->a:LN6/k;

    .line 2
    .line 3
    iput-object p2, p0, LN6/k$z0;->b:Lh7/d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;LV6/s;)V
    .locals 4

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "promise"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    aget-object v0, p1, v0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    aget-object v1, p1, v1

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aget-object p1, p1, v2

    .line 19
    .line 20
    check-cast p1, Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;

    .line 21
    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    check-cast v0, Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, p0, LN6/k$z0;->a:LN6/k;

    .line 27
    .line 28
    sget-object v3, LN6/k$h;->a:LN6/k$h;

    .line 29
    .line 30
    invoke-static {v2, v0, v1, p1, v3}, LN6/k;->o(LN6/k;Ljava/lang/String;Ljava/lang/String;Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;LN6/r;)Lokhttp3/Request;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v0, p0, LN6/k$z0;->a:LN6/k;

    .line 35
    .line 36
    invoke-static {v0}, LN6/k;->B(LN6/k;)Lokhttp3/OkHttpClient;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, LN6/k$g;

    .line 47
    .line 48
    iget-object p0, p0, LN6/k$z0;->a:LN6/k;

    .line 49
    .line 50
    invoke-direct {v0, p2, p0}, LN6/k$g;-><init>(LV6/s;LN6/k;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v0}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    new-instance p0, LN6/n;

    .line 58
    .line 59
    invoke-direct {p0}, LN6/n;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-interface {p2, p0}, LV6/s;->g(Lexpo/modules/kotlin/exception/CodedException;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, LV6/s;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LN6/k$z0;->a([Ljava/lang/Object;LV6/s;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method
