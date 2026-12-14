.class public final LE9/i;
.super LC9/d0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final b:LC9/v0;

.field private final c:Lv9/k;

.field private final d:LE9/k;

.field private final e:Ljava/util/List;

.field private final f:Z

.field private final i:[Ljava/lang/String;

.field private final n:Ljava/lang/String;


# direct methods
.method public varargs constructor <init>(LC9/v0;Lv9/k;LE9/k;Ljava/util/List;Z[Ljava/lang/String;)V
    .locals 1

    const-string v0, "constructor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "memberScope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "formatParams"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, LC9/d0;-><init>()V

    .line 4
    iput-object p1, p0, LE9/i;->b:LC9/v0;

    .line 5
    iput-object p2, p0, LE9/i;->c:Lv9/k;

    .line 6
    iput-object p3, p0, LE9/i;->d:LE9/k;

    .line 7
    iput-object p4, p0, LE9/i;->e:Ljava/util/List;

    .line 8
    iput-boolean p5, p0, LE9/i;->f:Z

    .line 9
    iput-object p6, p0, LE9/i;->i:[Ljava/lang/String;

    .line 10
    sget-object p1, Lkotlin/jvm/internal/J;->a:Lkotlin/jvm/internal/J;

    invoke-virtual {p3}, LE9/k;->b()Ljava/lang/String;

    move-result-object p1

    array-length p2, p6

    invoke-static {p6, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    array-length p3, p2

    invoke-static {p2, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "format(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LE9/i;->n:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(LC9/v0;Lv9/k;LE9/k;Ljava/util/List;Z[Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_0

    .line 1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    move-result-object p4

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p7, 0x10

    if-eqz p4, :cond_1

    const/4 p5, 0x0

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v5, p5

    move-object v6, p6

    .line 2
    invoke-direct/range {v0 .. v6}, LE9/i;-><init>(LC9/v0;Lv9/k;LE9/k;Ljava/util/List;Z[Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public J0()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LE9/i;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public K0()LC9/r0;
    .locals 0

    .line 1
    sget-object p0, LC9/r0;->b:LC9/r0$a;

    .line 2
    .line 3
    invoke-virtual {p0}, LC9/r0$a;->k()LC9/r0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public L0()LC9/v0;
    .locals 0

    .line 1
    iget-object p0, p0, LE9/i;->b:LC9/v0;

    .line 2
    .line 3
    return-object p0
.end method

.method public M0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LE9/i;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method public bridge synthetic N0(LD9/g;)LC9/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE9/i;->W0(LD9/g;)LE9/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic P0(Z)LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE9/i;->S0(Z)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic Q0(LD9/g;)LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE9/i;->W0(LD9/g;)LE9/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic R0(LC9/r0;)LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE9/i;->T0(LC9/r0;)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public S0(Z)LC9/d0;
    .locals 7

    .line 1
    new-instance v0, LE9/i;

    .line 2
    .line 3
    invoke-virtual {p0}, LE9/i;->L0()LC9/v0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, LE9/i;->p()Lv9/k;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, LE9/i;->d:LE9/k;

    .line 12
    .line 13
    invoke-virtual {p0}, LE9/i;->J0()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    iget-object p0, p0, LE9/i;->i:[Ljava/lang/String;

    .line 18
    .line 19
    array-length v5, p0

    .line 20
    invoke-static {p0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    move-object v6, p0

    .line 25
    check-cast v6, [Ljava/lang/String;

    .line 26
    .line 27
    move v5, p1

    .line 28
    invoke-direct/range {v0 .. v6}, LE9/i;-><init>(LC9/v0;Lv9/k;LE9/k;Ljava/util/List;Z[Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public T0(LC9/r0;)LC9/d0;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final U0()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LE9/i;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final V0()LE9/k;
    .locals 0

    .line 1
    iget-object p0, p0, LE9/i;->d:LE9/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public W0(LD9/g;)LE9/i;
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

.method public final X0(Ljava/util/List;)LE9/i;
    .locals 8

    .line 1
    const-string v0, "newArguments"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LE9/i;

    .line 7
    .line 8
    invoke-virtual {p0}, LE9/i;->L0()LC9/v0;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0}, LE9/i;->p()Lv9/k;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-object v4, p0, LE9/i;->d:LE9/k;

    .line 17
    .line 18
    invoke-virtual {p0}, LE9/i;->M0()Z

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    iget-object p0, p0, LE9/i;->i:[Ljava/lang/String;

    .line 23
    .line 24
    array-length v0, p0

    .line 25
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    move-object v7, p0

    .line 30
    check-cast v7, [Ljava/lang/String;

    .line 31
    .line 32
    move-object v5, p1

    .line 33
    invoke-direct/range {v1 .. v7}, LE9/i;-><init>(LC9/v0;Lv9/k;LE9/k;Ljava/util/List;Z[Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public p()Lv9/k;
    .locals 0

    .line 1
    iget-object p0, p0, LE9/i;->c:Lv9/k;

    .line 2
    .line 3
    return-object p0
.end method
