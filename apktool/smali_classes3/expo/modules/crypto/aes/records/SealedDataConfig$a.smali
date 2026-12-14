.class public final Lexpo/modules/crypto/aes/records/SealedDataConfig$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/crypto/aes/records/SealedDataConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/crypto/aes/records/SealedDataConfig$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v6, Lexpo/modules/crypto/aes/records/SealedDataConfig$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/crypto/aes/records/SealedDataConfig$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/crypto/aes/records/SealedDataConfig$a;->a:Lexpo/modules/crypto/aes/records/SealedDataConfig$a;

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
    sget-object v4, Lh8/u;->b:Lh8/p$a;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v1, "ivLength"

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
    const-string v1, "tagLength"

    .line 72
    .line 73
    const/4 v5, 0x1

    .line 74
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 75
    .line 76
    .line 77
    filled-new-array {v13, v0}, [Lh8/m;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    new-instance v4, Lh8/j;

    .line 82
    .line 83
    const-string v0, "component1"

    .line 84
    .line 85
    invoke-direct {v4, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 86
    .line 87
    .line 88
    new-instance v5, Lh8/j;

    .line 89
    .line 90
    const-string v0, "component2"

    .line 91
    .line 92
    invoke-direct {v5, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 93
    .line 94
    .line 95
    new-instance v6, Lh8/j;

    .line 96
    .line 97
    const-string v0, "copy"

    .line 98
    .line 99
    invoke-direct {v6, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 100
    .line 101
    .line 102
    new-instance v7, Lh8/j;

    .line 103
    .line 104
    const-string v0, "toString"

    .line 105
    .line 106
    invoke-direct {v7, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 107
    .line 108
    .line 109
    new-instance v8, Lh8/j;

    .line 110
    .line 111
    const-string v0, "hashCode"

    .line 112
    .line 113
    invoke-direct {v8, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 114
    .line 115
    .line 116
    new-instance v9, Lh8/j;

    .line 117
    .line 118
    const-string v0, "equals"

    .line 119
    .line 120
    invoke-direct {v9, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 121
    .line 122
    .line 123
    filled-new-array/range {v4 .. v9}, [Lh8/j;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    const/4 v5, 0x0

    .line 128
    const-class v1, Lexpo/modules/crypto/aes/records/SealedDataConfig;

    .line 129
    .line 130
    move-object v0, v10

    .line 131
    move-object v2, v11

    .line 132
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 133
    .line 134
    .line 135
    sput-object v0, Lexpo/modules/crypto/aes/records/SealedDataConfig$a;->b:Lh8/k;

    .line 136
    .line 137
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
    const-string p0, "null cannot be cast to non-null type expo.modules.crypto.aes.records.SealedDataConfig"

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
    check-cast p1, Lexpo/modules/crypto/aes/records/SealedDataConfig;

    .line 12
    .line 13
    invoke-virtual {p1}, Lexpo/modules/crypto/aes/records/SealedDataConfig;->getTagLength()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    :goto_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 23
    .line 24
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast p1, Lexpo/modules/crypto/aes/records/SealedDataConfig;

    .line 36
    .line 37
    invoke-virtual {p1}, Lexpo/modules/crypto/aes/records/SealedDataConfig;->getIvLength()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    goto :goto_0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 2

    .line 1
    const-string p0, "null cannot be cast to non-null type kotlin.Int"

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type expo.modules.crypto.aes.records.SealedDataConfig"

    .line 4
    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne p2, v1, :cond_0

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    check-cast p1, Lexpo/modules/crypto/aes/records/SealedDataConfig;

    .line 14
    .line 15
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p3, Ljava/lang/Integer;

    .line 19
    .line 20
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    iput p0, p1, Lexpo/modules/crypto/aes/records/SealedDataConfig;->tagLength:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 28
    .line 29
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_1
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast p1, Lexpo/modules/crypto/aes/records/SealedDataConfig;

    .line 41
    .line 42
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast p3, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    iput p0, p1, Lexpo/modules/crypto/aes/records/SealedDataConfig;->ivLength:I

    .line 52
    .line 53
    return-void
.end method
