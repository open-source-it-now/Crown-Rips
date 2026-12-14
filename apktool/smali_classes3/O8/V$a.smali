.class public final LO8/V$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO8/V;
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
    invoke-direct {p0}, LO8/V$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL8/a;LL8/t0;ILM8/h;Lk9/f;LC9/S;ZZZLC9/S;LL8/h0;Lkotlin/jvm/functions/Function0;)LO8/V;
    .locals 13

    .line 1
    const-string p0, "containingDeclaration"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "annotations"

    .line 7
    .line 8
    move-object/from16 v4, p4

    .line 9
    .line 10
    invoke-static {v4, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p0, "name"

    .line 14
    .line 15
    move-object/from16 v5, p5

    .line 16
    .line 17
    invoke-static {v5, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p0, "outType"

    .line 21
    .line 22
    move-object/from16 v6, p6

    .line 23
    .line 24
    invoke-static {v6, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p0, "source"

    .line 28
    .line 29
    move-object/from16 v11, p11

    .line 30
    .line 31
    invoke-static {v11, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    if-nez p12, :cond_0

    .line 35
    .line 36
    new-instance v0, LO8/V;

    .line 37
    .line 38
    move-object v1, p1

    .line 39
    move-object v2, p2

    .line 40
    move/from16 v3, p3

    .line 41
    .line 42
    move/from16 v7, p7

    .line 43
    .line 44
    move/from16 v8, p8

    .line 45
    .line 46
    move/from16 v9, p9

    .line 47
    .line 48
    move-object/from16 v10, p10

    .line 49
    .line 50
    invoke-direct/range {v0 .. v11}, LO8/V;-><init>(LL8/a;LL8/t0;ILM8/h;Lk9/f;LC9/S;ZZZLC9/S;LL8/h0;)V

    .line 51
    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_0
    new-instance v0, LO8/V$b;

    .line 55
    .line 56
    move-object v1, p1

    .line 57
    move-object v2, p2

    .line 58
    move/from16 v3, p3

    .line 59
    .line 60
    move-object/from16 v4, p4

    .line 61
    .line 62
    move-object/from16 v5, p5

    .line 63
    .line 64
    move-object/from16 v6, p6

    .line 65
    .line 66
    move/from16 v7, p7

    .line 67
    .line 68
    move/from16 v8, p8

    .line 69
    .line 70
    move/from16 v9, p9

    .line 71
    .line 72
    move-object/from16 v10, p10

    .line 73
    .line 74
    move-object/from16 v11, p11

    .line 75
    .line 76
    move-object/from16 v12, p12

    .line 77
    .line 78
    invoke-direct/range {v0 .. v12}, LO8/V$b;-><init>(LL8/a;LL8/t0;ILM8/h;Lk9/f;LC9/S;ZZZLC9/S;LL8/h0;Lkotlin/jvm/functions/Function0;)V

    .line 79
    .line 80
    .line 81
    return-object v0
.end method
