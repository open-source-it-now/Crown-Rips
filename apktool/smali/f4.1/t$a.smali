.class public final Lf4/t$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf4/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lf4/t$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;ILf4/t$b;Landroid/view/MotionEvent;)Lf4/t;
    .locals 7

    .line 1
    const-string v0, "eventName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventState"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    move v3, p2

    .line 15
    move-object v4, p3

    .line 16
    move-object v5, p4

    .line 17
    invoke-virtual/range {v1 .. v6}, Lf4/t$a;->b(Ljava/lang/String;ILf4/t$b;Landroid/view/MotionEvent;Ljava/util/List;)Lf4/t;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final b(Ljava/lang/String;ILf4/t$b;Landroid/view/MotionEvent;Ljava/util/List;)Lf4/t;
    .locals 8

    .line 1
    const-string p0, "eventName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "eventState"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lf4/t;->x()LM/e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, LM/e;->b()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lf4/t;

    .line 20
    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    new-instance p0, Lf4/t;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p0, v0}, Lf4/t;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    move-object v1, p0

    .line 30
    invoke-static {p4}, Ld3/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const-string p4, "assertNotNull(...)"

    .line 35
    .line 36
    invoke-static {p0, p4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    move-object v5, p0

    .line 40
    check-cast v5, Landroid/view/MotionEvent;

    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    move-object v2, p1

    .line 44
    move v3, p2

    .line 45
    move-object v4, p3

    .line 46
    move-object v7, p5

    .line 47
    invoke-static/range {v1 .. v7}, Lf4/t;->y(Lf4/t;Ljava/lang/String;ILf4/t$b;Landroid/view/MotionEvent;SLjava/util/List;)V

    .line 48
    .line 49
    .line 50
    return-object v1
.end method

.method public final c(Ljava/lang/String;ILf4/t$b;Landroid/view/MotionEvent;S)Lf4/t;
    .locals 8

    .line 1
    const-string p0, "eventName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "eventState"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lf4/t;->x()LM/e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, LM/e;->b()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lf4/t;

    .line 20
    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    new-instance p0, Lf4/t;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p0, v0}, Lf4/t;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    move-object v1, p0

    .line 30
    invoke-static {p4}, Ld3/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const-string p4, "assertNotNull(...)"

    .line 35
    .line 36
    invoke-static {p0, p4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    move-object v5, p0

    .line 40
    check-cast v5, Landroid/view/MotionEvent;

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    move-object v2, p1

    .line 44
    move v3, p2

    .line 45
    move-object v4, p3

    .line 46
    move v6, p5

    .line 47
    invoke-static/range {v1 .. v7}, Lf4/t;->y(Lf4/t;Ljava/lang/String;ILf4/t$b;Landroid/view/MotionEvent;SLjava/util/List;)V

    .line 48
    .line 49
    .line 50
    return-object v1
.end method
