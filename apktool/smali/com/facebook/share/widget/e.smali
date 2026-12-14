.class public Lcom/facebook/share/widget/e;
.super Le3/k;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/share/widget/e$a;,
        Lcom/facebook/share/widget/e$b;,
        Lcom/facebook/share/widget/e$c;,
        Lcom/facebook/share/widget/e$d;,
        Lcom/facebook/share/widget/e$e;,
        Lcom/facebook/share/widget/e$f;,
        Lcom/facebook/share/widget/e$g;,
        Lcom/facebook/share/widget/e$h;
    }
.end annotation


# static fields
.field public static final k:Lcom/facebook/share/widget/e$b;

.field private static final l:Ljava/lang/String;

.field private static final m:I


# instance fields
.field private h:Z

.field private i:Z

.field private final j:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/share/widget/e$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/share/widget/e$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/share/widget/e;->k:Lcom/facebook/share/widget/e$b;

    .line 8
    .line 9
    const-class v0, Lcom/facebook/share/widget/e;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/facebook/share/widget/e;->l:Ljava/lang/String;

    .line 16
    .line 17
    sget-object v0, Le3/e$c;->c:Le3/e$c;

    .line 18
    .line 19
    invoke-virtual {v0}, Le3/e$c;->b()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sput v0, Lcom/facebook/share/widget/e;->m:I

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget v0, Lcom/facebook/share/widget/e;->m:I

    invoke-direct {p0, p1, v0}, Lcom/facebook/share/widget/e;-><init>(Landroid/app/Activity;I)V

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;I)V
    .locals 7

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1, p2}, Le3/k;-><init>(Landroid/app/Activity;I)V

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/facebook/share/widget/e;->i:Z

    .line 4
    new-instance v0, Lcom/facebook/share/widget/e$e;

    invoke-direct {v0, p0}, Lcom/facebook/share/widget/e$e;-><init>(Lcom/facebook/share/widget/e;)V

    .line 5
    new-instance v1, Lcom/facebook/share/widget/e$c;

    invoke-direct {v1, p0}, Lcom/facebook/share/widget/e$c;-><init>(Lcom/facebook/share/widget/e;)V

    .line 6
    new-instance v2, Lcom/facebook/share/widget/e$g;

    invoke-direct {v2, p0}, Lcom/facebook/share/widget/e$g;-><init>(Lcom/facebook/share/widget/e;)V

    .line 7
    new-instance v3, Lcom/facebook/share/widget/e$a;

    invoke-direct {v3, p0}, Lcom/facebook/share/widget/e$a;-><init>(Lcom/facebook/share/widget/e;)V

    .line 8
    new-instance v4, Lcom/facebook/share/widget/e$f;

    invoke-direct {v4, p0}, Lcom/facebook/share/widget/e$f;-><init>(Lcom/facebook/share/widget/e;)V

    const/4 v5, 0x5

    new-array v5, v5, [Le3/k$b;

    const/4 v6, 0x0

    aput-object v0, v5, v6

    aput-object v1, v5, p1

    const/4 p1, 0x2

    aput-object v2, v5, p1

    const/4 p1, 0x3

    aput-object v3, v5, p1

    const/4 p1, 0x4

    aput-object v4, v5, p1

    .line 9
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->h([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lcom/facebook/share/widget/e;->j:Ljava/util/List;

    .line 10
    invoke-static {p2}, Lr4/m;->y(I)V

    return-void
.end method

.method public constructor <init>(Landroid/app/Fragment;I)V
    .locals 1

    const-string v0, "fragment"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance v0, Le3/B;

    invoke-direct {v0, p1}, Le3/B;-><init>(Landroid/app/Fragment;)V

    invoke-direct {p0, v0, p2}, Lcom/facebook/share/widget/e;-><init>(Le3/B;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/Fragment;I)V
    .locals 1

    const-string v0, "fragment"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Le3/B;

    invoke-direct {v0, p1}, Le3/B;-><init>(Landroidx/fragment/app/Fragment;)V

    invoke-direct {p0, v0, p2}, Lcom/facebook/share/widget/e;-><init>(Le3/B;I)V

    return-void
.end method

.method public constructor <init>(Le3/B;I)V
    .locals 7

    const-string v0, "fragmentWrapper"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    invoke-direct {p0, p1, p2}, Le3/k;-><init>(Le3/B;I)V

    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lcom/facebook/share/widget/e;->i:Z

    .line 15
    new-instance v0, Lcom/facebook/share/widget/e$e;

    invoke-direct {v0, p0}, Lcom/facebook/share/widget/e$e;-><init>(Lcom/facebook/share/widget/e;)V

    .line 16
    new-instance v1, Lcom/facebook/share/widget/e$c;

    invoke-direct {v1, p0}, Lcom/facebook/share/widget/e$c;-><init>(Lcom/facebook/share/widget/e;)V

    .line 17
    new-instance v2, Lcom/facebook/share/widget/e$g;

    invoke-direct {v2, p0}, Lcom/facebook/share/widget/e$g;-><init>(Lcom/facebook/share/widget/e;)V

    .line 18
    new-instance v3, Lcom/facebook/share/widget/e$a;

    invoke-direct {v3, p0}, Lcom/facebook/share/widget/e$a;-><init>(Lcom/facebook/share/widget/e;)V

    .line 19
    new-instance v4, Lcom/facebook/share/widget/e$f;

    invoke-direct {v4, p0}, Lcom/facebook/share/widget/e$f;-><init>(Lcom/facebook/share/widget/e;)V

    const/4 v5, 0x5

    new-array v5, v5, [Le3/k$b;

    const/4 v6, 0x0

    aput-object v0, v5, v6

    aput-object v1, v5, p1

    const/4 p1, 0x2

    aput-object v2, v5, p1

    const/4 p1, 0x3

    aput-object v3, v5, p1

    const/4 p1, 0x4

    aput-object v4, v5, p1

    .line 20
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->h([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lcom/facebook/share/widget/e;->j:Ljava/util/List;

    .line 21
    invoke-static {p2}, Lr4/m;->y(I)V

    return-void
.end method

.method public static final synthetic o(Lcom/facebook/share/widget/e;)Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-virtual {p0}, Le3/k;->f()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(Lcom/facebook/share/widget/e;Landroid/content/Context;Ls4/e;Lcom/facebook/share/widget/e$d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/share/widget/e;->s(Landroid/content/Context;Ls4/e;Lcom/facebook/share/widget/e$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final s(Landroid/content/Context;Ls4/e;Lcom/facebook/share/widget/e$d;)V
    .locals 1

    .line 1
    iget-boolean p0, p0, Lcom/facebook/share/widget/e;->i:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p3, Lcom/facebook/share/widget/e$d;->a:Lcom/facebook/share/widget/e$d;

    .line 6
    .line 7
    :cond_0
    sget-object p0, Lcom/facebook/share/widget/e$h;->a:[I

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    aget p0, p0, p3

    .line 14
    .line 15
    const/4 p3, 0x1

    .line 16
    const-string v0, "unknown"

    .line 17
    .line 18
    if-eq p0, p3, :cond_3

    .line 19
    .line 20
    const/4 p3, 0x2

    .line 21
    if-eq p0, p3, :cond_2

    .line 22
    .line 23
    const/4 p3, 0x3

    .line 24
    if-eq p0, p3, :cond_1

    .line 25
    .line 26
    move-object p0, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const-string p0, "native"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const-string p0, "web"

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    const-string p0, "automatic"

    .line 35
    .line 36
    :goto_0
    sget-object p3, Lcom/facebook/share/widget/e;->k:Lcom/facebook/share/widget/e$b;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {p3, p2}, Lcom/facebook/share/widget/e$b;->c(Lcom/facebook/share/widget/e$b;Ljava/lang/Class;)Le3/h;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    sget-object p3, Lr4/i;->b:Lr4/i;

    .line 47
    .line 48
    if-ne p2, p3, :cond_4

    .line 49
    .line 50
    const-string v0, "status"

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_4
    sget-object p3, Lr4/i;->c:Lr4/i;

    .line 54
    .line 55
    if-ne p2, p3, :cond_5

    .line 56
    .line 57
    const-string v0, "photo"

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_5
    sget-object p3, Lr4/i;->d:Lr4/i;

    .line 61
    .line 62
    if-ne p2, p3, :cond_6

    .line 63
    .line 64
    const-string v0, "video"

    .line 65
    .line 66
    :cond_6
    :goto_1
    sget-object p2, Li1/P;->b:Li1/P$a;

    .line 67
    .line 68
    invoke-static {}, Lcom/facebook/M;->n()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-virtual {p2, p1, p3}, Li1/P$a;->a(Landroid/content/Context;Ljava/lang/String;)Li1/P;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance p2, Landroid/os/Bundle;

    .line 77
    .line 78
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string p3, "fb_share_dialog_show"

    .line 82
    .line 83
    invoke-virtual {p2, p3, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p0, "fb_share_dialog_content_type"

    .line 87
    .line 88
    invoke-virtual {p2, p0, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p3, p2}, Li1/P;->g(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method


# virtual methods
.method protected e()Le3/a;
    .locals 3

    .line 1
    new-instance v0, Le3/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Le3/k;->h()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-direct {v0, p0, v1, v2, v1}, Le3/a;-><init>(ILjava/util/UUID;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method protected g()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/share/widget/e;->j:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method protected k(Le3/e;Lcom/facebook/v;)V
    .locals 1

    .line 1
    const-string v0, "callbackManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Le3/k;->h()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {p0, p1, p2}, Lr4/m;->w(ILcom/facebook/r;Lcom/facebook/v;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public q(Ls4/e;Lcom/facebook/share/widget/e$d;)Z
    .locals 1

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mode"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/facebook/share/widget/e$d;->a:Lcom/facebook/share/widget/e$d;

    .line 12
    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    sget-object p2, Le3/k;->g:Ljava/lang/Object;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0, p1, p2}, Le3/k;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public r()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/share/widget/e;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public t(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/share/widget/e;->h:Z

    .line 2
    .line 3
    return-void
.end method

.method public u(Ls4/e;Lcom/facebook/share/widget/e$d;)V
    .locals 1

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mode"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/facebook/share/widget/e$d;->a:Lcom/facebook/share/widget/e$d;

    .line 12
    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-boolean v0, p0, Lcom/facebook/share/widget/e;->i:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget-object p2, Le3/k;->g:Ljava/lang/Object;

    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0, p1, p2}, Le3/k;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
