.class public final Lexpo/modules/crypto/DigestOptions;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk7/e;
.implements Lh8/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/crypto/DigestOptions$Encoding;,
        Lexpo/modules/crypto/DigestOptions$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0010\u0011B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R(\u0010\t\u001a\u00020\u00088\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\t\u0010\n\u0012\u0004\u0008\u000f\u0010\u0004\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0012"
    }
    d2 = {
        "Lexpo/modules/crypto/DigestOptions;",
        "Lk7/e;",
        "Lh8/l;",
        "<init>",
        "()V",
        "Lh8/k;",
        "getIntrospectionData",
        "()Lh8/k;",
        "Lexpo/modules/crypto/DigestOptions$Encoding;",
        "encoding",
        "Lexpo/modules/crypto/DigestOptions$Encoding;",
        "getEncoding",
        "()Lexpo/modules/crypto/DigestOptions$Encoding;",
        "setEncoding",
        "(Lexpo/modules/crypto/DigestOptions$Encoding;)V",
        "getEncoding$annotations",
        "Encoding",
        "a",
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
.field public encoding:Lexpo/modules/crypto/DigestOptions$Encoding;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lexpo/modules/crypto/DigestOptions$Encoding;->HEX:Lexpo/modules/crypto/DigestOptions$Encoding;

    .line 5
    .line 6
    iput-object v0, p0, Lexpo/modules/crypto/DigestOptions;->encoding:Lexpo/modules/crypto/DigestOptions$Encoding;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic getEncoding$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final getEncoding()Lexpo/modules/crypto/DigestOptions$Encoding;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/crypto/DigestOptions;->encoding:Lexpo/modules/crypto/DigestOptions$Encoding;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIntrospectionData()Lh8/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh8/k;"
        }
    .end annotation

    .line 1
    sget-object p0, Lexpo/modules/crypto/DigestOptions$a;->b:Lh8/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setEncoding(Lexpo/modules/crypto/DigestOptions$Encoding;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lexpo/modules/crypto/DigestOptions;->encoding:Lexpo/modules/crypto/DigestOptions$Encoding;

    .line 7
    .line 8
    return-void
.end method
