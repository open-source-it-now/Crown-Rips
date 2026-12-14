.class public final Lv9/i;
.super Lv9/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final b:LB9/i;


# direct methods
.method public constructor <init>(LB9/n;Lkotlin/jvm/functions/Function0;)V
    .locals 1

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getScope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Lv9/a;-><init>()V

    .line 5
    new-instance v0, Lv9/h;

    invoke-direct {v0, p2}, Lv9/h;-><init>(Lkotlin/jvm/functions/Function0;)V

    invoke-interface {p1, v0}, LB9/n;->d(Lkotlin/jvm/functions/Function0;)LB9/i;

    move-result-object p1

    iput-object p1, p0, Lv9/i;->b:LB9/i;

    return-void
.end method

.method public synthetic constructor <init>(LB9/n;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    .line 2
    sget-object p1, LB9/f;->e:LB9/n;

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2}, Lv9/i;-><init>(LB9/n;Lkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function0;)V
    .locals 2

    .line 1
    const-string v0, "getScope"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, p1, v1, v0}, Lv9/i;-><init>(LB9/n;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method static synthetic j(Lkotlin/jvm/functions/Function0;)Lv9/k;
    .locals 0

    .line 1
    invoke-static {p0}, Lv9/i;->k(Lkotlin/jvm/functions/Function0;)Lv9/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final k(Lkotlin/jvm/functions/Function0;)Lv9/k;
    .locals 1

    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lv9/k;

    .line 6
    .line 7
    instance-of v0, p0, Lv9/a;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p0, Lv9/a;

    .line 12
    .line 13
    invoke-virtual {p0}, Lv9/a;->h()Lv9/k;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    return-object p0
.end method


# virtual methods
.method protected i()Lv9/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lv9/i;->b:LB9/i;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lv9/k;

    .line 8
    .line 9
    return-object p0
.end method
