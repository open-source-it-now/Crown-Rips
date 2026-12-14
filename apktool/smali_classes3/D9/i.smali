.class public final LD9/i;
.super LC9/d0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LG9/d;


# instance fields
.field private final b:LG9/b;

.field private final c:LD9/n;

.field private final d:LC9/M0;

.field private final e:LC9/r0;

.field private final f:Z

.field private final i:Z


# direct methods
.method public constructor <init>(LG9/b;LC9/M0;LC9/B0;LL8/m0;)V
    .locals 10

    const-string v0, "captureStatus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "projection"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeParameter"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v1, LD9/n;

    const/4 v6, 0x6

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v7}, LD9/n;-><init>(LC9/B0;Lkotlin/jvm/functions/Function0;LD9/n;LL8/m0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v8, 0x38

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v2, p1

    move-object v4, p2

    move-object v3, v1

    move-object v1, p0

    invoke-direct/range {v1 .. v9}, LD9/i;-><init>(LG9/b;LD9/n;LC9/M0;LC9/r0;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LG9/b;LD9/n;LC9/M0;LC9/r0;ZZ)V
    .locals 1

    const-string v0, "captureStatus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constructor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, LC9/d0;-><init>()V

    .line 4
    iput-object p1, p0, LD9/i;->b:LG9/b;

    .line 5
    iput-object p2, p0, LD9/i;->c:LD9/n;

    .line 6
    iput-object p3, p0, LD9/i;->d:LC9/M0;

    .line 7
    iput-object p4, p0, LD9/i;->e:LC9/r0;

    .line 8
    iput-boolean p5, p0, LD9/i;->f:Z

    .line 9
    iput-boolean p6, p0, LD9/i;->i:Z

    return-void
.end method

.method public synthetic constructor <init>(LG9/b;LD9/n;LC9/M0;LC9/r0;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_0

    .line 1
    sget-object p4, LC9/r0;->b:LC9/r0$a;

    invoke-virtual {p4}, LC9/r0$a;->k()LC9/r0;

    move-result-object p4

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p7, 0x10

    const/4 p8, 0x0

    if-eqz p4, :cond_1

    move v5, p8

    goto :goto_0

    :cond_1
    move v5, p5

    :goto_0
    and-int/lit8 p4, p7, 0x20

    if-eqz p4, :cond_2

    move v6, p8

    :goto_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    goto :goto_2

    :cond_2
    move v6, p6

    goto :goto_1

    .line 2
    :goto_2
    invoke-direct/range {v0 .. v6}, LD9/i;-><init>(LG9/b;LD9/n;LC9/M0;LC9/r0;ZZ)V

    return-void
.end method


# virtual methods
.method public J0()Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public K0()LC9/r0;
    .locals 0

    .line 1
    iget-object p0, p0, LD9/i;->e:LC9/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic L0()LC9/v0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LD9/i;->V0()LD9/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public M0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD9/i;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method public bridge synthetic N0(LD9/g;)LC9/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LD9/i;->Z0(LD9/g;)LD9/i;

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
    invoke-virtual {p0, p1}, LD9/i;->Y0(Z)LD9/i;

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
    invoke-virtual {p0, p1}, LD9/i;->Z0(LD9/g;)LD9/i;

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
    invoke-virtual {p0, p1}, LD9/i;->T0(LC9/r0;)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic S0(Z)LC9/d0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LD9/i;->Y0(Z)LD9/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public T0(LC9/r0;)LC9/d0;
    .locals 8

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LD9/i;

    .line 7
    .line 8
    iget-object v2, p0, LD9/i;->b:LG9/b;

    .line 9
    .line 10
    invoke-virtual {p0}, LD9/i;->V0()LD9/n;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    iget-object v4, p0, LD9/i;->d:LC9/M0;

    .line 15
    .line 16
    invoke-virtual {p0}, LD9/i;->M0()Z

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    iget-boolean v7, p0, LD9/i;->i:Z

    .line 21
    .line 22
    move-object v5, p1

    .line 23
    invoke-direct/range {v1 .. v7}, LD9/i;-><init>(LG9/b;LD9/n;LC9/M0;LC9/r0;ZZ)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method

.method public final U0()LG9/b;
    .locals 0

    .line 1
    iget-object p0, p0, LD9/i;->b:LG9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public V0()LD9/n;
    .locals 0

    .line 1
    iget-object p0, p0, LD9/i;->c:LD9/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final W0()LC9/M0;
    .locals 0

    .line 1
    iget-object p0, p0, LD9/i;->d:LC9/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final X0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD9/i;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public Y0(Z)LD9/i;
    .locals 9

    .line 1
    new-instance v0, LD9/i;

    .line 2
    .line 3
    iget-object v1, p0, LD9/i;->b:LG9/b;

    .line 4
    .line 5
    invoke-virtual {p0}, LD9/i;->V0()LD9/n;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, LD9/i;->d:LC9/M0;

    .line 10
    .line 11
    invoke-virtual {p0}, LD9/i;->K0()LC9/r0;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const/16 v7, 0x20

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    move v5, p1

    .line 20
    invoke-direct/range {v0 .. v8}, LD9/i;-><init>(LG9/b;LD9/n;LC9/M0;LC9/r0;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public Z0(LD9/g;)LD9/i;
    .locals 10

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, LD9/i;->b:LG9/b;

    .line 7
    .line 8
    invoke-virtual {p0}, LD9/i;->V0()LD9/n;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, LD9/n;->m(LD9/g;)LD9/n;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-object v0, p0, LD9/i;->d:LC9/M0;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LD9/g;->h(LG9/i;)LC9/S;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, LC9/S;->O0()LC9/M0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :goto_0
    move-object v4, p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    invoke-virtual {p0}, LD9/i;->K0()LC9/r0;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {p0}, LD9/i;->M0()Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    new-instance v1, LD9/i;

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    const/16 v8, 0x20

    .line 44
    .line 45
    const/4 v9, 0x0

    .line 46
    invoke-direct/range {v1 .. v9}, LD9/i;-><init>(LG9/b;LD9/n;LC9/M0;LC9/r0;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 47
    .line 48
    .line 49
    return-object v1
.end method

.method public p()Lv9/k;
    .locals 2

    .line 1
    sget-object p0, LE9/h;->b:LE9/h;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    new-array v0, v0, [Ljava/lang/String;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p0, v1, v0}, LE9/l;->a(LE9/h;Z[Ljava/lang/String;)LE9/g;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
