.class public final Lf4/w$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf4/w;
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
    invoke-direct {p0}, Lf4/w$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(IILf4/y;Landroid/view/MotionEvent;JFFLf4/x;)Lf4/w;
    .locals 10

    .line 1
    const-string p0, "touchEventCoalescingKeyHelper"

    .line 2
    .line 3
    move-object/from16 v9, p9

    .line 4
    .line 5
    invoke-static {v9, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lf4/w;->v()LM/e;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, LM/e;->b()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lf4/w;

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    new-instance p0, Lf4/w;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-direct {p0, v0}, Lf4/w;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    move-object v0, p0

    .line 27
    invoke-static {p4}, Ld3/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string p4, "assertNotNull(...)"

    .line 32
    .line 33
    invoke-static {p0, p4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    move-object v4, p0

    .line 37
    check-cast v4, Landroid/view/MotionEvent;

    .line 38
    .line 39
    move v1, p1

    .line 40
    move v2, p2

    .line 41
    move-object v3, p3

    .line 42
    move-wide v5, p5

    .line 43
    move/from16 v7, p7

    .line 44
    .line 45
    move/from16 v8, p8

    .line 46
    .line 47
    invoke-static/range {v0 .. v9}, Lf4/w;->w(Lf4/w;IILf4/y;Landroid/view/MotionEvent;JFFLf4/x;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method
