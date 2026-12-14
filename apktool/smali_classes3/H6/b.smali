.class public final LH6/b;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH6/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0016\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014JU\u0010\u0019\u001a\u00020\r2\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u0005*\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$\u00a8\u0006&"
    }
    d2 = {
        "LH6/b;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lexpo/modules/kotlin/types/Either;",
        "",
        "",
        "Lexpo/modules/crypto/aes/BinaryInput;",
        "plaintext",
        "Lexpo/modules/crypto/aes/objects/EncryptionKey;",
        "key",
        "Lexpo/modules/crypto/aes/records/EncryptOptions;",
        "options",
        "Lexpo/modules/crypto/aes/objects/SealedData;",
        "r",
        "(Lexpo/modules/kotlin/types/Either;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/EncryptOptions;)Lexpo/modules/crypto/aes/objects/SealedData;",
        "sealedData",
        "Lexpo/modules/crypto/aes/records/DecryptOptions;",
        "",
        "q",
        "(Lexpo/modules/crypto/aes/objects/SealedData;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/DecryptOptions;)Ljava/lang/Object;",
        "iv",
        "ciphertext",
        "",
        "tag",
        "u",
        "(Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;)Lexpo/modules/crypto/aes/objects/SealedData;",
        "v",
        "(Lexpo/modules/kotlin/types/Either;)[B",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Ljava/security/SecureRandom;",
        "d",
        "Lkotlin/Lazy;",
        "s",
        "()Ljava/security/SecureRandom;",
        "rng",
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
    new-instance v0, LH6/a;

    .line 5
    .line 6
    invoke-direct {v0}, LH6/a;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LH6/b;->d:Lkotlin/Lazy;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic m()Ljava/security/SecureRandom;
    .locals 1

    .line 1
    invoke-static {}, LH6/b;->t()Ljava/security/SecureRandom;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic n(LH6/b;Lexpo/modules/crypto/aes/objects/SealedData;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/DecryptOptions;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LH6/b;->q(Lexpo/modules/crypto/aes/objects/SealedData;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/DecryptOptions;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(LH6/b;Lexpo/modules/kotlin/types/Either;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/EncryptOptions;)Lexpo/modules/crypto/aes/objects/SealedData;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LH6/b;->r(Lexpo/modules/kotlin/types/Either;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/EncryptOptions;)Lexpo/modules/crypto/aes/objects/SealedData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(LH6/b;Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;)Lexpo/modules/crypto/aes/objects/SealedData;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LH6/b;->u(Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;)Lexpo/modules/crypto/aes/objects/SealedData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final q(Lexpo/modules/crypto/aes/objects/SealedData;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/DecryptOptions;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p2}, Lexpo/modules/crypto/aes/objects/EncryptionKey;->g1()Ljavax/crypto/SecretKey;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :try_start_0
    const-string v0, "AES/GCM/NoPadding"

    .line 6
    .line 7
    invoke-static {v0}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljavax/crypto/spec/GCMParameterSpec;

    .line 12
    .line 13
    invoke-virtual {p1}, Lexpo/modules/crypto/aes/objects/SealedData;->M1()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    mul-int/lit8 v2, v2, 0x8

    .line 18
    .line 19
    invoke-virtual {p1}, Lexpo/modules/crypto/aes/objects/SealedData;->I1()[B

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-direct {v1, v2, v3}, Ljavax/crypto/spec/GCMParameterSpec;-><init>(I[B)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-virtual {v0, v2, p2, v1}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 28
    .line 29
    .line 30
    if-eqz p3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p3}, Lexpo/modules/crypto/aes/records/DecryptOptions;->getAdditionalData()Lexpo/modules/kotlin/types/Either;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    invoke-direct {p0, p2}, LH6/b;->v(Lexpo/modules/kotlin/types/Either;)[B

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v0, p0}, Ljavax/crypto/Cipher;->updateAAD([B)V

    .line 43
    .line 44
    .line 45
    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0, p1}, LI6/c;->a(Ljavax/crypto/Cipher;Lexpo/modules/crypto/aes/objects/SealedData;)Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->array()[B

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const-string p1, "array(...)"

    .line 57
    .line 58
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    if-eqz p3, :cond_1

    .line 62
    .line 63
    invoke-virtual {p3}, Lexpo/modules/crypto/aes/records/DecryptOptions;->getOutput()Lexpo/modules/crypto/aes/enums/DataFormat;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 p1, 0x0

    .line 69
    :goto_0
    invoke-static {p0, p1}, LI6/b;->e([BLexpo/modules/crypto/aes/enums/DataFormat;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    return-object p0

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    new-instance p1, LH6/c;

    .line 76
    .line 77
    invoke-direct {p1, p0}, LH6/c;-><init>(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    throw p1
.end method

.method private final r(Lexpo/modules/kotlin/types/Either;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/EncryptOptions;)Lexpo/modules/crypto/aes/objects/SealedData;
    .locals 3

    .line 1
    invoke-virtual {p2}, Lexpo/modules/crypto/aes/objects/EncryptionKey;->g1()Ljavax/crypto/SecretKey;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p1}, LH6/b;->v(Lexpo/modules/kotlin/types/Either;)[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :try_start_0
    const-string v0, "AES/GCM/NoPadding"

    .line 14
    .line 15
    invoke-static {v0}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    invoke-direct {p0}, LH6/b;->s()Ljava/security/SecureRandom;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p3, v1}, Lexpo/modules/crypto/aes/records/EncryptOptions;->gcmParameterSpec$expo_crypto_release(Ljava/security/SecureRandom;)Ljavax/crypto/spec/GCMParameterSpec;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    :goto_0
    const/4 v2, 0x1

    .line 32
    invoke-virtual {v0, v2, p2, v1}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 33
    .line 34
    .line 35
    if-eqz p3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p3}, Lexpo/modules/crypto/aes/records/EncryptOptions;->getAdditionalData()Lexpo/modules/kotlin/types/Either;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    if-eqz p2, :cond_1

    .line 42
    .line 43
    invoke-direct {p0, p2}, LH6/b;->v(Lexpo/modules/kotlin/types/Either;)[B

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {v0, p0}, Ljavax/crypto/Cipher;->updateAAD([B)V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0, p1}, LI6/c;->b(Ljavax/crypto/Cipher;Ljava/nio/ByteBuffer;)Lexpo/modules/crypto/aes/objects/SealedData;

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    return-object p0

    .line 61
    :catchall_0
    move-exception p0

    .line 62
    new-instance p1, LH6/d;

    .line 63
    .line 64
    invoke-direct {p1, p0}, LH6/d;-><init>(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    throw p1
.end method

.method private final s()Ljava/security/SecureRandom;
    .locals 0

    .line 1
    iget-object p0, p0, LH6/b;->d:Lkotlin/Lazy;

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

.method private static final t()Ljava/security/SecureRandom;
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

.method private final u(Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;)Lexpo/modules/crypto/aes/objects/SealedData;
    .locals 2

    .line 1
    invoke-direct {p0, p1}, LH6/b;->v(Lexpo/modules/kotlin/types/Either;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p2}, LH6/b;->v(Lexpo/modules/kotlin/types/Either;)[B

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 p2, 0x1

    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 13
    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p3, v1}, Lexpo/modules/kotlin/types/Either;->f(Lkotlin/reflect/d;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ne v1, p2, :cond_0

    .line 23
    .line 24
    invoke-static {v0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p3, p2}, Lexpo/modules/kotlin/types/Either;->c(Lkotlin/reflect/d;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Ljava/lang/Number;

    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    new-instance p3, Lexpo/modules/crypto/aes/objects/SealedData;

    .line 39
    .line 40
    invoke-direct {p3, p1, p0, p2}, Lexpo/modules/crypto/aes/objects/SealedData;-><init>([B[BI)V

    .line 41
    .line 42
    .line 43
    return-object p3

    .line 44
    :cond_0
    if-eqz p3, :cond_1

    .line 45
    .line 46
    const-class v0, [B

    .line 47
    .line 48
    invoke-static {v0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p3, v1}, Lexpo/modules/kotlin/types/Either;->e(Lkotlin/reflect/d;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-ne v1, p2, :cond_1

    .line 57
    .line 58
    invoke-static {v0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p3, p2}, Lexpo/modules/kotlin/types/Either;->b(Lkotlin/reflect/d;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, [B

    .line 67
    .line 68
    new-instance p3, Lexpo/modules/crypto/aes/objects/SealedData;

    .line 69
    .line 70
    invoke-static {p0, p2}, Lkotlin/collections/j;->t([B[B)[B

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    array-length p2, p2

    .line 75
    invoke-direct {p3, p1, p0, p2}, Lexpo/modules/crypto/aes/objects/SealedData;-><init>([B[BI)V

    .line 76
    .line 77
    .line 78
    return-object p3

    .line 79
    :cond_1
    new-instance p2, Lexpo/modules/crypto/aes/objects/SealedData;

    .line 80
    .line 81
    const/16 p3, 0x10

    .line 82
    .line 83
    invoke-direct {p2, p1, p0, p3}, Lexpo/modules/crypto/aes/objects/SealedData;-><init>([B[BI)V

    .line 84
    .line 85
    .line 86
    return-object p2
.end method

.method private final v(Lexpo/modules/kotlin/types/Either;)[B
    .locals 1

    .line 1
    const-class p0, [B

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Lexpo/modules/kotlin/types/Either;->e(Lkotlin/reflect/d;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p1, p0}, Lexpo/modules/kotlin/types/Either;->b(Lkotlin/reflect/d;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, [B

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const-class p0, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1, p0}, Lexpo/modules/kotlin/types/Either;->c(Lkotlin/reflect/d;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/String;

    .line 35
    .line 36
    const/4 p1, 0x2

    .line 37
    invoke-static {p0, p1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string p1, "decode(...)"

    .line 42
    .line 43
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object p0
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 38

    move-object/from16 v1, p0

    .line 1
    const-class v2, LV6/s;

    const-string v3, "constructor"

    const-class v4, Lexpo/modules/crypto/aes/records/CiphertextOptions;

    const-class v5, Lexpo/modules/crypto/aes/records/SealedDataConfig;

    const-class v6, Lexpo/modules/crypto/aes/records/DecryptOptions;

    const-class v7, Lexpo/modules/crypto/aes/records/EncryptOptions;

    const-string v8, "get"

    const-class v9, Ljava/lang/Integer;

    const-class v10, Lexpo/modules/crypto/aes/enums/KeyEncoding;

    const-class v11, Lexpo/modules/crypto/aes/enums/KeySize;

    const-class v12, Lexpo/modules/crypto/aes/enums/DataFormat;

    const-class v13, Ljava/lang/Object;

    sget-object v14, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const-class v15, Lexpo/modules/kotlin/types/Either;

    move-object/from16 v16, v9

    const-class v9, Lexpo/modules/crypto/aes/objects/EncryptionKey;

    move-object/from16 v17, v4

    const-class v4, Lexpo/modules/crypto/aes/objects/SealedData;

    .line 2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    move-object/from16 v18, v12

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ".ModuleDefinition"

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v19, v5

    const-string v5, "["

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "ExpoModulesCore"

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "] "

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-static {v0}, Lz0/a;->b(Ljava/lang/String;)V

    .line 5
    :try_start_0
    new-instance v5, Lh7/d;

    invoke-direct {v5, v1}, Lh7/d;-><init>(Lh7/c;)V

    .line 6
    const-string v0, "ExpoCryptoAES"

    invoke-virtual {v5, v0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 7
    const-string v12, "encryptAsync"

    move-object/from16 v20, v5

    .line 8
    invoke-virtual/range {v20 .. v20}, Li7/f;->m()Lq7/W;

    move-result-object v5

    .line 9
    sget-object v0, Lq7/c;->a:Lq7/c;

    move-object/from16 v21, v0

    .line 10
    new-instance v0, Lkotlin/Pair;

    move-object/from16 v22, v8

    invoke-static {v15}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v8

    move-object/from16 v23, v10

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v0, v8, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    invoke-virtual/range {v21 .. v21}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v8

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_24

    const/16 v21, 0x1

    .line 12
    const-class v10, [B

    const-class v8, Ljava/lang/String;

    move-object/from16 v24, v2

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    move-object v2, v0

    move-object/from16 v26, v11

    goto :goto_3

    .line 13
    :cond_0
    :try_start_1
    sget-object v0, Ll8/m;->b:Ll8/m$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v26, v11

    const/4 v11, 0x0

    .line 14
    :try_start_2
    invoke-static {v10, v11, v2}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    move/from16 v25, v11

    const/4 v2, 0x2

    new-array v11, v2, [Lh8/p;

    aput-object v0, v11, v25

    sget-object v0, Lh8/u;->l:Lh8/p$a;

    aput-object v0, v11, v21

    invoke-static {v11}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    move/from16 v11, v25

    const/4 v2, 0x0

    invoke-static {v15, v11, v0, v2}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 15
    sget-object v2, LH6/b$b;->a:LH6/b$b;

    .line 16
    new-instance v11, Lr7/d;

    invoke-direct {v11, v0, v2}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 17
    invoke-static {v11}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :catchall_1
    move-exception v0

    move-object/from16 v26, v11

    :goto_0
    :try_start_3
    sget-object v2, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 18
    :goto_1
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x0

    :cond_1
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_2

    goto :goto_2

    .line 19
    :cond_2
    sget-object v0, Lkotlin/reflect/KTypeProjection;->c:Lkotlin/reflect/KTypeProjection$a;

    invoke-static {v10}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v2

    invoke-virtual {v0, v2}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v2

    invoke-static {v8}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v11

    invoke-virtual {v0, v11}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v0

    invoke-static {v15, v2, v0}, Lkotlin/jvm/internal/F;->n(Ljava/lang/Class;Lkotlin/reflect/KTypeProjection;Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 20
    :goto_2
    new-instance v2, Lq7/b;

    invoke-direct {v2, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 21
    :goto_3
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 22
    new-instance v11, Lkotlin/Pair;

    move-object/from16 v27, v0

    invoke-static {v9}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v0

    move-object/from16 v28, v15

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v11, v0, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    invoke-virtual/range {v27 .. v27}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_24

    if-eqz v0, :cond_3

    move-object v11, v0

    goto :goto_6

    .line 24
    :cond_3
    :try_start_4
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v11, 0x0

    const/4 v15, 0x0

    .line 25
    invoke-static {v9, v11, v15}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 26
    sget-object v11, LH6/b$c;->a:LH6/b$c;

    .line 27
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 28
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v0

    :try_start_5
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 29
    :goto_4
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    const/4 v0, 0x0

    :cond_4
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_5

    goto :goto_5

    .line 30
    :cond_5
    invoke-static {v9}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 31
    :goto_5
    new-instance v11, Lq7/b;

    invoke-direct {v11, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 32
    :goto_6
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 33
    new-instance v15, Lkotlin/Pair;

    move-object/from16 v27, v0

    invoke-static {v7}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v0

    move-object/from16 v29, v10

    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v15, v0, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    invoke-virtual/range {v27 .. v27}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_24

    if-eqz v0, :cond_6

    goto :goto_9

    .line 35
    :cond_6
    :try_start_6
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 36
    sget-object v0, Lexpo/modules/crypto/aes/records/EncryptOptions$a;->b:Lh8/k;

    move/from16 v10, v21

    invoke-static {v7, v10, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 37
    sget-object v10, LH6/b$d;->a:LH6/b$d;

    .line 38
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v10}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 39
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_7

    :catchall_3
    move-exception v0

    :try_start_7
    sget-object v10, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 40
    :goto_7
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7

    const/4 v0, 0x0

    :cond_7
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_8

    goto :goto_8

    .line 41
    :cond_8
    invoke-static {v7}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 42
    :goto_8
    new-instance v7, Lq7/b;

    invoke-direct {v7, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v7

    :goto_9
    filled-new-array {v2, v11, v0}, [Lq7/b;

    move-result-object v0

    .line 43
    new-instance v2, LH6/b$e;

    invoke-direct {v2, v1}, LH6/b$e;-><init>(LH6/b;)V

    .line 44
    invoke-static {v4, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_24

    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v10, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    sget-object v11, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eqz v5, :cond_9

    .line 45
    :try_start_8
    new-instance v5, Le7/l;

    invoke-direct {v5, v12, v0, v2}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 46
    :cond_9
    invoke-static {v4, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_a

    .line 47
    new-instance v5, Le7/h;

    invoke-direct {v5, v12, v0, v2}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 48
    :cond_a
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    .line 49
    new-instance v5, Le7/i;

    invoke-direct {v5, v12, v0, v2}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 50
    :cond_b
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_c

    .line 51
    new-instance v5, Le7/j;

    invoke-direct {v5, v12, v0, v2}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 52
    :cond_c
    invoke-static {v4, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_d

    .line 53
    new-instance v5, Le7/n;

    invoke-direct {v5, v12, v0, v2}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 54
    :cond_d
    new-instance v5, Le7/s;

    invoke-direct {v5, v12, v0, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 55
    :goto_a
    invoke-virtual/range {v20 .. v20}, Li7/f;->k()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v12, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    const-string v2, "decryptAsync"

    .line 57
    invoke-virtual/range {v20 .. v20}, Li7/f;->m()Lq7/W;

    move-result-object v5

    .line 58
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 59
    new-instance v12, Lkotlin/Pair;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v15

    move-object/from16 v27, v0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v12, v15, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    invoke-virtual/range {v27 .. v27}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_24

    if-eqz v0, :cond_e

    move-object v12, v0

    goto :goto_d

    .line 61
    :cond_e
    :try_start_9
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v12, 0x0

    const/4 v15, 0x0

    .line 62
    invoke-static {v4, v12, v15}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 63
    sget-object v12, LH6/b$f;->a:LH6/b$f;

    .line 64
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 65
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    goto :goto_b

    :catchall_4
    move-exception v0

    :try_start_a
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 66
    :goto_b
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_f

    const/4 v0, 0x0

    :cond_f
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_10

    goto :goto_c

    .line 67
    :cond_10
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 68
    :goto_c
    new-instance v12, Lq7/b;

    invoke-direct {v12, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 69
    :goto_d
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 70
    new-instance v15, Lkotlin/Pair;

    move-object/from16 v27, v0

    invoke-static {v9}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v0

    move-object/from16 v30, v4

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v15, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    invoke-virtual/range {v27 .. v27}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_24

    if-eqz v0, :cond_11

    move-object v4, v0

    goto :goto_10

    .line 72
    :cond_11
    :try_start_b
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v4, 0x0

    const/4 v15, 0x0

    .line 73
    invoke-static {v9, v4, v15}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 74
    sget-object v4, LH6/b$g;->a:LH6/b$g;

    .line 75
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v4}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 76
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    goto :goto_e

    :catchall_5
    move-exception v0

    :try_start_c
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 77
    :goto_e
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_12

    const/4 v0, 0x0

    :cond_12
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_13

    goto :goto_f

    .line 78
    :cond_13
    invoke-static {v9}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 79
    :goto_f
    new-instance v4, Lq7/b;

    invoke-direct {v4, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 80
    :goto_10
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 81
    new-instance v15, Lkotlin/Pair;

    move-object/from16 v27, v0

    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v0

    move-object/from16 v31, v3

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v15, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    invoke-virtual/range {v27 .. v27}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_24

    if-eqz v0, :cond_14

    goto :goto_13

    .line 83
    :cond_14
    :try_start_d
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 84
    sget-object v0, Lexpo/modules/crypto/aes/records/DecryptOptions$a;->b:Lh8/k;

    const/4 v3, 0x1

    invoke-static {v6, v3, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 85
    sget-object v3, LH6/b$h;->a:LH6/b$h;

    .line 86
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v3}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 87
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    goto :goto_11

    :catchall_6
    move-exception v0

    :try_start_e
    sget-object v3, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 88
    :goto_11
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_15

    const/4 v0, 0x0

    :cond_15
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_16

    goto :goto_12

    .line 89
    :cond_16
    invoke-static {v6}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 90
    :goto_12
    new-instance v3, Lq7/b;

    invoke-direct {v3, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v3

    :goto_13
    filled-new-array {v12, v4, v0}, [Lq7/b;

    move-result-object v0

    .line 91
    new-instance v3, LH6/b$i;

    invoke-direct {v3, v1}, LH6/b$i;-><init>(LH6/b;)V

    .line 92
    invoke-static {v13, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_17

    .line 93
    new-instance v4, Le7/l;

    invoke-direct {v4, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_14

    .line 94
    :cond_17
    invoke-static {v13, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_18

    .line 95
    new-instance v4, Le7/h;

    invoke-direct {v4, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_14

    .line 96
    :cond_18
    invoke-static {v13, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_19

    .line 97
    new-instance v4, Le7/i;

    invoke-direct {v4, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_14

    .line 98
    :cond_19
    invoke-static {v13, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1a

    .line 99
    new-instance v4, Le7/j;

    invoke-direct {v4, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_14

    .line 100
    :cond_1a
    invoke-static {v13, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1b

    .line 101
    new-instance v4, Le7/n;

    invoke-direct {v4, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_14

    .line 102
    :cond_1b
    new-instance v4, Le7/s;

    invoke-direct {v4, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 103
    :goto_14
    invoke-virtual/range {v20 .. v20}, Li7/f;->k()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    const-string v34, "EncryptionKey"

    invoke-static {v9}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v35

    .line 105
    invoke-virtual/range {v20 .. v20}, Lh7/a;->w()Lh7/c;

    move-result-object v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_24

    const-string v2, "Required value was null."

    if-eqz v0, :cond_96

    :try_start_f
    invoke-virtual {v0}, Lh7/c;->a()LV6/d;

    move-result-object v33

    .line 106
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 107
    new-instance v3, Lkotlin/Pair;

    invoke-static {v9}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v4

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_24

    if-eqz v0, :cond_1c

    move-object/from16 v36, v0

    goto :goto_17

    .line 109
    :cond_1c
    :try_start_10
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v4, 0x0

    const/4 v15, 0x0

    .line 110
    invoke-static {v9, v4, v15}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 111
    sget-object v3, LH6/b$j;->a:LH6/b$j;

    .line 112
    new-instance v4, Lr7/d;

    invoke-direct {v4, v0, v3}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 113
    invoke-static {v4}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    goto :goto_15

    :catchall_7
    move-exception v0

    :try_start_11
    sget-object v3, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 114
    :goto_15
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1d

    const/4 v0, 0x0

    :cond_1d
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_1e

    goto :goto_16

    .line 115
    :cond_1e
    invoke-static {v9}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 116
    :goto_16
    new-instance v3, Lq7/b;

    const/4 v15, 0x0

    invoke-direct {v3, v0, v15}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object/from16 v36, v3

    .line 117
    :goto_17
    invoke-virtual/range {v20 .. v20}, Li7/f;->m()Lq7/W;

    move-result-object v37

    .line 118
    new-instance v32, LZ6/c;

    invoke-direct/range {v32 .. v37}, LZ6/c;-><init>(LV6/d;Ljava/lang/String;Lkotlin/reflect/d;Lq7/b;Lq7/W;)V

    move-object/from16 v3, v32

    .line 119
    new-instance v0, Le7/r;

    const/4 v4, 0x0

    new-array v5, v4, [Lq7/b;

    .line 120
    sget-object v4, Lq7/U;->a:Lq7/U;

    .line 121
    invoke-virtual {v4}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lq7/S;

    if-eqz v6, :cond_1f

    goto :goto_18

    .line 122
    :cond_1f
    invoke-static {v13}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    move-result-object v6

    if-nez v6, :cond_20

    const/4 v15, 0x0

    invoke-static {v13, v15}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    move-result-object v6

    .line 123
    :cond_20
    new-instance v12, Lq7/S;

    invoke-direct {v12, v6}, Lq7/S;-><init>(Lq7/G;)V

    .line 124
    invoke-virtual {v4}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v13, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v6, v12

    .line 125
    :goto_18
    new-instance v4, LH6/b$O;

    invoke-direct {v4}, LH6/b$O;-><init>()V

    move-object/from16 v12, v31

    invoke-direct {v0, v12, v5, v6, v4}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 126
    invoke-virtual {v3, v0}, LZ6/c;->z(Le7/r;)V

    .line 127
    const-string v4, "generate"

    move-object/from16 v6, v24

    move-object/from16 v5, v26

    .line 128
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_21

    .line 129
    new-instance v0, Le7/f;

    move-object/from16 v32, v3

    const/4 v15, 0x0

    new-array v3, v15, [Lq7/b;

    .line 130
    new-instance v15, LH6/b$Q;

    invoke-direct {v15}, LH6/b$Q;-><init>()V

    .line 131
    invoke-direct {v0, v4, v3, v15}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v26, v2

    goto/16 :goto_1d

    :cond_21
    move-object/from16 v32, v3

    .line 132
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 133
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 134
    new-instance v15, Lkotlin/Pair;

    move-object/from16 v24, v0

    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v0

    move-object/from16 v26, v2

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v15, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    invoke-virtual/range {v24 .. v24}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_24

    if-eqz v0, :cond_22

    goto :goto_1b

    .line 136
    :cond_22
    :try_start_12
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v2, 0x1

    const/4 v15, 0x0

    .line 137
    invoke-static {v5, v2, v15}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 138
    sget-object v2, LH6/b$R;->a:LH6/b$R;

    .line 139
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v2}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 140
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    goto :goto_19

    :catchall_8
    move-exception v0

    :try_start_13
    sget-object v2, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 141
    :goto_19
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_23

    const/4 v0, 0x0

    :cond_23
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_24

    goto :goto_1a

    .line 142
    :cond_24
    invoke-static {v5}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 143
    :goto_1a
    new-instance v2, Lq7/b;

    invoke-direct {v2, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v2

    :goto_1b
    filled-new-array {v0}, [Lq7/b;

    move-result-object v0

    .line 144
    new-instance v2, LH6/b$S;

    invoke-direct {v2}, LH6/b$S;-><init>()V

    .line 145
    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_25

    .line 146
    new-instance v3, Le7/l;

    invoke-direct {v3, v4, v0, v2}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    :goto_1c
    move-object v0, v3

    goto :goto_1d

    .line 147
    :cond_25
    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_26

    .line 148
    new-instance v3, Le7/h;

    invoke-direct {v3, v4, v0, v2}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_1c

    .line 149
    :cond_26
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_27

    .line 150
    new-instance v3, Le7/i;

    invoke-direct {v3, v4, v0, v2}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_1c

    .line 151
    :cond_27
    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_28

    .line 152
    new-instance v3, Le7/j;

    invoke-direct {v3, v4, v0, v2}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_1c

    .line 153
    :cond_28
    invoke-static {v9, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_29

    .line 154
    new-instance v3, Le7/n;

    invoke-direct {v3, v4, v0, v2}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_1c

    .line 155
    :cond_29
    new-instance v3, Le7/s;

    invoke-direct {v3, v4, v0, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_1c

    .line 156
    :goto_1d
    invoke-virtual/range {v32 .. v32}, LZ6/c;->x()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    const-string v2, "import"

    .line 158
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 159
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 160
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v28 .. v28}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v15

    move-object/from16 v24, v0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v4, v15, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 161
    invoke-virtual/range {v24 .. v24}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_24

    if-eqz v0, :cond_2a

    move-object/from16 v31, v12

    move-object/from16 v1, v28

    move-object/from16 v4, v29

    move-object v12, v0

    goto/16 :goto_21

    .line 162
    :cond_2a
    :try_start_14
    sget-object v0, Ll8/m;->b:Ll8/m$a;
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_b

    move-object/from16 v4, v29

    const/4 v1, 0x0

    const/4 v15, 0x0

    .line 163
    :try_start_15
    invoke-static {v4, v15, v1}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    move/from16 v25, v15

    const/4 v1, 0x2

    new-array v15, v1, [Lh8/p;

    aput-object v0, v15, v25

    sget-object v0, Lh8/u;->l:Lh8/p$a;

    const/16 v21, 0x1

    aput-object v0, v15, v21

    invoke-static {v15}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    move-object/from16 v31, v12

    move/from16 v15, v25

    move-object/from16 v1, v28

    const/4 v12, 0x0

    :try_start_16
    invoke-static {v1, v15, v0, v12}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 164
    sget-object v12, LH6/b$T;->a:LH6/b$T;

    .line 165
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 166
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_9

    goto :goto_1f

    :catchall_9
    move-exception v0

    goto :goto_1e

    :catchall_a
    move-exception v0

    move-object/from16 v31, v12

    move-object/from16 v1, v28

    goto :goto_1e

    :catchall_b
    move-exception v0

    move-object/from16 v31, v12

    move-object/from16 v1, v28

    move-object/from16 v4, v29

    :goto_1e
    :try_start_17
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 167
    :goto_1f
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_2b

    const/4 v0, 0x0

    :cond_2b
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_2c

    goto :goto_20

    .line 168
    :cond_2c
    sget-object v0, Lkotlin/reflect/KTypeProjection;->c:Lkotlin/reflect/KTypeProjection$a;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v12

    invoke-virtual {v0, v12}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v12

    invoke-static {v8}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v15

    invoke-virtual {v0, v15}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v0

    invoke-static {v1, v12, v0}, Lkotlin/jvm/internal/F;->n(Ljava/lang/Class;Lkotlin/reflect/KTypeProjection;Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 169
    :goto_20
    new-instance v12, Lq7/b;

    invoke-direct {v12, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 170
    :goto_21
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 171
    new-instance v15, Lkotlin/Pair;

    move-object/from16 v24, v0

    invoke-static/range {v23 .. v23}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v0

    move-object/from16 v28, v1

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v15, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 172
    invoke-virtual/range {v24 .. v24}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_24

    if-eqz v0, :cond_2d

    move-object/from16 v1, v23

    move-object/from16 v23, v13

    goto :goto_25

    .line 173
    :cond_2d
    :try_start_18
    sget-object v0, Ll8/m;->b:Ll8/m$a;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_d

    move-object/from16 v1, v23

    const/4 v15, 0x1

    move-object/from16 v23, v13

    const/4 v13, 0x0

    .line 174
    :try_start_19
    invoke-static {v1, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 175
    sget-object v13, LH6/b$U;->a:LH6/b$U;

    .line 176
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 177
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    goto :goto_23

    :catchall_c
    move-exception v0

    goto :goto_22

    :catchall_d
    move-exception v0

    move-object/from16 v1, v23

    move-object/from16 v23, v13

    :goto_22
    :try_start_1a
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 178
    :goto_23
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_2e

    const/4 v0, 0x0

    :cond_2e
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_2f

    goto :goto_24

    .line 179
    :cond_2f
    invoke-static {v1}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 180
    :goto_24
    new-instance v13, Lq7/b;

    invoke-direct {v13, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v13

    :goto_25
    filled-new-array {v12, v0}, [Lq7/b;

    move-result-object v0

    .line 181
    new-instance v3, LH6/b$V;

    invoke-direct {v3}, LH6/b$V;-><init>()V

    .line 182
    invoke-static {v9, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_30

    .line 183
    new-instance v12, Le7/l;

    invoke-direct {v12, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_26

    .line 184
    :cond_30
    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_31

    .line 185
    new-instance v12, Le7/h;

    invoke-direct {v12, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_26

    .line 186
    :cond_31
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_32

    .line 187
    new-instance v12, Le7/i;

    invoke-direct {v12, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_26

    .line 188
    :cond_32
    invoke-static {v9, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_33

    .line 189
    new-instance v12, Le7/j;

    invoke-direct {v12, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_26

    .line 190
    :cond_33
    invoke-static {v9, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_34

    .line 191
    new-instance v12, Le7/n;

    invoke-direct {v12, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_26

    .line 192
    :cond_34
    new-instance v12, Le7/s;

    invoke-direct {v12, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 193
    :goto_26
    invoke-virtual/range {v32 .. v32}, LZ6/c;->x()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    const-string v2, "bytes"

    .line 195
    invoke-static {v9, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_35

    .line 196
    new-instance v0, Le7/f;

    const/4 v15, 0x0

    new-array v3, v15, [Lq7/b;

    .line 197
    new-instance v6, LH6/b$I;

    invoke-direct {v6}, LH6/b$I;-><init>()V

    .line 198
    invoke-direct {v0, v2, v3, v6}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    goto/16 :goto_2b

    .line 199
    :cond_35
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 200
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 201
    new-instance v6, Lkotlin/Pair;

    invoke-static {v9}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v12

    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v6, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 202
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_24

    if-eqz v0, :cond_36

    goto :goto_29

    .line 203
    :cond_36
    :try_start_1b
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v12, 0x0

    const/4 v15, 0x0

    .line 204
    invoke-static {v9, v15, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 205
    sget-object v6, LH6/b$J;->a:LH6/b$J;

    .line 206
    new-instance v12, Lr7/d;

    invoke-direct {v12, v0, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 207
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_e

    goto :goto_27

    :catchall_e
    move-exception v0

    :try_start_1c
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 208
    :goto_27
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_37

    const/4 v0, 0x0

    :cond_37
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_38

    goto :goto_28

    .line 209
    :cond_38
    invoke-static {v9}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 210
    :goto_28
    new-instance v6, Lq7/b;

    invoke-direct {v6, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v6

    :goto_29
    filled-new-array {v0}, [Lq7/b;

    move-result-object v0

    .line 211
    new-instance v3, LH6/b$K;

    invoke-direct {v3}, LH6/b$K;-><init>()V

    .line 212
    invoke-static {v4, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_39

    .line 213
    new-instance v6, Le7/l;

    invoke-direct {v6, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    :goto_2a
    move-object v0, v6

    goto :goto_2b

    .line 214
    :cond_39
    invoke-static {v4, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3a

    .line 215
    new-instance v6, Le7/h;

    invoke-direct {v6, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2a

    .line 216
    :cond_3a
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3b

    .line 217
    new-instance v6, Le7/i;

    invoke-direct {v6, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2a

    .line 218
    :cond_3b
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3c

    .line 219
    new-instance v6, Le7/j;

    invoke-direct {v6, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2a

    .line 220
    :cond_3c
    invoke-static {v4, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3d

    .line 221
    new-instance v6, Le7/n;

    invoke-direct {v6, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2a

    .line 222
    :cond_3d
    new-instance v6, Le7/s;

    invoke-direct {v6, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_2a

    .line 223
    :goto_2b
    invoke-virtual/range {v32 .. v32}, Li7/f;->k()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    const-string v2, "encoded"

    .line 225
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 226
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 227
    new-instance v6, Lkotlin/Pair;

    invoke-static {v9}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v12

    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v6, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 228
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_24

    if-eqz v0, :cond_3e

    move-object v6, v0

    goto :goto_2e

    .line 229
    :cond_3e
    :try_start_1d
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v12, 0x0

    const/4 v15, 0x0

    .line 230
    invoke-static {v9, v15, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 231
    sget-object v6, LH6/b$L;->a:LH6/b$L;

    .line 232
    new-instance v12, Lr7/d;

    invoke-direct {v12, v0, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 233
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_f

    goto :goto_2c

    :catchall_f
    move-exception v0

    :try_start_1e
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 234
    :goto_2c
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3f

    const/4 v0, 0x0

    :cond_3f
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_40

    goto :goto_2d

    .line 235
    :cond_40
    invoke-static {v9}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 236
    :goto_2d
    new-instance v6, Lq7/b;

    invoke-direct {v6, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 237
    :goto_2e
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 238
    new-instance v9, Lkotlin/Pair;

    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v12

    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v9, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 239
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_24

    if-eqz v0, :cond_41

    goto :goto_31

    .line 240
    :cond_41
    :try_start_1f
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v12, 0x0

    const/4 v15, 0x0

    .line 241
    invoke-static {v1, v15, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 242
    sget-object v9, LH6/b$M;->a:LH6/b$M;

    .line 243
    new-instance v12, Lr7/d;

    invoke-direct {v12, v0, v9}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 244
    invoke-static {v12}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_10

    goto :goto_2f

    :catchall_10
    move-exception v0

    :try_start_20
    sget-object v9, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 245
    :goto_2f
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_42

    const/4 v0, 0x0

    :cond_42
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_43

    goto :goto_30

    .line 246
    :cond_43
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 247
    :goto_30
    new-instance v1, Lq7/b;

    invoke-direct {v1, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v1

    :goto_31
    filled-new-array {v6, v0}, [Lq7/b;

    move-result-object v0

    .line 248
    new-instance v1, LH6/b$N;

    invoke-direct {v1}, LH6/b$N;-><init>()V

    .line 249
    invoke-static {v8, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_44

    .line 250
    new-instance v3, Le7/l;

    invoke-direct {v3, v2, v0, v1}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_32

    .line 251
    :cond_44
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_45

    .line 252
    new-instance v3, Le7/h;

    invoke-direct {v3, v2, v0, v1}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_32

    .line 253
    :cond_45
    invoke-static {v8, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_46

    .line 254
    new-instance v3, Le7/i;

    invoke-direct {v3, v2, v0, v1}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_32

    .line 255
    :cond_46
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_47

    .line 256
    new-instance v3, Le7/j;

    invoke-direct {v3, v2, v0, v1}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_32

    .line 257
    :cond_47
    invoke-static {v8, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_48

    .line 258
    new-instance v3, Le7/n;

    invoke-direct {v3, v2, v0, v1}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_32

    .line 259
    :cond_48
    new-instance v3, Le7/s;

    invoke-direct {v3, v2, v0, v1}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 260
    :goto_32
    invoke-virtual/range {v32 .. v32}, Li7/f;->k()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    const-string v0, "size"

    .line 262
    new-instance v1, Li7/m;

    invoke-virtual/range {v32 .. v32}, LZ6/c;->w()Lq7/b;

    move-result-object v2

    invoke-virtual {v2}, Lq7/b;->g()Lr7/d;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Li7/m;-><init>(Lr7/d;Ljava/lang/String;)V

    .line 263
    new-instance v2, Le7/r;

    new-instance v3, Lq7/b;

    invoke-virtual {v1}, Li7/m;->d()Lr7/d;

    move-result-object v6

    const/4 v9, 0x2

    const/4 v15, 0x0

    invoke-direct {v3, v6, v15, v9, v15}, Lq7/b;-><init>(Lr7/d;Lq7/W;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    filled-new-array {v3}, [Lq7/b;

    move-result-object v3

    .line 264
    sget-object v6, Lq7/U;->a:Lq7/U;

    .line 265
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v9

    invoke-interface {v9, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lq7/S;

    if-eqz v9, :cond_49

    goto :goto_33

    .line 266
    :cond_49
    invoke-static {v5}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    move-result-object v9

    if-nez v9, :cond_4a

    const/4 v15, 0x0

    invoke-static {v5, v15}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    move-result-object v9

    .line 267
    :cond_4a
    new-instance v12, Lq7/S;

    invoke-direct {v12, v9}, Lq7/S;-><init>(Lq7/G;)V

    .line 268
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v5, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v9, v12

    .line 269
    :goto_33
    new-instance v5, LH6/b$P;

    invoke-direct {v5}, LH6/b$P;-><init>()V

    move-object/from16 v6, v22

    .line 270
    invoke-direct {v2, v6, v3, v9, v5}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 271
    invoke-virtual {v1}, Li7/m;->d()Lr7/d;

    move-result-object v3

    invoke-virtual {v2, v3}, Le7/a;->l(Lr7/d;)V

    const/4 v15, 0x1

    .line 272
    invoke-virtual {v2, v15}, Le7/a;->k(Z)V

    .line 273
    invoke-virtual {v1, v2}, Li7/l;->b(Le7/r;)V

    .line 274
    invoke-virtual/range {v32 .. v32}, Li7/f;->o()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    invoke-virtual/range {v20 .. v20}, Lh7/a;->u()Ljava/util/List;

    move-result-object v0

    invoke-virtual/range {v32 .. v32}, LZ6/c;->t()LZ6/d;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 276
    const-string v34, "SealedData"

    invoke-static/range {v30 .. v30}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v35

    .line 277
    invoke-virtual/range {v20 .. v20}, Lh7/a;->w()Lh7/c;

    move-result-object v0

    if-eqz v0, :cond_95

    invoke-virtual {v0}, Lh7/c;->a()LV6/d;

    move-result-object v33

    .line 278
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 279
    new-instance v1, Lkotlin/Pair;

    invoke-static/range {v30 .. v30}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v2

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 280
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_24

    if-eqz v0, :cond_4b

    move-object/from16 v36, v0

    move-object/from16 v1, v30

    goto :goto_37

    .line 281
    :cond_4b
    :try_start_21
    sget-object v0, Ll8/m;->b:Ll8/m$a;
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_12

    move-object/from16 v1, v30

    const/4 v12, 0x0

    const/4 v15, 0x0

    .line 282
    :try_start_22
    invoke-static {v1, v15, v12}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 283
    sget-object v2, LH6/b$k;->a:LH6/b$k;

    .line 284
    new-instance v3, Lr7/d;

    invoke-direct {v3, v0, v2}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 285
    invoke-static {v3}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_11

    goto :goto_35

    :catchall_11
    move-exception v0

    goto :goto_34

    :catchall_12
    move-exception v0

    move-object/from16 v1, v30

    :goto_34
    :try_start_23
    sget-object v2, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 286
    :goto_35
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4c

    const/4 v0, 0x0

    :cond_4c
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_4d

    goto :goto_36

    .line 287
    :cond_4d
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 288
    :goto_36
    new-instance v2, Lq7/b;

    const/4 v15, 0x0

    invoke-direct {v2, v0, v15}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object/from16 v36, v2

    .line 289
    :goto_37
    invoke-virtual/range {v20 .. v20}, Li7/f;->m()Lq7/W;

    move-result-object v37

    .line 290
    new-instance v32, LZ6/c;

    invoke-direct/range {v32 .. v37}, LZ6/c;-><init>(LV6/d;Ljava/lang/String;Lkotlin/reflect/d;Lq7/b;Lq7/W;)V

    move-object/from16 v2, v32

    .line 291
    new-instance v0, Le7/r;

    const/4 v15, 0x0

    new-array v3, v15, [Lq7/b;

    .line 292
    sget-object v5, Lq7/U;->a:Lq7/U;

    .line 293
    invoke-virtual {v5}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v9

    move-object/from16 v12, v23

    invoke-interface {v9, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lq7/S;

    if-eqz v9, :cond_4e

    goto :goto_38

    .line 294
    :cond_4e
    invoke-static {v12}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    move-result-object v9

    if-nez v9, :cond_4f

    const/4 v15, 0x0

    invoke-static {v12, v15}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    move-result-object v9

    .line 295
    :cond_4f
    new-instance v13, Lq7/S;

    invoke-direct {v13, v9}, Lq7/S;-><init>(Lq7/G;)V

    .line 296
    invoke-virtual {v5}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v12, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v9, v13

    .line 297
    :goto_38
    new-instance v5, LH6/b$x;

    invoke-direct {v5}, LH6/b$x;-><init>()V

    move-object/from16 v13, v31

    invoke-direct {v0, v13, v3, v9, v5}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 298
    invoke-virtual {v2, v0}, LZ6/c;->z(Le7/r;)V

    .line 299
    const-string v3, "fromParts"

    .line 300
    invoke-virtual {v2}, Li7/f;->m()Lq7/W;

    move-result-object v5

    .line 301
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 302
    new-instance v9, Lkotlin/Pair;

    invoke-static/range {v28 .. v28}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v13

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v9, v13, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 303
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_24

    if-eqz v0, :cond_50

    move-object v13, v0

    move-object/from16 v9, v28

    goto :goto_3c

    .line 304
    :cond_50
    :try_start_24
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v13, 0x0

    const/4 v15, 0x0

    .line 305
    invoke-static {v4, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    const/4 v9, 0x2

    new-array v13, v9, [Lh8/p;

    aput-object v0, v13, v15

    sget-object v0, Lh8/u;->l:Lh8/p$a;

    const/16 v21, 0x1

    aput-object v0, v13, v21

    invoke-static {v13}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_14

    move-object/from16 v9, v28

    const/4 v13, 0x0

    :try_start_25
    invoke-static {v9, v15, v0, v13}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 306
    sget-object v13, LH6/b$B;->a:LH6/b$B;

    .line 307
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 308
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_13

    goto :goto_3a

    :catchall_13
    move-exception v0

    goto :goto_39

    :catchall_14
    move-exception v0

    move-object/from16 v9, v28

    :goto_39
    :try_start_26
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 309
    :goto_3a
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_51

    const/4 v0, 0x0

    :cond_51
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_52

    goto :goto_3b

    .line 310
    :cond_52
    sget-object v0, Lkotlin/reflect/KTypeProjection;->c:Lkotlin/reflect/KTypeProjection$a;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v13

    invoke-virtual {v0, v13}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v13

    invoke-static {v8}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v15

    invoke-virtual {v0, v15}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v0

    invoke-static {v9, v13, v0}, Lkotlin/jvm/internal/F;->n(Ljava/lang/Class;Lkotlin/reflect/KTypeProjection;Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 311
    :goto_3b
    new-instance v13, Lq7/b;

    invoke-direct {v13, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 312
    :goto_3c
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 313
    new-instance v15, Lkotlin/Pair;

    move-object/from16 v22, v0

    invoke-static {v9}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v0

    move-object/from16 v32, v2

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v15, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 314
    invoke-virtual/range {v22 .. v22}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_24

    if-eqz v0, :cond_53

    move-object v2, v0

    goto :goto_3f

    .line 315
    :cond_53
    :try_start_27
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v2, 0x0

    const/4 v15, 0x0

    .line 316
    invoke-static {v4, v15, v2}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    move/from16 v25, v15

    const/4 v2, 0x2

    new-array v15, v2, [Lh8/p;

    aput-object v0, v15, v25

    sget-object v0, Lh8/u;->l:Lh8/p$a;

    const/16 v21, 0x1

    aput-object v0, v15, v21

    invoke-static {v15}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    move/from16 v15, v25

    const/4 v2, 0x0

    invoke-static {v9, v15, v0, v2}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 317
    sget-object v2, LH6/b$C;->a:LH6/b$C;

    .line 318
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v2}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 319
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_15

    goto :goto_3d

    :catchall_15
    move-exception v0

    :try_start_28
    sget-object v2, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 320
    :goto_3d
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_54

    const/4 v0, 0x0

    :cond_54
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_55

    goto :goto_3e

    .line 321
    :cond_55
    sget-object v0, Lkotlin/reflect/KTypeProjection;->c:Lkotlin/reflect/KTypeProjection$a;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v2

    invoke-virtual {v0, v2}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v2

    invoke-static {v8}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v15

    invoke-virtual {v0, v15}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v0

    invoke-static {v9, v2, v0}, Lkotlin/jvm/internal/F;->n(Ljava/lang/Class;Lkotlin/reflect/KTypeProjection;Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 322
    :goto_3e
    new-instance v2, Lq7/b;

    invoke-direct {v2, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 323
    :goto_3f
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 324
    new-instance v15, Lkotlin/Pair;

    move-object/from16 v22, v0

    invoke-static {v9}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v0

    move-object/from16 v23, v6

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v15, v0, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 325
    invoke-virtual/range {v22 .. v22}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_24

    if-eqz v0, :cond_56

    goto :goto_42

    .line 326
    :cond_56
    :try_start_29
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v6, 0x0

    const/4 v15, 0x0

    .line 327
    invoke-static {v4, v15, v6}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    move/from16 v25, v15

    const/4 v6, 0x2

    new-array v15, v6, [Lh8/p;

    aput-object v0, v15, v25

    sget-object v0, Lh8/u;->b:Lh8/p$a;

    const/4 v6, 0x1

    aput-object v0, v15, v6

    invoke-static {v15}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/4 v15, 0x0

    invoke-static {v9, v6, v0, v15}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 328
    sget-object v6, LH6/b$D;->a:LH6/b$D;

    .line 329
    new-instance v15, Lr7/d;

    invoke-direct {v15, v0, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 330
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_16

    goto :goto_40

    :catchall_16
    move-exception v0

    :try_start_2a
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 331
    :goto_40
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_57

    const/4 v0, 0x0

    :cond_57
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_58

    goto :goto_41

    .line 332
    :cond_58
    sget-object v0, Lkotlin/reflect/KTypeProjection;->c:Lkotlin/reflect/KTypeProjection$a;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v6

    invoke-virtual {v0, v6}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v6

    invoke-static {v14}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v15

    invoke-virtual {v0, v15}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    move-result-object v0

    invoke-static {v9, v6, v0}, Lkotlin/jvm/internal/F;->f(Ljava/lang/Class;Lkotlin/reflect/KTypeProjection;Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 333
    :goto_41
    new-instance v6, Lq7/b;

    invoke-direct {v6, v0, v5}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v6

    :goto_42
    filled-new-array {v13, v2, v0}, [Lq7/b;

    move-result-object v0

    .line 334
    sget-object v2, Lq7/U;->a:Lq7/U;

    .line 335
    invoke-virtual {v2}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lq7/S;

    if-eqz v5, :cond_59

    goto :goto_43

    .line 336
    :cond_59
    invoke-static {v1}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    move-result-object v5

    if-nez v5, :cond_5a

    const/4 v15, 0x0

    invoke-static {v1, v15}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    move-result-object v5

    .line 337
    :cond_5a
    new-instance v6, Lq7/S;

    invoke-direct {v6, v5}, Lq7/S;-><init>(Lq7/G;)V

    .line 338
    invoke-virtual {v2}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v5, v6

    .line 339
    :goto_43
    new-instance v2, LH6/b$E;

    move-object/from16 v6, p0

    invoke-direct {v2, v6}, LH6/b$E;-><init>(LH6/b;)V

    .line 340
    new-instance v6, Le7/r;

    invoke-direct {v6, v3, v0, v5, v2}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 341
    invoke-virtual/range {v32 .. v32}, LZ6/c;->y()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    const-string v2, "fromCombined"

    .line 343
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 344
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 345
    new-instance v5, Lkotlin/Pair;

    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v6

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v5, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 346
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_24

    if-eqz v0, :cond_5b

    move-object v4, v0

    goto :goto_46

    .line 347
    :cond_5b
    :try_start_2b
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v13, 0x0

    const/4 v15, 0x0

    .line 348
    invoke-static {v4, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 349
    sget-object v5, LH6/b$F;->a:LH6/b$F;

    .line 350
    new-instance v6, Lr7/d;

    invoke-direct {v6, v0, v5}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 351
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_17

    goto :goto_44

    :catchall_17
    move-exception v0

    :try_start_2c
    sget-object v5, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 352
    :goto_44
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5c

    const/4 v0, 0x0

    :cond_5c
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_5d

    goto :goto_45

    .line 353
    :cond_5d
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 354
    :goto_45
    new-instance v4, Lq7/b;

    invoke-direct {v4, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 355
    :goto_46
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 356
    new-instance v5, Lkotlin/Pair;

    invoke-static/range {v19 .. v19}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v6

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v5, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 357
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_24

    if-eqz v0, :cond_5e

    goto :goto_4a

    .line 358
    :cond_5e
    :try_start_2d
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 359
    sget-object v0, Lexpo/modules/crypto/aes/records/SealedDataConfig$a;->b:Lh8/k;
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_19

    move-object/from16 v5, v19

    const/4 v15, 0x1

    :try_start_2e
    invoke-static {v5, v15, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 360
    sget-object v6, LH6/b$G;->a:LH6/b$G;

    .line 361
    new-instance v9, Lr7/d;

    invoke-direct {v9, v0, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 362
    invoke-static {v9}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_18

    goto :goto_48

    :catchall_18
    move-exception v0

    goto :goto_47

    :catchall_19
    move-exception v0

    move-object/from16 v5, v19

    :goto_47
    :try_start_2f
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 363
    :goto_48
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5f

    const/4 v0, 0x0

    :cond_5f
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_60

    goto :goto_49

    .line 364
    :cond_60
    invoke-static {v5}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 365
    :goto_49
    new-instance v5, Lq7/b;

    invoke-direct {v5, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v5

    :goto_4a
    filled-new-array {v4, v0}, [Lq7/b;

    move-result-object v0

    .line 366
    sget-object v3, Lq7/U;->a:Lq7/U;

    .line 367
    invoke-virtual {v3}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lq7/S;

    if-eqz v4, :cond_61

    goto :goto_4b

    .line 368
    :cond_61
    invoke-static {v1}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    move-result-object v4

    if-nez v4, :cond_62

    const/4 v15, 0x0

    invoke-static {v1, v15}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    move-result-object v4

    .line 369
    :cond_62
    new-instance v5, Lq7/S;

    invoke-direct {v5, v4}, Lq7/S;-><init>(Lq7/G;)V

    .line 370
    invoke-virtual {v3}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v4, v5

    .line 371
    :goto_4b
    new-instance v3, LH6/b$H;

    invoke-direct {v3}, LH6/b$H;-><init>()V

    .line 372
    new-instance v5, Le7/r;

    invoke-direct {v5, v2, v0, v4, v3}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 373
    invoke-virtual/range {v32 .. v32}, LZ6/c;->y()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 374
    const-string v2, "iv"

    .line 375
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 376
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 377
    new-instance v4, Lkotlin/Pair;

    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v5

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 378
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_24

    if-eqz v0, :cond_63

    move-object v4, v0

    goto :goto_4e

    .line 379
    :cond_63
    :try_start_30
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v13, 0x0

    const/4 v15, 0x0

    .line 380
    invoke-static {v1, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 381
    sget-object v4, LH6/b$o;->a:LH6/b$o;

    .line 382
    new-instance v5, Lr7/d;

    invoke-direct {v5, v0, v4}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 383
    invoke-static {v5}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_1a

    goto :goto_4c

    :catchall_1a
    move-exception v0

    :try_start_31
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 384
    :goto_4c
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_64

    const/4 v0, 0x0

    :cond_64
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_65

    goto :goto_4d

    .line 385
    :cond_65
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 386
    :goto_4d
    new-instance v4, Lq7/b;

    invoke-direct {v4, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 387
    :goto_4e
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 388
    new-instance v5, Lkotlin/Pair;

    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v6

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v5, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 389
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_24

    if-eqz v0, :cond_66

    move-object/from16 v5, v18

    goto :goto_52

    .line 390
    :cond_66
    :try_start_32
    sget-object v0, Ll8/m;->b:Ll8/m$a;
    :try_end_32
    .catchall {:try_start_32 .. :try_end_32} :catchall_1c

    move-object/from16 v5, v18

    const/4 v13, 0x0

    const/4 v15, 0x1

    .line 391
    :try_start_33
    invoke-static {v5, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 392
    sget-object v6, LH6/b$p;->a:LH6/b$p;

    .line 393
    new-instance v9, Lr7/d;

    invoke-direct {v9, v0, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 394
    invoke-static {v9}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_33
    .catchall {:try_start_33 .. :try_end_33} :catchall_1b

    goto :goto_50

    :catchall_1b
    move-exception v0

    goto :goto_4f

    :catchall_1c
    move-exception v0

    move-object/from16 v5, v18

    :goto_4f
    :try_start_34
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 395
    :goto_50
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_67

    const/4 v0, 0x0

    :cond_67
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_68

    goto :goto_51

    .line 396
    :cond_68
    invoke-static {v5}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 397
    :goto_51
    new-instance v6, Lq7/b;

    invoke-direct {v6, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v6

    :goto_52
    filled-new-array {v4, v0}, [Lq7/b;

    move-result-object v0

    .line 398
    new-instance v3, LH6/b$q;

    invoke-direct {v3}, LH6/b$q;-><init>()V

    .line 399
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_69

    .line 400
    new-instance v4, Le7/l;

    invoke-direct {v4, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_53

    .line 401
    :cond_69
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6a

    .line 402
    new-instance v4, Le7/h;

    invoke-direct {v4, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_53

    .line 403
    :cond_6a
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6b

    .line 404
    new-instance v4, Le7/i;

    invoke-direct {v4, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_53

    .line 405
    :cond_6b
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6c

    .line 406
    new-instance v4, Le7/j;

    invoke-direct {v4, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_53

    .line 407
    :cond_6c
    invoke-static {v12, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6d

    .line 408
    new-instance v4, Le7/n;

    invoke-direct {v4, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_53

    .line 409
    :cond_6d
    new-instance v4, Le7/s;

    invoke-direct {v4, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 410
    :goto_53
    invoke-virtual/range {v32 .. v32}, Li7/f;->k()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 411
    const-string v2, "tag"

    .line 412
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 413
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 414
    new-instance v4, Lkotlin/Pair;

    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v6

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v4, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 415
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_34
    .catchall {:try_start_34 .. :try_end_34} :catchall_24

    if-eqz v0, :cond_6e

    move-object v4, v0

    goto :goto_56

    .line 416
    :cond_6e
    :try_start_35
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v13, 0x0

    const/4 v15, 0x0

    .line 417
    invoke-static {v1, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 418
    sget-object v4, LH6/b$r;->a:LH6/b$r;

    .line 419
    new-instance v6, Lr7/d;

    invoke-direct {v6, v0, v4}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 420
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_35
    .catchall {:try_start_35 .. :try_end_35} :catchall_1d

    goto :goto_54

    :catchall_1d
    move-exception v0

    :try_start_36
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 421
    :goto_54
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6f

    const/4 v0, 0x0

    :cond_6f
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_70

    goto :goto_55

    .line 422
    :cond_70
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 423
    :goto_55
    new-instance v4, Lq7/b;

    invoke-direct {v4, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 424
    :goto_56
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 425
    new-instance v6, Lkotlin/Pair;

    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v9

    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v6, v9, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 426
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_36
    .catchall {:try_start_36 .. :try_end_36} :catchall_24

    if-eqz v0, :cond_71

    goto :goto_59

    .line 427
    :cond_71
    :try_start_37
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v13, 0x0

    const/4 v15, 0x1

    .line 428
    invoke-static {v5, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 429
    sget-object v6, LH6/b$s;->a:LH6/b$s;

    .line 430
    new-instance v9, Lr7/d;

    invoke-direct {v9, v0, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 431
    invoke-static {v9}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_37
    .catchall {:try_start_37 .. :try_end_37} :catchall_1e

    goto :goto_57

    :catchall_1e
    move-exception v0

    :try_start_38
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 432
    :goto_57
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_72

    const/4 v0, 0x0

    :cond_72
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_73

    goto :goto_58

    .line 433
    :cond_73
    invoke-static {v5}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 434
    :goto_58
    new-instance v6, Lq7/b;

    invoke-direct {v6, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v6

    :goto_59
    filled-new-array {v4, v0}, [Lq7/b;

    move-result-object v0

    .line 435
    new-instance v3, LH6/b$t;

    invoke-direct {v3}, LH6/b$t;-><init>()V

    .line 436
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_74

    .line 437
    new-instance v4, Le7/l;

    invoke-direct {v4, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_5a

    .line 438
    :cond_74
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_75

    .line 439
    new-instance v4, Le7/h;

    invoke-direct {v4, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_5a

    .line 440
    :cond_75
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_76

    .line 441
    new-instance v4, Le7/i;

    invoke-direct {v4, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_5a

    .line 442
    :cond_76
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_77

    .line 443
    new-instance v4, Le7/j;

    invoke-direct {v4, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_5a

    .line 444
    :cond_77
    invoke-static {v12, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_78

    .line 445
    new-instance v4, Le7/n;

    invoke-direct {v4, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_5a

    .line 446
    :cond_78
    new-instance v4, Le7/s;

    invoke-direct {v4, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 447
    :goto_5a
    invoke-virtual/range {v32 .. v32}, Li7/f;->k()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 448
    const-string v2, "combined"

    .line 449
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 450
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 451
    new-instance v4, Lkotlin/Pair;

    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v6

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v4, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 452
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_38
    .catchall {:try_start_38 .. :try_end_38} :catchall_24

    if-eqz v0, :cond_79

    move-object v4, v0

    goto :goto_5d

    .line 453
    :cond_79
    :try_start_39
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v13, 0x0

    const/4 v15, 0x0

    .line 454
    invoke-static {v1, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 455
    sget-object v4, LH6/b$u;->a:LH6/b$u;

    .line 456
    new-instance v6, Lr7/d;

    invoke-direct {v6, v0, v4}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 457
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_39
    .catchall {:try_start_39 .. :try_end_39} :catchall_1f

    goto :goto_5b

    :catchall_1f
    move-exception v0

    :try_start_3a
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 458
    :goto_5b
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7a

    const/4 v0, 0x0

    :cond_7a
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_7b

    goto :goto_5c

    .line 459
    :cond_7b
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 460
    :goto_5c
    new-instance v4, Lq7/b;

    invoke-direct {v4, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 461
    :goto_5d
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 462
    new-instance v6, Lkotlin/Pair;

    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v9

    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v6, v9, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 463
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_3a
    .catchall {:try_start_3a .. :try_end_3a} :catchall_24

    if-eqz v0, :cond_7c

    goto :goto_60

    .line 464
    :cond_7c
    :try_start_3b
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v13, 0x0

    const/4 v15, 0x1

    .line 465
    invoke-static {v5, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 466
    sget-object v6, LH6/b$v;->a:LH6/b$v;

    .line 467
    new-instance v9, Lr7/d;

    invoke-direct {v9, v0, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 468
    invoke-static {v9}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3b
    .catchall {:try_start_3b .. :try_end_3b} :catchall_20

    goto :goto_5e

    :catchall_20
    move-exception v0

    :try_start_3c
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 469
    :goto_5e
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7d

    const/4 v0, 0x0

    :cond_7d
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_7e

    goto :goto_5f

    .line 470
    :cond_7e
    invoke-static {v5}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 471
    :goto_5f
    new-instance v5, Lq7/b;

    invoke-direct {v5, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v5

    :goto_60
    filled-new-array {v4, v0}, [Lq7/b;

    move-result-object v0

    .line 472
    new-instance v3, LH6/b$w;

    invoke-direct {v3}, LH6/b$w;-><init>()V

    .line 473
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7f

    .line 474
    new-instance v4, Le7/l;

    invoke-direct {v4, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_61

    .line 475
    :cond_7f
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_80

    .line 476
    new-instance v4, Le7/h;

    invoke-direct {v4, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_61

    .line 477
    :cond_80
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_81

    .line 478
    new-instance v4, Le7/i;

    invoke-direct {v4, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_61

    .line 479
    :cond_81
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_82

    .line 480
    new-instance v4, Le7/j;

    invoke-direct {v4, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_61

    .line 481
    :cond_82
    invoke-static {v12, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_83

    .line 482
    new-instance v4, Le7/n;

    invoke-direct {v4, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_61

    .line 483
    :cond_83
    new-instance v4, Le7/s;

    invoke-direct {v4, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 484
    :goto_61
    invoke-virtual/range {v32 .. v32}, Li7/f;->k()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 485
    const-string v2, "ciphertext"

    .line 486
    invoke-virtual/range {v32 .. v32}, Li7/f;->m()Lq7/W;

    move-result-object v3

    .line 487
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 488
    new-instance v4, Lkotlin/Pair;

    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v5

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 489
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_3c
    .catchall {:try_start_3c .. :try_end_3c} :catchall_24

    if-eqz v0, :cond_84

    move-object v1, v0

    goto :goto_64

    .line 490
    :cond_84
    :try_start_3d
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    const/4 v13, 0x0

    const/4 v15, 0x0

    .line 491
    invoke-static {v1, v15, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 492
    sget-object v4, LH6/b$l;->a:LH6/b$l;

    .line 493
    new-instance v5, Lr7/d;

    invoke-direct {v5, v0, v4}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 494
    invoke-static {v5}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3d
    .catchall {:try_start_3d .. :try_end_3d} :catchall_21

    goto :goto_62

    :catchall_21
    move-exception v0

    :try_start_3e
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 495
    :goto_62
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_85

    const/4 v0, 0x0

    :cond_85
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_86

    goto :goto_63

    .line 496
    :cond_86
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 497
    :goto_63
    new-instance v1, Lq7/b;

    invoke-direct {v1, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 498
    :goto_64
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 499
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    move-result-object v5

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 500
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq7/b;
    :try_end_3e
    .catchall {:try_start_3e .. :try_end_3e} :catchall_24

    if-eqz v0, :cond_87

    goto :goto_68

    .line 501
    :cond_87
    :try_start_3f
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 502
    sget-object v0, Lexpo/modules/crypto/aes/records/CiphertextOptions$a;->b:Lh8/k;
    :try_end_3f
    .catchall {:try_start_3f .. :try_end_3f} :catchall_23

    move-object/from16 v4, v17

    const/4 v15, 0x1

    :try_start_40
    invoke-static {v4, v15, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    move-result-object v0

    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    move-result-object v0

    .line 503
    sget-object v5, LH6/b$m;->a:LH6/b$m;

    .line 504
    new-instance v6, Lr7/d;

    invoke-direct {v6, v0, v5}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 505
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_40
    .catchall {:try_start_40 .. :try_end_40} :catchall_22

    goto :goto_66

    :catchall_22
    move-exception v0

    goto :goto_65

    :catchall_23
    move-exception v0

    move-object/from16 v4, v17

    :goto_65
    :try_start_41
    sget-object v5, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 506
    :goto_66
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_88

    const/4 v0, 0x0

    :cond_88
    check-cast v0, Lr7/d;

    if-eqz v0, :cond_89

    goto :goto_67

    .line 507
    :cond_89
    invoke-static {v4}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    move-result-object v0

    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    move-result-object v0

    .line 508
    :goto_67
    new-instance v4, Lq7/b;

    invoke-direct {v4, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    move-object v0, v4

    :goto_68
    filled-new-array {v1, v0}, [Lq7/b;

    move-result-object v0

    .line 509
    new-instance v1, LH6/b$n;

    invoke-direct {v1}, LH6/b$n;-><init>()V

    .line 510
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8a

    .line 511
    new-instance v3, Le7/l;

    invoke-direct {v3, v2, v0, v1}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_69

    .line 512
    :cond_8a
    invoke-static {v12, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8b

    .line 513
    new-instance v3, Le7/h;

    invoke-direct {v3, v2, v0, v1}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_69

    .line 514
    :cond_8b
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8c

    .line 515
    new-instance v3, Le7/i;

    invoke-direct {v3, v2, v0, v1}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_69

    .line 516
    :cond_8c
    invoke-static {v12, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8d

    .line 517
    new-instance v3, Le7/j;

    invoke-direct {v3, v2, v0, v1}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_69

    .line 518
    :cond_8d
    invoke-static {v12, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8e

    .line 519
    new-instance v3, Le7/n;

    invoke-direct {v3, v2, v0, v1}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_69

    .line 520
    :cond_8e
    new-instance v3, Le7/s;

    invoke-direct {v3, v2, v0, v1}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 521
    :goto_69
    invoke-virtual/range {v32 .. v32}, Li7/f;->k()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 522
    const-string v0, "combinedSize"

    .line 523
    new-instance v1, Li7/m;

    invoke-virtual/range {v32 .. v32}, LZ6/c;->w()Lq7/b;

    move-result-object v2

    invoke-virtual {v2}, Lq7/b;->g()Lr7/d;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Li7/m;-><init>(Lr7/d;Ljava/lang/String;)V

    .line 524
    new-instance v2, Le7/r;

    new-instance v3, Lq7/b;

    invoke-virtual {v1}, Li7/m;->d()Lr7/d;

    move-result-object v4

    const/4 v9, 0x2

    const/4 v15, 0x0

    invoke-direct {v3, v4, v15, v9, v15}, Lq7/b;-><init>(Lr7/d;Lq7/W;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    filled-new-array {v3}, [Lq7/b;

    move-result-object v3

    .line 525
    sget-object v4, Lq7/U;->a:Lq7/U;

    .line 526
    invoke-virtual {v4}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v5

    move-object/from16 v6, v16

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lq7/S;

    if-eqz v5, :cond_8f

    goto :goto_6a

    .line 527
    :cond_8f
    invoke-static {v6}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    move-result-object v5

    if-nez v5, :cond_90

    const/4 v15, 0x0

    invoke-static {v6, v15}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    move-result-object v5

    .line 528
    :cond_90
    new-instance v7, Lq7/S;

    invoke-direct {v7, v5}, Lq7/S;-><init>(Lq7/G;)V

    .line 529
    invoke-virtual {v4}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v5, v7

    .line 530
    :goto_6a
    new-instance v7, LH6/b$y;

    invoke-direct {v7}, LH6/b$y;-><init>()V

    move-object/from16 v8, v23

    .line 531
    invoke-direct {v2, v8, v3, v5, v7}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 532
    invoke-virtual {v1}, Li7/m;->d()Lr7/d;

    move-result-object v3

    invoke-virtual {v2, v3}, Le7/a;->l(Lr7/d;)V

    const/4 v15, 0x1

    .line 533
    invoke-virtual {v2, v15}, Le7/a;->k(Z)V

    .line 534
    invoke-virtual {v1, v2}, Li7/l;->b(Le7/r;)V

    .line 535
    invoke-virtual/range {v32 .. v32}, Li7/f;->o()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 536
    const-string v0, "ivSize"

    .line 537
    new-instance v1, Li7/m;

    invoke-virtual/range {v32 .. v32}, LZ6/c;->w()Lq7/b;

    move-result-object v2

    invoke-virtual {v2}, Lq7/b;->g()Lr7/d;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Li7/m;-><init>(Lr7/d;Ljava/lang/String;)V

    .line 538
    new-instance v2, Le7/r;

    new-instance v3, Lq7/b;

    invoke-virtual {v1}, Li7/m;->d()Lr7/d;

    move-result-object v5

    const/4 v9, 0x2

    const/4 v15, 0x0

    invoke-direct {v3, v5, v15, v9, v15}, Lq7/b;-><init>(Lr7/d;Lq7/W;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    filled-new-array {v3}, [Lq7/b;

    move-result-object v3

    .line 539
    invoke-virtual {v4}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lq7/S;

    if-eqz v5, :cond_91

    goto :goto_6b

    .line 540
    :cond_91
    invoke-static {v6}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    move-result-object v5

    if-nez v5, :cond_92

    const/4 v15, 0x0

    invoke-static {v6, v15}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    move-result-object v5

    .line 541
    :cond_92
    new-instance v7, Lq7/S;

    invoke-direct {v7, v5}, Lq7/S;-><init>(Lq7/G;)V

    .line 542
    invoke-virtual {v4}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v5, v7

    .line 543
    :goto_6b
    new-instance v7, LH6/b$z;

    invoke-direct {v7}, LH6/b$z;-><init>()V

    .line 544
    invoke-direct {v2, v8, v3, v5, v7}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 545
    invoke-virtual {v1}, Li7/m;->d()Lr7/d;

    move-result-object v3

    invoke-virtual {v2, v3}, Le7/a;->l(Lr7/d;)V

    const/4 v15, 0x1

    .line 546
    invoke-virtual {v2, v15}, Le7/a;->k(Z)V

    .line 547
    invoke-virtual {v1, v2}, Li7/l;->b(Le7/r;)V

    .line 548
    invoke-virtual/range {v32 .. v32}, Li7/f;->o()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 549
    const-string v0, "tagSize"

    .line 550
    new-instance v1, Li7/m;

    invoke-virtual/range {v32 .. v32}, LZ6/c;->w()Lq7/b;

    move-result-object v2

    invoke-virtual {v2}, Lq7/b;->g()Lr7/d;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Li7/m;-><init>(Lr7/d;Ljava/lang/String;)V

    .line 551
    new-instance v2, Le7/r;

    new-instance v3, Lq7/b;

    invoke-virtual {v1}, Li7/m;->d()Lr7/d;

    move-result-object v5

    const/4 v9, 0x2

    const/4 v15, 0x0

    invoke-direct {v3, v5, v15, v9, v15}, Lq7/b;-><init>(Lr7/d;Lq7/W;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    filled-new-array {v3}, [Lq7/b;

    move-result-object v3

    .line 552
    invoke-virtual {v4}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lq7/S;

    if-eqz v5, :cond_93

    goto :goto_6c

    .line 553
    :cond_93
    invoke-static {v6}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    move-result-object v5

    if-nez v5, :cond_94

    const/4 v15, 0x0

    invoke-static {v6, v15}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    move-result-object v5

    .line 554
    :cond_94
    new-instance v7, Lq7/S;

    invoke-direct {v7, v5}, Lq7/S;-><init>(Lq7/G;)V

    .line 555
    invoke-virtual {v4}, Lq7/U;->a()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v5, v7

    .line 556
    :goto_6c
    new-instance v4, LH6/b$A;

    invoke-direct {v4}, LH6/b$A;-><init>()V

    .line 557
    invoke-direct {v2, v8, v3, v5, v4}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 558
    invoke-virtual {v1}, Li7/m;->d()Lr7/d;

    move-result-object v3

    invoke-virtual {v2, v3}, Le7/a;->l(Lr7/d;)V

    const/4 v15, 0x1

    .line 559
    invoke-virtual {v2, v15}, Le7/a;->k(Z)V

    .line 560
    invoke-virtual {v1, v2}, Li7/l;->b(Le7/r;)V

    .line 561
    invoke-virtual/range {v32 .. v32}, Li7/f;->o()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 562
    invoke-virtual/range {v20 .. v20}, Lh7/a;->u()Ljava/util/List;

    move-result-object v0

    invoke-virtual/range {v32 .. v32}, LZ6/c;->t()LZ6/d;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 563
    invoke-virtual/range {v20 .. v20}, Lh7/a;->t()Lh7/e;

    move-result-object v0
    :try_end_41
    .catchall {:try_start_41 .. :try_end_41} :catchall_24

    .line 564
    invoke-static {}, Lz0/a;->d()V

    return-object v0

    .line 565
    :cond_95
    :try_start_42
    new-instance v0, Ljava/lang/IllegalArgumentException;

    move-object/from16 v1, v26

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_96
    move-object v1, v2

    .line 566
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_42
    .catchall {:try_start_42 .. :try_end_42} :catchall_24

    :catchall_24
    move-exception v0

    .line 567
    invoke-static {}, Lz0/a;->d()V

    throw v0
.end method
