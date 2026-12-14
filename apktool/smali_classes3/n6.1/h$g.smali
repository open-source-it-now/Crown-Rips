.class public final Ln6/h$g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/h;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Ln6/h;


# direct methods
.method public constructor <init>(Ln6/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln6/h$g;->a:Ln6/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object v0, p1, v0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    aget-object v2, p1, v1

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    aget-object v3, p1, v3

    .line 14
    .line 15
    const/4 v4, 0x3

    .line 16
    aget-object p1, p1, v4

    .line 17
    .line 18
    check-cast p1, Ljava/lang/String;

    .line 19
    .line 20
    check-cast v3, Ljava/util/List;

    .line 21
    .line 22
    check-cast v2, Ljava/util/List;

    .line 23
    .line 24
    check-cast v0, Ljava/util/List;

    .line 25
    .line 26
    iget-object v4, p0, Ln6/h$g;->a:Ln6/h;

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-static {v4, v5, v1, v5}, Ln6/h;->y(Ln6/h;Ln6/h$b;ILjava/lang/Object;)Landroid/os/Vibrator;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    if-nez v4, :cond_0

    .line 34
    .line 35
    iget-object p0, p0, Ln6/h$g;->a:Ln6/h;

    .line 36
    .line 37
    invoke-static {p0}, Ln6/h;->r(Ln6/h;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 42
    .line 43
    const/16 v7, 0x1e

    .line 44
    .line 45
    if-lt v6, v7, :cond_1

    .line 46
    .line 47
    iget-object v5, p0, Ln6/h$g;->a:Ln6/h;

    .line 48
    .line 49
    invoke-static {v5, v4, v0, v2, v3}, Ln6/h;->m(Ln6/h;Landroid/os/Vibrator;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Landroid/os/VibrationEffect;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    :cond_1
    iget-object p0, p0, Ln6/h$g;->a:Ln6/h;

    .line 54
    .line 55
    if-nez v5, :cond_2

    .line 56
    .line 57
    invoke-static {p0, p1}, Ln6/h;->q(Ln6/h;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-static {p1}, Landroid/os/VibrationEffect;->createPredefined(I)Landroid/os/VibrationEffect;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    const-string p1, "createPredefined(...)"

    .line 66
    .line 67
    invoke-static {v5, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    invoke-static {p0, v4, v5, v1}, Ln6/h;->o(Ln6/h;Landroid/os/Vibrator;Landroid/os/VibrationEffect;Z)V

    .line 71
    .line 72
    .line 73
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ln6/h$g;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
