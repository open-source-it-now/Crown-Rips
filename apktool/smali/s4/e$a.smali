.class public abstract Ls4/e$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# instance fields
.field private a:Landroid/net/Uri;

.field private b:Ljava/util/List;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:Ls4/f;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/e$a;->a:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Ls4/f;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/e$a;->f:Ls4/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/e$a;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/e$a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/e$a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls4/e$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Ls4/e;)Ls4/e$a;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder"

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-virtual {p1}, Ls4/e;->a()Landroid/net/Uri;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Ls4/e$a;->h(Landroid/net/Uri;)Ls4/e$a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p1}, Ls4/e;->c()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Ls4/e$a;->j(Ljava/util/List;)Ls4/e$a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1}, Ls4/e;->d()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Ls4/e$a;->k(Ljava/lang/String;)Ls4/e$a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p1}, Ls4/e;->b()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, Ls4/e$a;->i(Ljava/lang/String;)Ls4/e$a;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p1}, Ls4/e;->e()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, Ls4/e$a;->l(Ljava/lang/String;)Ls4/e$a;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p1}, Ls4/e;->f()Ls4/f;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0, p1}, Ls4/e$a;->m(Ls4/f;)Ls4/e$a;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public final h(Landroid/net/Uri;)Ls4/e$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ls4/e$a;->a:Landroid/net/Uri;

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder"

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final i(Ljava/lang/String;)Ls4/e$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ls4/e$a;->d:Ljava/lang/String;

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder"

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final j(Ljava/util/List;)Ls4/e$a;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    iput-object p1, p0, Ls4/e$a;->b:Ljava/util/List;

    .line 10
    .line 11
    const-string p1, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder"

    .line 12
    .line 13
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public final k(Ljava/lang/String;)Ls4/e$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ls4/e$a;->c:Ljava/lang/String;

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder"

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final l(Ljava/lang/String;)Ls4/e$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ls4/e$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder"

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final m(Ls4/f;)Ls4/e$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ls4/e$a;->f:Ls4/f;

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder"

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
