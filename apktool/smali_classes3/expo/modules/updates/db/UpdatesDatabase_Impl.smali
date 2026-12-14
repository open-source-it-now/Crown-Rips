.class public final Lexpo/modules/updates/db/UpdatesDatabase_Impl;
.super Lexpo/modules/updates/db/UpdatesDatabase;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\n\u0010\u000bJ1\u0010\u0010\u001a$\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u000e0\r\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u000e0\r0\u000f0\u000cH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u000e0\r0\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J1\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u000f2\u001a\u0010\u0015\u001a\u0016\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000e0\u000cH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!R\u001a\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00190\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u001a\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010$R\u001a\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010$\u00a8\u0006*"
    }
    d2 = {
        "Lexpo/modules/updates/db/UpdatesDatabase_Impl;",
        "Lexpo/modules/updates/db/UpdatesDatabase;",
        "<init>",
        "()V",
        "Lq0/f;",
        "config",
        "Lu0/h;",
        "h",
        "(Lq0/f;)Lu0/h;",
        "Landroidx/room/c;",
        "g",
        "()Landroidx/room/c;",
        "",
        "Ljava/lang/Class;",
        "",
        "",
        "p",
        "()Ljava/util/Map;",
        "",
        "o",
        "()Ljava/util/Set;",
        "autoMigrationSpecs",
        "Lr0/a;",
        "j",
        "(Ljava/util/Map;)Ljava/util/List;",
        "LP7/e;",
        "Q",
        "()LP7/e;",
        "LP7/a;",
        "O",
        "()LP7/a;",
        "LP7/c;",
        "P",
        "()LP7/c;",
        "Lkotlin/Lazy;",
        "A",
        "Lkotlin/Lazy;",
        "_updateDao",
        "B",
        "_assetDao",
        "C",
        "_jSONDataDao",
        "expo-updates_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final A:Lkotlin/Lazy;

.field private final B:Lkotlin/Lazy;

.field private final C:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lexpo/modules/updates/db/UpdatesDatabase;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LO7/n;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LO7/n;-><init>(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->A:Lkotlin/Lazy;

    .line 14
    .line 15
    new-instance v0, LO7/o;

    .line 16
    .line 17
    invoke-direct {v0, p0}, LO7/o;-><init>(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->B:Lkotlin/Lazy;

    .line 25
    .line 26
    new-instance v0, LO7/p;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LO7/p;-><init>(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->C:Lkotlin/Lazy;

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic R(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/d;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->V(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic S(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/b;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->U(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic T(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/f;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->W(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final U(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/b;
    .locals 1

    .line 1
    new-instance v0, LP7/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP7/b;-><init>(Lq0/q;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final V(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/d;
    .locals 1

    .line 1
    new-instance v0, LP7/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP7/d;-><init>(Lq0/q;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final W(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)LP7/f;
    .locals 1

    .line 1
    new-instance v0, LP7/f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP7/f;-><init>(Lq0/q;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final synthetic X(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/q;->h:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic Y(Lexpo/modules/updates/db/UpdatesDatabase_Impl;Lu0/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq0/q;->w(Lu0/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Z(Lexpo/modules/updates/db/UpdatesDatabase_Impl;Lu0/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/q;->a:Lu0/g;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public O()LP7/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->B:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LP7/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public P()LP7/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->C:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LP7/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public Q()LP7/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/db/UpdatesDatabase_Impl;->A:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LP7/e;

    .line 8
    .line 9
    return-object p0
.end method

.method protected g()Landroidx/room/c;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v2, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v2, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Landroidx/room/c;

    .line 13
    .line 14
    const-string v3, "assets"

    .line 15
    .line 16
    const-string v4, "json_data"

    .line 17
    .line 18
    const-string v5, "updates"

    .line 19
    .line 20
    const-string v6, "updates_assets"

    .line 21
    .line 22
    filled-new-array {v5, v6, v3, v4}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-direct {v1, p0, v0, v2, v3}, Landroidx/room/c;-><init>(Lq0/q;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object v1
.end method

.method protected h(Lq0/f;)Lu0/h;
    .locals 3

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lq0/t;

    .line 7
    .line 8
    new-instance v1, Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lexpo/modules/updates/db/UpdatesDatabase_Impl$a;-><init>(Lexpo/modules/updates/db/UpdatesDatabase_Impl;)V

    .line 11
    .line 12
    .line 13
    const-string p0, "f2331836f27deacc936e75b3f1a360bd"

    .line 14
    .line 15
    const-string v2, "b5440ed496eaba333f58c3ce160f54f8"

    .line 16
    .line 17
    invoke-direct {v0, p1, v1, p0, v2}, Lq0/t;-><init>(Lq0/f;Lq0/t$b;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lu0/h$b;->f:Lu0/h$b$b;

    .line 21
    .line 22
    iget-object v1, p1, Lq0/f;->a:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lu0/h$b$b;->a(Landroid/content/Context;)Lu0/h$b$a;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iget-object v1, p1, Lq0/f;->b:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lu0/h$b$a;->c(Ljava/lang/String;)Lu0/h$b$a;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0, v0}, Lu0/h$b$a;->b(Lu0/h$a;)Lu0/h$b$a;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lu0/h$b$a;->a()Lu0/h$b;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    iget-object p1, p1, Lq0/f;->c:Lu0/h$c;

    .line 43
    .line 44
    invoke-interface {p1, p0}, Lu0/h$c;->a(Lu0/h$b;)Lu0/h;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public j(Ljava/util/Map;)Ljava/util/List;
    .locals 0

    .line 1
    const-string p0, "autoMigrationSpecs"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public o()Ljava/util/Set;
    .locals 0

    .line 1
    new-instance p0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method protected p()Ljava/util/Map;
    .locals 2

    .line 1
    new-instance p0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, LP7/f;->l:LP7/f$j;

    .line 7
    .line 8
    invoke-virtual {v0}, LP7/f$j;->a()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, LP7/e;

    .line 13
    .line 14
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    sget-object v0, LP7/b;->l:LP7/b$j;

    .line 18
    .line 19
    invoke-virtual {v0}, LP7/b$j;->a()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-class v1, LP7/a;

    .line 24
    .line 25
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    sget-object v0, LP7/d;->e:LP7/d$c;

    .line 29
    .line 30
    invoke-virtual {v0}, LP7/d$c;->a()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-class v1, LP7/c;

    .line 35
    .line 36
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    return-object p0
.end method
