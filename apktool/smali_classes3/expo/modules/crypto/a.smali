.class public final Lexpo/modules/crypto/a;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/crypto/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Lexpo/modules/crypto/a;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lexpo/modules/crypto/DigestAlgorithm;",
        "algorithm",
        "",
        "data",
        "Lexpo/modules/crypto/DigestOptions;",
        "options",
        "s",
        "(Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;",
        "Lp7/j;",
        "output",
        "",
        "r",
        "(Lexpo/modules/crypto/DigestAlgorithm;Lp7/j;Lp7/j;)V",
        "typedArray",
        "u",
        "(Lp7/j;)V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Ljava/security/SecureRandom;",
        "d",
        "Lkotlin/Lazy;",
        "v",
        "()Ljava/security/SecureRandom;",
        "secureRandom",
        "expo-crypto_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final d:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LG6/a;

    .line 5
    .line 6
    invoke-direct {v0}, LG6/a;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lexpo/modules/crypto/a;->d:Lkotlin/Lazy;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic m()Ljava/security/SecureRandom;
    .locals 1

    .line 1
    invoke-static {}, Lexpo/modules/crypto/a;->w()Ljava/security/SecureRandom;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic n(B)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/crypto/a;->t(B)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(Lexpo/modules/crypto/a;Lexpo/modules/crypto/DigestAlgorithm;Lp7/j;Lp7/j;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lexpo/modules/crypto/a;->r(Lexpo/modules/crypto/DigestAlgorithm;Lp7/j;Lp7/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic p(Lexpo/modules/crypto/a;Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lexpo/modules/crypto/a;->s(Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(Lexpo/modules/crypto/a;Lp7/j;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/crypto/a;->u(Lp7/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final r(Lexpo/modules/crypto/DigestAlgorithm;Lp7/j;Lp7/j;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lexpo/modules/crypto/DigestAlgorithm;->getValue()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p3}, Lp7/j;->toDirectBuffer()Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Ljava/security/MessageDigest;->update(Ljava/nio/ByteBuffer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/security/MessageDigest;->digest()[B

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string p1, "digest(...)"

    .line 21
    .line 22
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    array-length p1, p0

    .line 26
    invoke-interface {p2}, Lp7/j;->d()I

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 p3, 0x0

    .line 35
    invoke-interface {p2, p0, p3, p1}, Lp7/j;->write([BII)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private final s(Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;
    .locals 9

    .line 1
    invoke-virtual {p1}, Lexpo/modules/crypto/DigestAlgorithm;->getValue()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string p2, "getBytes(...)"

    .line 16
    .line 17
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/security/MessageDigest;->digest()[B

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string p0, "digest(...)"

    .line 28
    .line 29
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p3}, Lexpo/modules/crypto/DigestOptions;->getEncoding()Lexpo/modules/crypto/DigestOptions$Encoding;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    sget-object p1, Lexpo/modules/crypto/a$a;->a:[I

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    aget p0, p1, p0

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    const/4 p2, 0x2

    .line 46
    if-eq p0, p1, :cond_1

    .line 47
    .line 48
    if-ne p0, p2, :cond_0

    .line 49
    .line 50
    new-instance v6, LG6/b;

    .line 51
    .line 52
    invoke-direct {v6}, LG6/b;-><init>()V

    .line 53
    .line 54
    .line 55
    const/16 v7, 0x1e

    .line 56
    .line 57
    const/4 v8, 0x0

    .line 58
    const-string v1, ""

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    const/4 v3, 0x0

    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    invoke-static/range {v0 .. v8}, Lkotlin/collections/j;->h0([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_0
    new-instance p0, Ll8/k;

    .line 70
    .line 71
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :cond_1
    invoke-static {v0, p2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    return-object p0
.end method

.method private static final t(B)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    add-int/lit16 p0, p0, 0x100

    .line 4
    .line 5
    const/16 v0, 0x10

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/text/CharsKt;->checkRadix(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {p0, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "toString(...)"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string v0, "substring(...)"

    .line 26
    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method private final u(Lp7/j;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Lp7/j;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [B

    .line 6
    .line 7
    invoke-direct {p0}, Lexpo/modules/crypto/a;->v()Ljava/security/SecureRandom;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    invoke-interface {p1}, Lp7/j;->d()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-interface {p1, v0, p0, v1}, Lp7/j;->write([BII)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private final v()Ljava/security/SecureRandom;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/crypto/a;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/security/SecureRandom;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final w()Ljava/security/SecureRandom;
    .locals 1

    .line 1
    new-instance v0, Ljava/security/SecureRandom;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-class v2, Ljava/lang/Object;

    .line 4
    .line 5
    const-class v3, Lkotlin/Unit;

    .line 6
    .line 7
    const-class v4, Lexpo/modules/crypto/DigestOptions;

    .line 8
    .line 9
    const-class v5, Ljava/lang/String;

    .line 10
    .line 11
    const-class v6, Lp7/j;

    .line 12
    .line 13
    const-class v7, Lexpo/modules/crypto/DigestAlgorithm;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v8, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, ".ModuleDefinition"

    .line 28
    .line 29
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v8, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v9, "["

    .line 42
    .line 43
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v9, "ExpoModulesCore"

    .line 47
    .line 48
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v9, "] "

    .line 52
    .line 53
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, Lz0/a;->b(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :try_start_0
    new-instance v8, Lh7/d;

    .line 67
    .line 68
    invoke-direct {v8, v1}, Lh7/d;-><init>(Lh7/c;)V

    .line 69
    .line 70
    .line 71
    const-string v0, "ExpoCrypto"

    .line 72
    .line 73
    invoke-virtual {v8, v0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string v9, "digestString"

    .line 77
    .line 78
    invoke-virtual {v8}, Li7/f;->m()Lq7/W;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 83
    .line 84
    new-instance v11, Lkotlin/Pair;

    .line 85
    .line 86
    invoke-static {v7}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 87
    .line 88
    .line 89
    move-result-object v12

    .line 90
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 91
    .line 92
    invoke-direct {v11, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_a

    .line 104
    .line 105
    const/4 v11, 0x0

    .line 106
    const/4 v12, 0x0

    .line 107
    if-eqz v0, :cond_0

    .line 108
    .line 109
    move-object v13, v0

    .line 110
    goto :goto_2

    .line 111
    :cond_0
    :try_start_1
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 112
    .line 113
    invoke-static {v7, v11, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    sget-object v13, Lexpo/modules/crypto/a$g;->a:Lexpo/modules/crypto/a$g;

    .line 122
    .line 123
    new-instance v14, Lr7/d;

    .line 124
    .line 125
    invoke-direct {v14, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 132
    goto :goto_0

    .line 133
    :catchall_0
    move-exception v0

    .line 134
    :try_start_2
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    .line 135
    .line 136
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    :goto_0
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    if-eqz v13, :cond_1

    .line 149
    .line 150
    move-object v0, v12

    .line 151
    :cond_1
    check-cast v0, Lr7/d;

    .line 152
    .line 153
    if-eqz v0, :cond_2

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_2
    invoke-static {v7}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    :goto_1
    new-instance v13, Lq7/b;

    .line 165
    .line 166
    invoke-direct {v13, v0, v10}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 167
    .line 168
    .line 169
    :goto_2
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 170
    .line 171
    new-instance v14, Lkotlin/Pair;

    .line 172
    .line 173
    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 174
    .line 175
    .line 176
    move-result-object v15

    .line 177
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 178
    .line 179
    invoke-direct {v14, v15, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    check-cast v0, Lq7/b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_a

    .line 191
    .line 192
    if-eqz v0, :cond_3

    .line 193
    .line 194
    move-object v12, v0

    .line 195
    goto :goto_5

    .line 196
    :cond_3
    :try_start_3
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 197
    .line 198
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 199
    .line 200
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    sget-object v12, Lexpo/modules/crypto/a$h;->a:Lexpo/modules/crypto/a$h;

    .line 205
    .line 206
    new-instance v14, Lr7/d;

    .line 207
    .line 208
    invoke-direct {v14, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 209
    .line 210
    .line 211
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 215
    goto :goto_3

    .line 216
    :catchall_1
    move-exception v0

    .line 217
    :try_start_4
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    .line 218
    .line 219
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    :goto_3
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v12

    .line 231
    if-eqz v12, :cond_4

    .line 232
    .line 233
    const/4 v0, 0x0

    .line 234
    :cond_4
    check-cast v0, Lr7/d;

    .line 235
    .line 236
    if-eqz v0, :cond_5

    .line 237
    .line 238
    goto :goto_4

    .line 239
    :cond_5
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    :goto_4
    new-instance v12, Lq7/b;

    .line 248
    .line 249
    invoke-direct {v12, v0, v10}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 250
    .line 251
    .line 252
    :goto_5
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 253
    .line 254
    new-instance v14, Lkotlin/Pair;

    .line 255
    .line 256
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 257
    .line 258
    .line 259
    move-result-object v15

    .line 260
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 261
    .line 262
    invoke-direct {v14, v15, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Lq7/b;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_a

    .line 274
    .line 275
    if-eqz v0, :cond_6

    .line 276
    .line 277
    goto :goto_8

    .line 278
    :cond_6
    :try_start_5
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 279
    .line 280
    sget-object v0, Lexpo/modules/crypto/DigestOptions$a;->b:Lh8/k;

    .line 281
    .line 282
    const/4 v11, 0x0

    .line 283
    invoke-static {v4, v11, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    sget-object v11, Lexpo/modules/crypto/a$i;->a:Lexpo/modules/crypto/a$i;

    .line 292
    .line 293
    new-instance v14, Lr7/d;

    .line 294
    .line 295
    invoke-direct {v14, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 296
    .line 297
    .line 298
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 302
    goto :goto_6

    .line 303
    :catchall_2
    move-exception v0

    .line 304
    :try_start_6
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    .line 305
    .line 306
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    :goto_6
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v11

    .line 318
    if-eqz v11, :cond_7

    .line 319
    .line 320
    const/4 v0, 0x0

    .line 321
    :cond_7
    check-cast v0, Lr7/d;

    .line 322
    .line 323
    if-eqz v0, :cond_8

    .line 324
    .line 325
    goto :goto_7

    .line 326
    :cond_8
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    :goto_7
    new-instance v11, Lq7/b;

    .line 335
    .line 336
    invoke-direct {v11, v0, v10}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 337
    .line 338
    .line 339
    move-object v0, v11

    .line 340
    :goto_8
    filled-new-array {v13, v12, v0}, [Lq7/b;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    sget-object v10, Lq7/U;->a:Lq7/U;

    .line 345
    .line 346
    invoke-virtual {v10}, Lq7/U;->a()Ljava/util/Map;

    .line 347
    .line 348
    .line 349
    move-result-object v11

    .line 350
    invoke-interface {v11, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v11

    .line 354
    check-cast v11, Lq7/S;

    .line 355
    .line 356
    if-eqz v11, :cond_9

    .line 357
    .line 358
    goto :goto_9

    .line 359
    :cond_9
    invoke-static {v5}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 360
    .line 361
    .line 362
    move-result-object v11

    .line 363
    if-nez v11, :cond_a

    .line 364
    .line 365
    const/4 v12, 0x0

    .line 366
    invoke-static {v5, v12}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 367
    .line 368
    .line 369
    move-result-object v11

    .line 370
    :cond_a
    new-instance v12, Lq7/S;

    .line 371
    .line 372
    invoke-direct {v12, v11}, Lq7/S;-><init>(Lq7/G;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v10}, Lq7/U;->a()Ljava/util/Map;

    .line 376
    .line 377
    .line 378
    move-result-object v10

    .line 379
    invoke-interface {v10, v5, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-object v11, v12

    .line 383
    :goto_9
    new-instance v10, Lexpo/modules/crypto/a$j;

    .line 384
    .line 385
    invoke-direct {v10, v1}, Lexpo/modules/crypto/a$j;-><init>(Lexpo/modules/crypto/a;)V

    .line 386
    .line 387
    .line 388
    new-instance v12, Le7/r;

    .line 389
    .line 390
    invoke-direct {v12, v9, v0, v11, v10}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v8}, Li7/f;->p()Ljava/util/Map;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-interface {v0, v9, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    const-string v9, "digestStringAsync"

    .line 401
    .line 402
    invoke-virtual {v8}, Li7/f;->m()Lq7/W;

    .line 403
    .line 404
    .line 405
    move-result-object v10

    .line 406
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 407
    .line 408
    new-instance v11, Lkotlin/Pair;

    .line 409
    .line 410
    invoke-static {v7}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 411
    .line 412
    .line 413
    move-result-object v12

    .line 414
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 415
    .line 416
    invoke-direct {v11, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    check-cast v0, Lq7/b;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_a

    .line 428
    .line 429
    if-eqz v0, :cond_b

    .line 430
    .line 431
    move-object v11, v0

    .line 432
    goto :goto_c

    .line 433
    :cond_b
    :try_start_7
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 434
    .line 435
    const/4 v11, 0x0

    .line 436
    const/4 v12, 0x0

    .line 437
    invoke-static {v7, v11, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    sget-object v11, Lexpo/modules/crypto/a$b;->a:Lexpo/modules/crypto/a$b;

    .line 446
    .line 447
    new-instance v12, Lr7/d;

    .line 448
    .line 449
    invoke-direct {v12, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 450
    .line 451
    .line 452
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 456
    goto :goto_a

    .line 457
    :catchall_3
    move-exception v0

    .line 458
    :try_start_8
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    .line 459
    .line 460
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    :goto_a
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v11

    .line 472
    if-eqz v11, :cond_c

    .line 473
    .line 474
    const/4 v0, 0x0

    .line 475
    :cond_c
    check-cast v0, Lr7/d;

    .line 476
    .line 477
    if-eqz v0, :cond_d

    .line 478
    .line 479
    goto :goto_b

    .line 480
    :cond_d
    invoke-static {v7}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    :goto_b
    new-instance v11, Lq7/b;

    .line 489
    .line 490
    invoke-direct {v11, v0, v10}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 491
    .line 492
    .line 493
    :goto_c
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 494
    .line 495
    new-instance v12, Lkotlin/Pair;

    .line 496
    .line 497
    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 498
    .line 499
    .line 500
    move-result-object v13

    .line 501
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 502
    .line 503
    invoke-direct {v12, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 504
    .line 505
    .line 506
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    check-cast v0, Lq7/b;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_a

    .line 515
    .line 516
    if-eqz v0, :cond_e

    .line 517
    .line 518
    move-object v12, v0

    .line 519
    goto :goto_f

    .line 520
    :cond_e
    :try_start_9
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 521
    .line 522
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 523
    .line 524
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 525
    .line 526
    .line 527
    move-result-object v0

    .line 528
    sget-object v12, Lexpo/modules/crypto/a$c;->a:Lexpo/modules/crypto/a$c;

    .line 529
    .line 530
    new-instance v13, Lr7/d;

    .line 531
    .line 532
    invoke-direct {v13, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 533
    .line 534
    .line 535
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 539
    goto :goto_d

    .line 540
    :catchall_4
    move-exception v0

    .line 541
    :try_start_a
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    .line 542
    .line 543
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    :goto_d
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result v12

    .line 555
    if-eqz v12, :cond_f

    .line 556
    .line 557
    const/4 v0, 0x0

    .line 558
    :cond_f
    check-cast v0, Lr7/d;

    .line 559
    .line 560
    if-eqz v0, :cond_10

    .line 561
    .line 562
    goto :goto_e

    .line 563
    :cond_10
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 568
    .line 569
    .line 570
    move-result-object v0

    .line 571
    :goto_e
    new-instance v12, Lq7/b;

    .line 572
    .line 573
    invoke-direct {v12, v0, v10}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 574
    .line 575
    .line 576
    :goto_f
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 577
    .line 578
    new-instance v13, Lkotlin/Pair;

    .line 579
    .line 580
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 581
    .line 582
    .line 583
    move-result-object v14

    .line 584
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 585
    .line 586
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    check-cast v0, Lq7/b;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_a

    .line 598
    .line 599
    if-eqz v0, :cond_11

    .line 600
    .line 601
    goto :goto_12

    .line 602
    :cond_11
    :try_start_b
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 603
    .line 604
    sget-object v0, Lexpo/modules/crypto/DigestOptions$a;->b:Lh8/k;

    .line 605
    .line 606
    const/4 v13, 0x0

    .line 607
    invoke-static {v4, v13, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 612
    .line 613
    .line 614
    move-result-object v0

    .line 615
    sget-object v13, Lexpo/modules/crypto/a$d;->a:Lexpo/modules/crypto/a$d;

    .line 616
    .line 617
    new-instance v14, Lr7/d;

    .line 618
    .line 619
    invoke-direct {v14, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 620
    .line 621
    .line 622
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 623
    .line 624
    .line 625
    move-result-object v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 626
    goto :goto_10

    .line 627
    :catchall_5
    move-exception v0

    .line 628
    :try_start_c
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    .line 629
    .line 630
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v0

    .line 634
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    :goto_10
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 639
    .line 640
    .line 641
    move-result v13

    .line 642
    if-eqz v13, :cond_12

    .line 643
    .line 644
    const/4 v0, 0x0

    .line 645
    :cond_12
    check-cast v0, Lr7/d;

    .line 646
    .line 647
    if-eqz v0, :cond_13

    .line 648
    .line 649
    goto :goto_11

    .line 650
    :cond_13
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 651
    .line 652
    .line 653
    move-result-object v0

    .line 654
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 655
    .line 656
    .line 657
    move-result-object v0

    .line 658
    :goto_11
    new-instance v4, Lq7/b;

    .line 659
    .line 660
    invoke-direct {v4, v0, v10}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 661
    .line 662
    .line 663
    move-object v0, v4

    .line 664
    :goto_12
    filled-new-array {v11, v12, v0}, [Lq7/b;

    .line 665
    .line 666
    .line 667
    move-result-object v0

    .line 668
    new-instance v4, Lexpo/modules/crypto/a$e;

    .line 669
    .line 670
    invoke-direct {v4, v1}, Lexpo/modules/crypto/a$e;-><init>(Lexpo/modules/crypto/a;)V

    .line 671
    .line 672
    .line 673
    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 674
    .line 675
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 676
    .line 677
    .line 678
    move-result v10

    .line 679
    if-eqz v10, :cond_14

    .line 680
    .line 681
    new-instance v5, Le7/l;

    .line 682
    .line 683
    invoke-direct {v5, v9, v0, v4}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 684
    .line 685
    .line 686
    goto :goto_13

    .line 687
    :cond_14
    sget-object v10, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 688
    .line 689
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 690
    .line 691
    .line 692
    move-result v10

    .line 693
    if-eqz v10, :cond_15

    .line 694
    .line 695
    new-instance v5, Le7/h;

    .line 696
    .line 697
    invoke-direct {v5, v9, v0, v4}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 698
    .line 699
    .line 700
    goto :goto_13

    .line 701
    :cond_15
    sget-object v10, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 702
    .line 703
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 704
    .line 705
    .line 706
    move-result v10

    .line 707
    if-eqz v10, :cond_16

    .line 708
    .line 709
    new-instance v5, Le7/i;

    .line 710
    .line 711
    invoke-direct {v5, v9, v0, v4}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 712
    .line 713
    .line 714
    goto :goto_13

    .line 715
    :cond_16
    sget-object v10, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 716
    .line 717
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 718
    .line 719
    .line 720
    move-result v10

    .line 721
    if-eqz v10, :cond_17

    .line 722
    .line 723
    new-instance v5, Le7/j;

    .line 724
    .line 725
    invoke-direct {v5, v9, v0, v4}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 726
    .line 727
    .line 728
    goto :goto_13

    .line 729
    :cond_17
    invoke-static {v5, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 730
    .line 731
    .line 732
    move-result v5

    .line 733
    if-eqz v5, :cond_18

    .line 734
    .line 735
    new-instance v5, Le7/n;

    .line 736
    .line 737
    invoke-direct {v5, v9, v0, v4}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 738
    .line 739
    .line 740
    goto :goto_13

    .line 741
    :cond_18
    new-instance v5, Le7/s;

    .line 742
    .line 743
    invoke-direct {v5, v9, v0, v4}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 744
    .line 745
    .line 746
    :goto_13
    invoke-virtual {v8}, Li7/f;->k()Ljava/util/Map;

    .line 747
    .line 748
    .line 749
    move-result-object v0

    .line 750
    invoke-interface {v0, v9, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 751
    .line 752
    .line 753
    const-string v4, "getRandomValues"

    .line 754
    .line 755
    invoke-virtual {v8}, Li7/f;->m()Lq7/W;

    .line 756
    .line 757
    .line 758
    move-result-object v5

    .line 759
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 760
    .line 761
    new-instance v9, Lkotlin/Pair;

    .line 762
    .line 763
    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 764
    .line 765
    .line 766
    move-result-object v10

    .line 767
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 768
    .line 769
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 770
    .line 771
    .line 772
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 773
    .line 774
    .line 775
    move-result-object v0

    .line 776
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v0

    .line 780
    check-cast v0, Lq7/b;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_a

    .line 781
    .line 782
    if-eqz v0, :cond_19

    .line 783
    .line 784
    goto :goto_16

    .line 785
    :cond_19
    :try_start_d
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 786
    .line 787
    const/4 v11, 0x0

    .line 788
    const/4 v12, 0x0

    .line 789
    invoke-static {v6, v11, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 790
    .line 791
    .line 792
    move-result-object v0

    .line 793
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 794
    .line 795
    .line 796
    move-result-object v0

    .line 797
    sget-object v9, Lexpo/modules/crypto/a$k;->a:Lexpo/modules/crypto/a$k;

    .line 798
    .line 799
    new-instance v10, Lr7/d;

    .line 800
    .line 801
    invoke-direct {v10, v0, v9}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 802
    .line 803
    .line 804
    invoke-static {v10}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 808
    goto :goto_14

    .line 809
    :catchall_6
    move-exception v0

    .line 810
    :try_start_e
    sget-object v9, Ll8/m;->b:Ll8/m$a;

    .line 811
    .line 812
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 813
    .line 814
    .line 815
    move-result-object v0

    .line 816
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v0

    .line 820
    :goto_14
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 821
    .line 822
    .line 823
    move-result v9

    .line 824
    if-eqz v9, :cond_1a

    .line 825
    .line 826
    const/4 v0, 0x0

    .line 827
    :cond_1a
    check-cast v0, Lr7/d;

    .line 828
    .line 829
    if-eqz v0, :cond_1b

    .line 830
    .line 831
    goto :goto_15

    .line 832
    :cond_1b
    invoke-static {v6}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 833
    .line 834
    .line 835
    move-result-object v0

    .line 836
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 837
    .line 838
    .line 839
    move-result-object v0

    .line 840
    :goto_15
    new-instance v9, Lq7/b;

    .line 841
    .line 842
    invoke-direct {v9, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 843
    .line 844
    .line 845
    move-object v0, v9

    .line 846
    :goto_16
    filled-new-array {v0}, [Lq7/b;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    sget-object v5, Lq7/U;->a:Lq7/U;

    .line 851
    .line 852
    invoke-virtual {v5}, Lq7/U;->a()Ljava/util/Map;

    .line 853
    .line 854
    .line 855
    move-result-object v9

    .line 856
    invoke-interface {v9, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v9

    .line 860
    check-cast v9, Lq7/S;

    .line 861
    .line 862
    if-eqz v9, :cond_1c

    .line 863
    .line 864
    goto :goto_17

    .line 865
    :cond_1c
    invoke-static {v3}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 866
    .line 867
    .line 868
    move-result-object v9

    .line 869
    if-nez v9, :cond_1d

    .line 870
    .line 871
    const/4 v12, 0x0

    .line 872
    invoke-static {v3, v12}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 873
    .line 874
    .line 875
    move-result-object v9

    .line 876
    :cond_1d
    new-instance v10, Lq7/S;

    .line 877
    .line 878
    invoke-direct {v10, v9}, Lq7/S;-><init>(Lq7/G;)V

    .line 879
    .line 880
    .line 881
    invoke-virtual {v5}, Lq7/U;->a()Ljava/util/Map;

    .line 882
    .line 883
    .line 884
    move-result-object v5

    .line 885
    invoke-interface {v5, v3, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-object v9, v10

    .line 889
    :goto_17
    new-instance v5, Lexpo/modules/crypto/a$l;

    .line 890
    .line 891
    invoke-direct {v5, v1}, Lexpo/modules/crypto/a$l;-><init>(Lexpo/modules/crypto/a;)V

    .line 892
    .line 893
    .line 894
    new-instance v10, Le7/r;

    .line 895
    .line 896
    invoke-direct {v10, v4, v0, v9, v5}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 897
    .line 898
    .line 899
    invoke-virtual {v8}, Li7/f;->p()Ljava/util/Map;

    .line 900
    .line 901
    .line 902
    move-result-object v0

    .line 903
    invoke-interface {v0, v4, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 904
    .line 905
    .line 906
    const-string v4, "digest"

    .line 907
    .line 908
    invoke-virtual {v8}, Li7/f;->m()Lq7/W;

    .line 909
    .line 910
    .line 911
    move-result-object v5

    .line 912
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 913
    .line 914
    new-instance v9, Lkotlin/Pair;

    .line 915
    .line 916
    invoke-static {v7}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 917
    .line 918
    .line 919
    move-result-object v10

    .line 920
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 921
    .line 922
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 923
    .line 924
    .line 925
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 926
    .line 927
    .line 928
    move-result-object v0

    .line 929
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 930
    .line 931
    .line 932
    move-result-object v0

    .line 933
    check-cast v0, Lq7/b;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_a

    .line 934
    .line 935
    if-eqz v0, :cond_1e

    .line 936
    .line 937
    move-object v7, v0

    .line 938
    goto :goto_1a

    .line 939
    :cond_1e
    :try_start_f
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 940
    .line 941
    const/4 v11, 0x0

    .line 942
    const/4 v12, 0x0

    .line 943
    invoke-static {v7, v11, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 944
    .line 945
    .line 946
    move-result-object v0

    .line 947
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 948
    .line 949
    .line 950
    move-result-object v0

    .line 951
    sget-object v9, Lexpo/modules/crypto/a$m;->a:Lexpo/modules/crypto/a$m;

    .line 952
    .line 953
    new-instance v10, Lr7/d;

    .line 954
    .line 955
    invoke-direct {v10, v0, v9}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 956
    .line 957
    .line 958
    invoke-static {v10}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 959
    .line 960
    .line 961
    move-result-object v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 962
    goto :goto_18

    .line 963
    :catchall_7
    move-exception v0

    .line 964
    :try_start_10
    sget-object v9, Ll8/m;->b:Ll8/m$a;

    .line 965
    .line 966
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 967
    .line 968
    .line 969
    move-result-object v0

    .line 970
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    move-result-object v0

    .line 974
    :goto_18
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 975
    .line 976
    .line 977
    move-result v9

    .line 978
    if-eqz v9, :cond_1f

    .line 979
    .line 980
    const/4 v0, 0x0

    .line 981
    :cond_1f
    check-cast v0, Lr7/d;

    .line 982
    .line 983
    if-eqz v0, :cond_20

    .line 984
    .line 985
    goto :goto_19

    .line 986
    :cond_20
    invoke-static {v7}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 987
    .line 988
    .line 989
    move-result-object v0

    .line 990
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 991
    .line 992
    .line 993
    move-result-object v0

    .line 994
    :goto_19
    new-instance v7, Lq7/b;

    .line 995
    .line 996
    invoke-direct {v7, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 997
    .line 998
    .line 999
    :goto_1a
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 1000
    .line 1001
    new-instance v9, Lkotlin/Pair;

    .line 1002
    .line 1003
    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v10

    .line 1007
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1008
    .line 1009
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v0

    .line 1016
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v0

    .line 1020
    check-cast v0, Lq7/b;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    .line 1021
    .line 1022
    if-eqz v0, :cond_21

    .line 1023
    .line 1024
    move-object v9, v0

    .line 1025
    goto :goto_1d

    .line 1026
    :cond_21
    :try_start_11
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 1027
    .line 1028
    const/4 v11, 0x0

    .line 1029
    const/4 v12, 0x0

    .line 1030
    invoke-static {v6, v11, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v0

    .line 1034
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v0

    .line 1038
    sget-object v9, Lexpo/modules/crypto/a$n;->a:Lexpo/modules/crypto/a$n;

    .line 1039
    .line 1040
    new-instance v10, Lr7/d;

    .line 1041
    .line 1042
    invoke-direct {v10, v0, v9}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 1043
    .line 1044
    .line 1045
    invoke-static {v10}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 1049
    goto :goto_1b

    .line 1050
    :catchall_8
    move-exception v0

    .line 1051
    :try_start_12
    sget-object v9, Ll8/m;->b:Ll8/m$a;

    .line 1052
    .line 1053
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v0

    .line 1057
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v0

    .line 1061
    :goto_1b
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 1062
    .line 1063
    .line 1064
    move-result v9

    .line 1065
    if-eqz v9, :cond_22

    .line 1066
    .line 1067
    const/4 v0, 0x0

    .line 1068
    :cond_22
    check-cast v0, Lr7/d;

    .line 1069
    .line 1070
    if-eqz v0, :cond_23

    .line 1071
    .line 1072
    goto :goto_1c

    .line 1073
    :cond_23
    invoke-static {v6}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v0

    .line 1077
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v0

    .line 1081
    :goto_1c
    new-instance v9, Lq7/b;

    .line 1082
    .line 1083
    invoke-direct {v9, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 1084
    .line 1085
    .line 1086
    :goto_1d
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 1087
    .line 1088
    new-instance v10, Lkotlin/Pair;

    .line 1089
    .line 1090
    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v11

    .line 1094
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1095
    .line 1096
    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1097
    .line 1098
    .line 1099
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v0

    .line 1103
    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v0

    .line 1107
    check-cast v0, Lq7/b;
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    .line 1108
    .line 1109
    if-eqz v0, :cond_24

    .line 1110
    .line 1111
    goto :goto_20

    .line 1112
    :cond_24
    :try_start_13
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 1113
    .line 1114
    const/4 v11, 0x0

    .line 1115
    const/4 v12, 0x0

    .line 1116
    invoke-static {v6, v11, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v0

    .line 1120
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v0

    .line 1124
    sget-object v10, Lexpo/modules/crypto/a$o;->a:Lexpo/modules/crypto/a$o;

    .line 1125
    .line 1126
    new-instance v11, Lr7/d;

    .line 1127
    .line 1128
    invoke-direct {v11, v0, v10}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 1129
    .line 1130
    .line 1131
    invoke-static {v11}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 1135
    goto :goto_1e

    .line 1136
    :catchall_9
    move-exception v0

    .line 1137
    :try_start_14
    sget-object v10, Ll8/m;->b:Ll8/m$a;

    .line 1138
    .line 1139
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v0

    .line 1143
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v0

    .line 1147
    :goto_1e
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 1148
    .line 1149
    .line 1150
    move-result v10

    .line 1151
    if-eqz v10, :cond_25

    .line 1152
    .line 1153
    const/4 v0, 0x0

    .line 1154
    :cond_25
    check-cast v0, Lr7/d;

    .line 1155
    .line 1156
    if-eqz v0, :cond_26

    .line 1157
    .line 1158
    goto :goto_1f

    .line 1159
    :cond_26
    invoke-static {v6}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v0

    .line 1163
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v0

    .line 1167
    :goto_1f
    new-instance v6, Lq7/b;

    .line 1168
    .line 1169
    invoke-direct {v6, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 1170
    .line 1171
    .line 1172
    move-object v0, v6

    .line 1173
    :goto_20
    filled-new-array {v7, v9, v0}, [Lq7/b;

    .line 1174
    .line 1175
    .line 1176
    move-result-object v0

    .line 1177
    sget-object v5, Lq7/U;->a:Lq7/U;

    .line 1178
    .line 1179
    invoke-virtual {v5}, Lq7/U;->a()Ljava/util/Map;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v6

    .line 1183
    invoke-interface {v6, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v6

    .line 1187
    check-cast v6, Lq7/S;

    .line 1188
    .line 1189
    if-eqz v6, :cond_27

    .line 1190
    .line 1191
    goto :goto_21

    .line 1192
    :cond_27
    invoke-static {v3}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v6

    .line 1196
    if-nez v6, :cond_28

    .line 1197
    .line 1198
    const/4 v12, 0x0

    .line 1199
    invoke-static {v3, v12}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v6

    .line 1203
    :cond_28
    new-instance v7, Lq7/S;

    .line 1204
    .line 1205
    invoke-direct {v7, v6}, Lq7/S;-><init>(Lq7/G;)V

    .line 1206
    .line 1207
    .line 1208
    invoke-virtual {v5}, Lq7/U;->a()Ljava/util/Map;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v6

    .line 1212
    invoke-interface {v6, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1213
    .line 1214
    .line 1215
    move-object v6, v7

    .line 1216
    :goto_21
    new-instance v3, Lexpo/modules/crypto/a$f;

    .line 1217
    .line 1218
    invoke-direct {v3, v1}, Lexpo/modules/crypto/a$f;-><init>(Lexpo/modules/crypto/a;)V

    .line 1219
    .line 1220
    .line 1221
    new-instance v1, Le7/r;

    .line 1222
    .line 1223
    invoke-direct {v1, v4, v0, v6, v3}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 1224
    .line 1225
    .line 1226
    invoke-virtual {v8}, Li7/f;->p()Ljava/util/Map;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v0

    .line 1230
    invoke-interface {v0, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1231
    .line 1232
    .line 1233
    const-string v0, "randomUUID"

    .line 1234
    .line 1235
    new-instance v1, Le7/r;

    .line 1236
    .line 1237
    const/4 v11, 0x0

    .line 1238
    new-array v3, v11, [Lq7/b;

    .line 1239
    .line 1240
    invoke-virtual {v5}, Lq7/U;->a()Ljava/util/Map;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v4

    .line 1244
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v4

    .line 1248
    check-cast v4, Lq7/S;

    .line 1249
    .line 1250
    if-eqz v4, :cond_29

    .line 1251
    .line 1252
    goto :goto_22

    .line 1253
    :cond_29
    invoke-static {v2}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v4

    .line 1257
    if-nez v4, :cond_2a

    .line 1258
    .line 1259
    const/4 v12, 0x0

    .line 1260
    invoke-static {v2, v12}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v4

    .line 1264
    :cond_2a
    new-instance v6, Lq7/S;

    .line 1265
    .line 1266
    invoke-direct {v6, v4}, Lq7/S;-><init>(Lq7/G;)V

    .line 1267
    .line 1268
    .line 1269
    invoke-virtual {v5}, Lq7/U;->a()Ljava/util/Map;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v4

    .line 1273
    invoke-interface {v4, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1274
    .line 1275
    .line 1276
    move-object v4, v6

    .line 1277
    :goto_22
    new-instance v2, Lexpo/modules/crypto/a$p;

    .line 1278
    .line 1279
    invoke-direct {v2}, Lexpo/modules/crypto/a$p;-><init>()V

    .line 1280
    .line 1281
    .line 1282
    invoke-direct {v1, v0, v3, v4, v2}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 1283
    .line 1284
    .line 1285
    invoke-virtual {v8}, Li7/f;->p()Ljava/util/Map;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v2

    .line 1289
    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1290
    .line 1291
    .line 1292
    invoke-virtual {v8}, Lh7/a;->t()Lh7/e;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 1296
    invoke-static {}, Lz0/a;->d()V

    .line 1297
    .line 1298
    .line 1299
    return-object v0

    .line 1300
    :catchall_a
    move-exception v0

    .line 1301
    invoke-static {}, Lz0/a;->d()V

    .line 1302
    .line 1303
    .line 1304
    throw v0
.end method
