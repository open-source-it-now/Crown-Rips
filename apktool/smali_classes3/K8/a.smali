.class public final LK8/a;
.super Lv9/f;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK8/a$a;
    }
.end annotation


# static fields
.field public static final e:LK8/a$a;

.field private static final f:Lk9/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK8/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK8/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LK8/a;->e:LK8/a$a;

    .line 8
    .line 9
    const-string v0, "clone"

    .line 10
    .line 11
    invoke-static {v0}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "identifier(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LK8/a;->f:Lk9/f;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(LB9/n;LL8/e;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingClass"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lv9/f;-><init>(LB9/n;LL8/e;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final synthetic n()Lk9/f;
    .locals 1

    .line 1
    sget-object v0, LK8/a;->f:Lk9/f;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method protected j()Ljava/util/List;
    .locals 14

    .line 1
    invoke-virtual {p0}, Lv9/f;->m()LL8/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LM8/h;->g:LM8/h$a;

    .line 6
    .line 7
    invoke-virtual {v1}, LM8/h$a;->b()LM8/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, LK8/a;->f:Lk9/f;

    .line 12
    .line 13
    sget-object v3, LL8/b$a;->a:LL8/b$a;

    .line 14
    .line 15
    sget-object v4, LL8/h0;->a:LL8/h0;

    .line 16
    .line 17
    invoke-static {v0, v1, v2, v3, v4}, LO8/O;->j1(LL8/m;LM8/h;Lk9/f;LL8/b$a;LL8/h0;)LO8/O;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {p0}, Lv9/f;->m()LL8/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, LL8/e;->H0()LL8/c0;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    invoke-virtual {p0}, Lv9/f;->m()LL8/e;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Ls9/e;->m(LL8/m;)LI8/i;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p0}, LI8/i;->i()LC9/d0;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    sget-object v12, LL8/E;->d:LL8/E;

    .line 54
    .line 55
    sget-object v13, LL8/t;->c:LL8/u;

    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    invoke-virtual/range {v5 .. v13}, LO8/O;->l1(LL8/c0;LL8/c0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LC9/S;LL8/E;LL8/u;)LO8/O;

    .line 59
    .line 60
    .line 61
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0
.end method
