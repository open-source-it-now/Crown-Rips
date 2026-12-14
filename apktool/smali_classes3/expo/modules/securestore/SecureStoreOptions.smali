.class public final Lexpo/modules/securestore/SecureStoreOptions;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk7/e;
.implements Ljava/io/Serializable;
.implements Lh8/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/securestore/SecureStoreOptions$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0014\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001eB%\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0013\u0010\u000c\u001a\u0006\u0012\u0002\u0008\u00030\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0005\u0010\u000e\u0012\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R(\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0006\u0010\u000e\u0012\u0004\u0008\u0017\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0010\"\u0004\u0008\u0016\u0010\u0012R(\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0008\u0010\u0018\u0012\u0004\u0008\u001d\u0010\u0014\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001f"
    }
    d2 = {
        "Lexpo/modules/securestore/SecureStoreOptions;",
        "Lk7/e;",
        "Ljava/io/Serializable;",
        "Lh8/l;",
        "",
        "authenticationPrompt",
        "keychainService",
        "",
        "requireAuthentication",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Z)V",
        "Lh8/k;",
        "getIntrospectionData",
        "()Lh8/k;",
        "Ljava/lang/String;",
        "getAuthenticationPrompt",
        "()Ljava/lang/String;",
        "setAuthenticationPrompt",
        "(Ljava/lang/String;)V",
        "getAuthenticationPrompt$annotations",
        "()V",
        "getKeychainService",
        "setKeychainService",
        "getKeychainService$annotations",
        "Z",
        "getRequireAuthentication",
        "()Z",
        "setRequireAuthentication",
        "(Z)V",
        "getRequireAuthentication$annotations",
        "a",
        "expo-secure-store_release"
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
.field public authenticationPrompt:Ljava/lang/String;

.field public keychainService:Ljava/lang/String;

.field public requireAuthentication:Z


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lexpo/modules/securestore/SecureStoreOptions;-><init>(Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    const-string v0, "authenticationPrompt"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keychainService"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lexpo/modules/securestore/SecureStoreOptions;->authenticationPrompt:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lexpo/modules/securestore/SecureStoreOptions;->keychainService:Ljava/lang/String;

    .line 5
    iput-boolean p3, p0, Lexpo/modules/securestore/SecureStoreOptions;->requireAuthentication:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 6
    const-string p1, " "

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    .line 7
    const-string p2, "key_v1"

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    const/4 p3, 0x0

    .line 8
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lexpo/modules/securestore/SecureStoreOptions;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public static synthetic getAuthenticationPrompt$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getKeychainService$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getRequireAuthentication$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final getAuthenticationPrompt()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/securestore/SecureStoreOptions;->authenticationPrompt:Ljava/lang/String;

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
    sget-object p0, Lexpo/modules/securestore/SecureStoreOptions$a;->b:Lh8/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeychainService()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/securestore/SecureStoreOptions;->keychainService:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRequireAuthentication()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lexpo/modules/securestore/SecureStoreOptions;->requireAuthentication:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setAuthenticationPrompt(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lexpo/modules/securestore/SecureStoreOptions;->authenticationPrompt:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setKeychainService(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lexpo/modules/securestore/SecureStoreOptions;->keychainService:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setRequireAuthentication(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lexpo/modules/securestore/SecureStoreOptions;->requireAuthentication:Z

    .line 2
    .line 3
    return-void
.end method
