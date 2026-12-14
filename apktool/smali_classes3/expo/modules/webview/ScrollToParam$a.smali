.class public final Lexpo/modules/webview/ScrollToParam$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/webview/ScrollToParam;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/webview/ScrollToParam$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .line 1
    new-instance v6, Lexpo/modules/webview/ScrollToParam$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/webview/ScrollToParam$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/webview/ScrollToParam$a;->a:Lexpo/modules/webview/ScrollToParam$a;

    .line 7
    .line 8
    new-instance v10, Lh8/k;

    .line 9
    .line 10
    new-instance v0, Lh8/h;

    .line 11
    .line 12
    const-class v1, Lq7/O;

    .line 13
    .line 14
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {v0, v1, v2}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    filled-new-array {v0}, [Lh8/h;

    .line 22
    .line 23
    .line 24
    move-result-object v11

    .line 25
    new-instance v0, Lh8/m;

    .line 26
    .line 27
    sget-object v2, Lh8/v;->a:Lh8/v;

    .line 28
    .line 29
    new-instance v1, Lh8/h;

    .line 30
    .line 31
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-class v12, Lk7/a;

    .line 36
    .line 37
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 38
    .line 39
    .line 40
    filled-new-array {v1}, [Lh8/h;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    sget-object v4, Lh8/u;->j:Lh8/p$a;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v1, "x"

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 53
    .line 54
    .line 55
    move-object v13, v0

    .line 56
    new-instance v0, Lh8/m;

    .line 57
    .line 58
    new-instance v1, Lh8/h;

    .line 59
    .line 60
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 65
    .line 66
    .line 67
    filled-new-array {v1}, [Lh8/h;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const-string v1, "y"

    .line 72
    .line 73
    const/4 v5, 0x1

    .line 74
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 75
    .line 76
    .line 77
    move-object v14, v0

    .line 78
    new-instance v0, Lh8/m;

    .line 79
    .line 80
    new-instance v1, Lh8/h;

    .line 81
    .line 82
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 87
    .line 88
    .line 89
    filled-new-array {v1}, [Lh8/h;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    sget-object v4, Lh8/u;->n:Lh8/p$a;

    .line 94
    .line 95
    const-string v1, "animated"

    .line 96
    .line 97
    const/4 v5, 0x2

    .line 98
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 99
    .line 100
    .line 101
    filled-new-array {v13, v14, v0}, [Lh8/m;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    new-instance v12, Lh8/j;

    .line 106
    .line 107
    const-string v0, "component1"

    .line 108
    .line 109
    invoke-direct {v12, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 110
    .line 111
    .line 112
    new-instance v13, Lh8/j;

    .line 113
    .line 114
    const-string v0, "component2"

    .line 115
    .line 116
    invoke-direct {v13, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 117
    .line 118
    .line 119
    new-instance v14, Lh8/j;

    .line 120
    .line 121
    const-string v0, "component3"

    .line 122
    .line 123
    invoke-direct {v14, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 124
    .line 125
    .line 126
    new-instance v15, Lh8/j;

    .line 127
    .line 128
    const-string v0, "copy"

    .line 129
    .line 130
    invoke-direct {v15, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 131
    .line 132
    .line 133
    new-instance v0, Lh8/j;

    .line 134
    .line 135
    const-string v1, "toString"

    .line 136
    .line 137
    invoke-direct {v0, v1, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 138
    .line 139
    .line 140
    new-instance v1, Lh8/j;

    .line 141
    .line 142
    const-string v4, "hashCode"

    .line 143
    .line 144
    invoke-direct {v1, v4, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 145
    .line 146
    .line 147
    new-instance v4, Lh8/j;

    .line 148
    .line 149
    const-string v5, "equals"

    .line 150
    .line 151
    invoke-direct {v4, v5, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 152
    .line 153
    .line 154
    move-object/from16 v16, v0

    .line 155
    .line 156
    move-object/from16 v17, v1

    .line 157
    .line 158
    move-object/from16 v18, v4

    .line 159
    .line 160
    filled-new-array/range {v12 .. v18}, [Lh8/j;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    const/4 v5, 0x0

    .line 165
    const-class v1, Lexpo/modules/webview/ScrollToParam;

    .line 166
    .line 167
    move-object v0, v10

    .line 168
    move-object v2, v11

    .line 169
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 170
    .line 171
    .line 172
    sput-object v0, Lexpo/modules/webview/ScrollToParam$a;->b:Lh8/k;

    .line 173
    .line 174
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.webview.ScrollToParam"

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-ne p2, v0, :cond_0

    .line 10
    .line 11
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast p1, Lexpo/modules/webview/ScrollToParam;

    .line 15
    .line 16
    invoke-virtual {p1}, Lexpo/modules/webview/ScrollToParam;->getAnimated()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 26
    .line 27
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    check-cast p1, Lexpo/modules/webview/ScrollToParam;

    .line 39
    .line 40
    invoke-virtual {p1}, Lexpo/modules/webview/ScrollToParam;->getY()D

    .line 41
    .line 42
    .line 43
    move-result-wide p0

    .line 44
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast p1, Lexpo/modules/webview/ScrollToParam;

    .line 53
    .line 54
    invoke-virtual {p1}, Lexpo/modules/webview/ScrollToParam;->getX()D

    .line 55
    .line 56
    .line 57
    move-result-wide p0

    .line 58
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 2

    .line 1
    const-string p0, "null cannot be cast to non-null type kotlin.Double"

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type expo.modules.webview.ScrollToParam"

    .line 4
    .line 5
    if-eqz p2, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p2, v1, :cond_1

    .line 9
    .line 10
    const/4 p0, 0x2

    .line 11
    if-ne p2, p0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast p1, Lexpo/modules/webview/ScrollToParam;

    .line 17
    .line 18
    const-string p0, "null cannot be cast to non-null type kotlin.Boolean"

    .line 19
    .line 20
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p3, Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    iput-boolean p0, p1, Lexpo/modules/webview/ScrollToParam;->animated:Z

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 33
    .line 34
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_1
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast p1, Lexpo/modules/webview/ScrollToParam;

    .line 46
    .line 47
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast p3, Ljava/lang/Double;

    .line 51
    .line 52
    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    .line 53
    .line 54
    .line 55
    move-result-wide p2

    .line 56
    iput-wide p2, p1, Lexpo/modules/webview/ScrollToParam;->y:D

    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast p1, Lexpo/modules/webview/ScrollToParam;

    .line 63
    .line 64
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    check-cast p3, Ljava/lang/Double;

    .line 68
    .line 69
    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    .line 70
    .line 71
    .line 72
    move-result-wide p2

    .line 73
    iput-wide p2, p1, Lexpo/modules/webview/ScrollToParam;->x:D

    .line 74
    .line 75
    return-void
.end method
