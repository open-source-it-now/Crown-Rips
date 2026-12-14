.class public final LC9/y;
.super LC9/A;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LC9/w;
.implements LG9/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC9/y$a;
    }
.end annotation


# static fields
.field public static final d:LC9/y$a;


# instance fields
.field private final b:LC9/d0;

.field private final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC9/y$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC9/y$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC9/y;->d:LC9/y$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(LC9/d0;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, LC9/A;-><init>()V

    .line 3
    iput-object p1, p0, LC9/y;->b:LC9/d0;

    .line 4
    iput-boolean p2, p0, LC9/y;->c:Z

    return-void
.end method

.method public synthetic constructor <init>(LC9/d0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LC9/y;-><init>(LC9/d0;Z)V

    return-void
.end method


# virtual methods
.method public M0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public bridge synthetic P0(Z)LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/y;->S0(Z)LC9/d0;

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
    invoke-virtual {p0, p1}, LC9/y;->T0(LC9/r0;)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public S0(Z)LC9/d0;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LC9/y;->U0()LC9/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, LC9/d0;->S0(Z)LC9/d0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    return-object p0
.end method

.method public T0(LC9/r0;)LC9/d0;
    .locals 2

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/y;

    .line 7
    .line 8
    invoke-virtual {p0}, LC9/y;->U0()LC9/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, p1}, LC9/d0;->T0(LC9/r0;)LC9/d0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-boolean p0, p0, LC9/y;->c:Z

    .line 17
    .line 18
    invoke-direct {v0, p1, p0}, LC9/y;-><init>(LC9/d0;Z)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method protected U0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/y;->b:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic W0(LC9/d0;)LC9/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/y;->Y0(LC9/d0;)LC9/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final X0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/y;->b:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public Y0(LC9/d0;)LC9/y;
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/y;

    .line 7
    .line 8
    iget-boolean p0, p0, LC9/y;->c:Z

    .line 9
    .line 10
    invoke-direct {v0, p1, p0}, LC9/y;-><init>(LC9/d0;Z)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LC9/y;->U0()LC9/d0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p0, " & Any"

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public x(LC9/S;)LC9/S;
    .locals 1

    .line 1
    const-string v0, "replacement"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC9/S;->O0()LC9/M0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-boolean p0, p0, LC9/y;->c:Z

    .line 11
    .line 12
    invoke-static {p1, p0}, LC9/h0;->e(LC9/M0;Z)LC9/M0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public y0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LC9/y;->U0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LC9/S;->L0()LC9/v0;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LC9/y;->U0()LC9/d0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, LC9/S;->L0()LC9/v0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, LC9/v0;->q()LL8/h;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    instance-of p0, p0, LL8/m0;

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method
