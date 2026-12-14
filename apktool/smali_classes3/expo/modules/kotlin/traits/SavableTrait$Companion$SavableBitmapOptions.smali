.class public final Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk7/e;
.implements Lh8/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0087\u0008\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001aB\u0011\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0013\u0010\u0008\u001a\u0006\u0012\u0002\u0008\u00030\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u00d6\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u000bJ\u001a\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u000b\u00a8\u0006\u001b"
    }
    d2 = {
        "expo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions",
        "Lk7/e;",
        "Lh8/l;",
        "",
        "compression",
        "<init>",
        "(I)V",
        "Lh8/k;",
        "getIntrospectionData",
        "()Lh8/k;",
        "component1",
        "()I",
        "Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;",
        "copy",
        "(I)Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "getCompression",
        "a",
        "expo-modules-core_release"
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
.field public compression:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->compression:I

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0x64

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;-><init>(I)V

    return-void
.end method

.method public static synthetic copy$default(Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;IILjava/lang/Object;)Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->compression:I

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->copy(I)Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final component1()I
    .locals 0

    .line 1
    iget p0, p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->compression:I

    .line 2
    .line 3
    return p0
.end method

.method public final copy(I)Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;
    .locals 0

    .line 1
    new-instance p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;

    .line 12
    .line 13
    iget p0, p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->compression:I

    .line 14
    .line 15
    iget p1, p1, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->compression:I

    .line 16
    .line 17
    if-eq p0, p1, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    return v0
.end method

.method public final getCompression()I
    .locals 0

    .line 1
    iget p0, p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->compression:I

    .line 2
    .line 3
    return p0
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
    sget-object p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions$a;->b:Lh8/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget p0, p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->compression:I

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget p0, p0, Lexpo/modules/kotlin/traits/SavableTrait$Companion$SavableBitmapOptions;->compression:I

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "SavableBitmapOptions(compression="

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p0, ")"

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
