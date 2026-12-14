.class public final LX8/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LM8/h;


# instance fields
.field private final a:LX8/k;

.field private final b:Lb9/d;

.field private final c:Z

.field private final d:LB9/h;


# direct methods
.method public constructor <init>(LX8/k;Lb9/d;Z)V
    .locals 1

    const-string v0, "c"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationOwner"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LX8/g;->a:LX8/k;

    .line 3
    iput-object p2, p0, LX8/g;->b:Lb9/d;

    .line 4
    iput-boolean p3, p0, LX8/g;->c:Z

    .line 5
    invoke-virtual {p1}, LX8/k;->a()LX8/d;

    move-result-object p1

    invoke-virtual {p1}, LX8/d;->u()LB9/n;

    move-result-object p1

    new-instance p2, LX8/f;

    invoke-direct {p2, p0}, LX8/f;-><init>(LX8/g;)V

    invoke-interface {p1, p2}, LB9/n;->i(Lkotlin/jvm/functions/Function1;)LB9/h;

    move-result-object p1

    iput-object p1, p0, LX8/g;->d:LB9/h;

    return-void
.end method

.method public synthetic constructor <init>(LX8/k;Lb9/d;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LX8/g;-><init>(LX8/k;Lb9/d;Z)V

    return-void
.end method

.method static synthetic a(LX8/g;Lb9/a;)LM8/c;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LX8/g;->d(LX8/g;Lb9/a;)LM8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(LX8/g;Lb9/a;)LM8/c;
    .locals 2

    .line 1
    const-string v0, "annotation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LV8/d;->a:LV8/d;

    .line 7
    .line 8
    iget-object v1, p0, LX8/g;->a:LX8/k;

    .line 9
    .line 10
    iget-boolean p0, p0, LX8/g;->c:Z

    .line 11
    .line 12
    invoke-virtual {v0, p1, v1, p0}, LV8/d;->e(Lb9/a;LX8/k;Z)LM8/c;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method


# virtual methods
.method public C0(Lk9/c;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LM8/h$b;->b(LM8/h;Lk9/c;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public c(Lk9/c;)LM8/c;
    .locals 2

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LX8/g;->b:Lb9/d;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lb9/d;->c(Lk9/c;)Lb9/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, LX8/g;->d:LB9/h;

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, LM8/c;

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-object v0

    .line 26
    :cond_1
    :goto_0
    sget-object v0, LV8/d;->a:LV8/d;

    .line 27
    .line 28
    iget-object v1, p0, LX8/g;->b:Lb9/d;

    .line 29
    .line 30
    iget-object p0, p0, LX8/g;->a:LX8/k;

    .line 31
    .line 32
    invoke-virtual {v0, p1, v1, p0}, LV8/d;->a(Lk9/c;Lb9/d;LX8/k;)LM8/c;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, LX8/g;->b:Lb9/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lb9/d;->getAnnotations()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LX8/g;->b:Lb9/d;

    .line 14
    .line 15
    invoke-interface {p0}, Lb9/d;->n()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 4

    .line 1
    iget-object v0, p0, LX8/g;->b:Lb9/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lb9/d;->getAnnotations()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->X(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LX8/g;->d:LB9/h;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/sequences/j;->I(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LV8/d;->a:LV8/d;

    .line 18
    .line 19
    sget-object v2, LI8/o$a;->y:Lk9/c;

    .line 20
    .line 21
    iget-object v3, p0, LX8/g;->b:Lb9/d;

    .line 22
    .line 23
    iget-object p0, p0, LX8/g;->a:LX8/k;

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3, p0}, LV8/d;->a(Lk9/c;Lb9/d;LX8/k;)LM8/c;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {v0, p0}, Lkotlin/sequences/j;->L(Lkotlin/sequences/Sequence;Ljava/lang/Object;)Lkotlin/sequences/Sequence;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Lkotlin/sequences/j;->z(Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method
