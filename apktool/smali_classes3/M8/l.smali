.class public final LM8/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LM8/c;


# instance fields
.field private final a:LI8/i;

.field private final b:Lk9/c;

.field private final c:Ljava/util/Map;

.field private final d:Z

.field private final e:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(LI8/i;Lk9/c;Ljava/util/Map;Z)V
    .locals 1

    const-string v0, "builtIns"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "allValueArguments"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LM8/l;->a:LI8/i;

    .line 3
    iput-object p2, p0, LM8/l;->b:Lk9/c;

    .line 4
    iput-object p3, p0, LM8/l;->c:Ljava/util/Map;

    .line 5
    iput-boolean p4, p0, LM8/l;->d:Z

    .line 6
    sget-object p1, Ll8/j;->b:Ll8/j;

    new-instance p2, LM8/k;

    invoke-direct {p2, p0}, LM8/k;-><init>(LM8/l;)V

    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM8/l;->e:Lkotlin/Lazy;

    return-void
.end method

.method public synthetic constructor <init>(LI8/i;Lk9/c;Ljava/util/Map;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LM8/l;-><init>(LI8/i;Lk9/c;Ljava/util/Map;Z)V

    return-void
.end method

.method static synthetic b(LM8/l;)LC9/d0;
    .locals 0

    .line 1
    invoke-static {p0}, LM8/l;->c(LM8/l;)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(LM8/l;)LC9/d0;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/l;->a:LI8/i;

    .line 2
    .line 3
    invoke-virtual {p0}, LM8/l;->d()Lk9/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, LI8/i;->p(Lk9/c;)LL8/e;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, LL8/e;->s()LC9/d0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/l;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()Lk9/c;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/l;->b:Lk9/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public getType()LC9/S;
    .locals 1

    .line 1
    iget-object p0, p0, LM8/l;->e:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getValue(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, LC9/S;

    .line 13
    .line 14
    return-object p0
.end method

.method public j()LL8/h0;
    .locals 1

    .line 1
    sget-object p0, LL8/h0;->a:LL8/h0;

    .line 2
    .line 3
    const-string v0, "NO_SOURCE"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
