.class public final Lexpo/modules/crypto/aes/records/CiphertextOptions$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/crypto/aes/records/CiphertextOptions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/crypto/aes/records/CiphertextOptions$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v6, Lexpo/modules/crypto/aes/records/CiphertextOptions$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/crypto/aes/records/CiphertextOptions$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/crypto/aes/records/CiphertextOptions$a;->a:Lexpo/modules/crypto/aes/records/CiphertextOptions$a;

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
    sget-object v4, Lh8/u;->n:Lh8/p$a;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v1, "includeTag"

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
    const/4 v1, 0x0

    .line 72
    const/4 v4, 0x0

    .line 73
    const-class v5, Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 74
    .line 75
    invoke-static {v5, v1, v4}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    const-string v1, "outputFormat"

    .line 80
    .line 81
    const/4 v5, 0x1

    .line 82
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 83
    .line 84
    .line 85
    filled-new-array {v13, v0}, [Lh8/m;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    new-instance v4, Lh8/j;

    .line 90
    .line 91
    const-string v0, "component1"

    .line 92
    .line 93
    invoke-direct {v4, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 94
    .line 95
    .line 96
    new-instance v5, Lh8/j;

    .line 97
    .line 98
    const-string v0, "component2"

    .line 99
    .line 100
    invoke-direct {v5, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 101
    .line 102
    .line 103
    new-instance v6, Lh8/j;

    .line 104
    .line 105
    const-string v0, "copy"

    .line 106
    .line 107
    invoke-direct {v6, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 108
    .line 109
    .line 110
    new-instance v7, Lh8/j;

    .line 111
    .line 112
    const-string v0, "toString"

    .line 113
    .line 114
    invoke-direct {v7, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 115
    .line 116
    .line 117
    new-instance v8, Lh8/j;

    .line 118
    .line 119
    const-string v0, "hashCode"

    .line 120
    .line 121
    invoke-direct {v8, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 122
    .line 123
    .line 124
    new-instance v9, Lh8/j;

    .line 125
    .line 126
    const-string v0, "equals"

    .line 127
    .line 128
    invoke-direct {v9, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 129
    .line 130
    .line 131
    filled-new-array/range {v4 .. v9}, [Lh8/j;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    const/4 v5, 0x0

    .line 136
    const-class v1, Lexpo/modules/crypto/aes/records/CiphertextOptions;

    .line 137
    .line 138
    move-object v0, v10

    .line 139
    move-object v2, v11

    .line 140
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 141
    .line 142
    .line 143
    sput-object v0, Lexpo/modules/crypto/aes/records/CiphertextOptions$a;->b:Lh8/k;

    .line 144
    .line 145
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
    const-string p0, "null cannot be cast to non-null type expo.modules.crypto.aes.records.CiphertextOptions"

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Lexpo/modules/crypto/aes/records/CiphertextOptions;

    .line 12
    .line 13
    invoke-virtual {p1}, Lexpo/modules/crypto/aes/records/CiphertextOptions;->getOutputFormat()Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 19
    .line 20
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast p1, Lexpo/modules/crypto/aes/records/CiphertextOptions;

    .line 32
    .line 33
    invoke-virtual {p1}, Lexpo/modules/crypto/aes/records/CiphertextOptions;->getIncludeTag()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.crypto.aes.records.CiphertextOptions"

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Lexpo/modules/crypto/aes/records/CiphertextOptions;

    .line 12
    .line 13
    const-string p0, "null cannot be cast to non-null type expo.modules.crypto.aes.enums.DataFormat"

    .line 14
    .line 15
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p3, Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 19
    .line 20
    iput-object p3, p1, Lexpo/modules/crypto/aes/records/CiphertextOptions;->outputFormat:Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 24
    .line 25
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast p1, Lexpo/modules/crypto/aes/records/CiphertextOptions;

    .line 37
    .line 38
    const-string p0, "null cannot be cast to non-null type kotlin.Boolean"

    .line 39
    .line 40
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast p3, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    iput-boolean p0, p1, Lexpo/modules/crypto/aes/records/CiphertextOptions;->includeTag:Z

    .line 50
    .line 51
    return-void
.end method
