.class public final Lexpo/modules/crypto/aes/records/DecryptOptions$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/crypto/aes/records/DecryptOptions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/crypto/aes/records/DecryptOptions$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v6, Lexpo/modules/crypto/aes/records/DecryptOptions$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/crypto/aes/records/DecryptOptions$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/crypto/aes/records/DecryptOptions$a;->a:Lexpo/modules/crypto/aes/records/DecryptOptions$a;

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
    const-class v1, Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 45
    .line 46
    const/4 v13, 0x0

    .line 47
    const/4 v14, 0x0

    .line 48
    invoke-static {v1, v13, v14}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const/4 v8, 0x1

    .line 53
    const/4 v9, 0x0

    .line 54
    const-string v1, "output"

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 59
    .line 60
    .line 61
    move-object v15, v0

    .line 62
    new-instance v0, Lh8/m;

    .line 63
    .line 64
    new-instance v1, Lh8/h;

    .line 65
    .line 66
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 71
    .line 72
    .line 73
    filled-new-array {v1}, [Lh8/h;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const-class v1, [B

    .line 78
    .line 79
    invoke-static {v1, v13, v14}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const/4 v4, 0x2

    .line 84
    new-array v4, v4, [Lh8/p;

    .line 85
    .line 86
    aput-object v1, v4, v13

    .line 87
    .line 88
    sget-object v1, Lh8/u;->l:Lh8/p$a;

    .line 89
    .line 90
    const/4 v5, 0x1

    .line 91
    aput-object v1, v4, v5

    .line 92
    .line 93
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const-class v4, Lexpo/modules/kotlin/types/Either;

    .line 98
    .line 99
    invoke-static {v4, v5, v1, v14}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    const-string v1, "additionalData"

    .line 104
    .line 105
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 106
    .line 107
    .line 108
    filled-new-array {v15, v0}, [Lh8/m;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    sget-object v4, Lh8/i;->c:[Lh8/j;

    .line 113
    .line 114
    const/4 v5, 0x0

    .line 115
    const-class v1, Lexpo/modules/crypto/aes/records/DecryptOptions;

    .line 116
    .line 117
    move-object v0, v10

    .line 118
    move-object v2, v11

    .line 119
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 120
    .line 121
    .line 122
    sput-object v0, Lexpo/modules/crypto/aes/records/DecryptOptions$a;->b:Lh8/k;

    .line 123
    .line 124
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
    const-string p0, "null cannot be cast to non-null type expo.modules.crypto.aes.records.DecryptOptions"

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
    check-cast p1, Lexpo/modules/crypto/aes/records/DecryptOptions;

    .line 12
    .line 13
    invoke-virtual {p1}, Lexpo/modules/crypto/aes/records/DecryptOptions;->getAdditionalData()Lexpo/modules/kotlin/types/Either;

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
    check-cast p1, Lexpo/modules/crypto/aes/records/DecryptOptions;

    .line 32
    .line 33
    invoke-virtual {p1}, Lexpo/modules/crypto/aes/records/DecryptOptions;->getOutput()Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.crypto.aes.records.DecryptOptions"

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
    check-cast p1, Lexpo/modules/crypto/aes/records/DecryptOptions;

    .line 12
    .line 13
    check-cast p3, Lexpo/modules/kotlin/types/Either;

    .line 14
    .line 15
    iput-object p3, p1, Lexpo/modules/crypto/aes/records/DecryptOptions;->additionalData:Lexpo/modules/kotlin/types/Either;

    .line 16
    .line 17
    return-void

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
    check-cast p1, Lexpo/modules/crypto/aes/records/DecryptOptions;

    .line 32
    .line 33
    const-string p0, "null cannot be cast to non-null type expo.modules.crypto.aes.enums.DataFormat"

    .line 34
    .line 35
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    check-cast p3, Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 39
    .line 40
    iput-object p3, p1, Lexpo/modules/crypto/aes/records/DecryptOptions;->output:Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 41
    .line 42
    return-void
.end method
