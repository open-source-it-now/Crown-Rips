.class public final LC9/k0;
.super LC9/C0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LL8/m0;

.field private final b:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(LL8/m0;)V
    .locals 1

    .line 1
    const-string v0, "typeParameter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LC9/C0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LC9/k0;->a:LL8/m0;

    .line 10
    .line 11
    sget-object p1, Ll8/j;->b:Ll8/j;

    .line 12
    .line 13
    new-instance v0, LC9/j0;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LC9/j0;-><init>(LC9/k0;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LC9/k0;->b:Lkotlin/Lazy;

    .line 23
    .line 24
    return-void
.end method

.method private static final d(LC9/k0;)LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/k0;->a:LL8/m0;

    .line 2
    .line 3
    invoke-static {p0}, LC9/l0;->b(LL8/m0;)LC9/S;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method static synthetic e(LC9/k0;)LC9/S;
    .locals 0

    .line 1
    invoke-static {p0}, LC9/k0;->d(LC9/k0;)LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final f()LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/k0;->b:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LC9/S;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public a(LD9/g;)LC9/B0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public b()LC9/N0;
    .locals 0

    .line 1
    sget-object p0, LC9/N0;->i:LC9/N0;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public getType()LC9/S;
    .locals 0

    .line 1
    invoke-direct {p0}, LC9/k0;->f()LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
