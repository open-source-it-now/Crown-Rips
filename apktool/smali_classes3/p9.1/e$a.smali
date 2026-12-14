.class public final Lp9/e$a;
.super LC9/z;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/e;->g(LC9/E0;Z)LC9/E0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic d:Z


# direct methods
.method constructor <init>(LC9/E0;Z)V
    .locals 0

    .line 1
    iput-boolean p2, p0, Lp9/e$a;->d:Z

    .line 2
    .line 3
    invoke-direct {p0, p1}, LC9/z;-><init>(LC9/E0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lp9/e$a;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public e(LC9/S;)LC9/B0;
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LC9/z;->e(LC9/S;)LC9/B0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, LC9/S;->L0()LC9/v0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, LC9/v0;->q()LL8/h;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    instance-of v1, p1, LL8/m0;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    move-object v0, p1

    .line 26
    check-cast v0, LL8/m0;

    .line 27
    .line 28
    :cond_0
    invoke-static {p0, v0}, Lp9/e;->a(LC9/B0;LL8/m0;)LC9/B0;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    return-object v0
.end method
