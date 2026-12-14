.class public LE/a$e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field private final a:Ljava/security/Signature;

.field private final b:Ljavax/crypto/Cipher;

.field private final c:Ljavax/crypto/Mac;


# direct methods
.method public constructor <init>(Ljava/security/Signature;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LE/a$e;->a:Ljava/security/Signature;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, LE/a$e;->b:Ljavax/crypto/Cipher;

    .line 4
    iput-object p1, p0, LE/a$e;->c:Ljavax/crypto/Mac;

    return-void
.end method

.method public constructor <init>(Ljavax/crypto/Cipher;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LE/a$e;->b:Ljavax/crypto/Cipher;

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, LE/a$e;->a:Ljava/security/Signature;

    .line 8
    iput-object p1, p0, LE/a$e;->c:Ljavax/crypto/Mac;

    return-void
.end method

.method public constructor <init>(Ljavax/crypto/Mac;)V
    .locals 0

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, LE/a$e;->c:Ljavax/crypto/Mac;

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, LE/a$e;->b:Ljavax/crypto/Cipher;

    .line 12
    iput-object p1, p0, LE/a$e;->a:Ljava/security/Signature;

    return-void
.end method


# virtual methods
.method public a()Ljavax/crypto/Cipher;
    .locals 0

    .line 1
    iget-object p0, p0, LE/a$e;->b:Ljavax/crypto/Cipher;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Ljavax/crypto/Mac;
    .locals 0

    .line 1
    iget-object p0, p0, LE/a$e;->c:Ljavax/crypto/Mac;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/security/Signature;
    .locals 0

    .line 1
    iget-object p0, p0, LE/a$e;->a:Ljava/security/Signature;

    .line 2
    .line 3
    return-object p0
.end method
