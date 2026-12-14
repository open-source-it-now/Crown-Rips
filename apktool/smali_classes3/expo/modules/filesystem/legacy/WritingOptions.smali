.class public final Lexpo/modules/filesystem/legacy/WritingOptions;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk7/e;
.implements Lh8/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/filesystem/legacy/WritingOptions$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000c\u0008\u0087\u0008\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u001b\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\n\u001a\u0006\u0012\u0002\u0008\u00030\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0010\u0010\u000c\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ$\u0010\u0010\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00052\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u00d6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\u001c\u0012\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008\u001d\u0010\rR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010 \u0012\u0004\u0008\"\u0010\u001f\u001a\u0004\u0008!\u0010\u000f\u00a8\u0006$"
    }
    d2 = {
        "Lexpo/modules/filesystem/legacy/WritingOptions;",
        "Lk7/e;",
        "Lh8/l;",
        "Lexpo/modules/filesystem/legacy/EncodingType;",
        "encoding",
        "",
        "append",
        "<init>",
        "(Lexpo/modules/filesystem/legacy/EncodingType;Z)V",
        "Lh8/k;",
        "getIntrospectionData",
        "()Lh8/k;",
        "component1",
        "()Lexpo/modules/filesystem/legacy/EncodingType;",
        "component2",
        "()Z",
        "copy",
        "(Lexpo/modules/filesystem/legacy/EncodingType;Z)Lexpo/modules/filesystem/legacy/WritingOptions;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lexpo/modules/filesystem/legacy/EncodingType;",
        "getEncoding",
        "getEncoding$annotations",
        "()V",
        "Z",
        "getAppend",
        "getAppend$annotations",
        "a",
        "expo-file-system_release"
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
.field public append:Z

.field public encoding:Lexpo/modules/filesystem/legacy/EncodingType;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1, v2}, Lexpo/modules/filesystem/legacy/WritingOptions;-><init>(Lexpo/modules/filesystem/legacy/EncodingType;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lexpo/modules/filesystem/legacy/EncodingType;Z)V
    .locals 1

    const-string v0, "encoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->encoding:Lexpo/modules/filesystem/legacy/EncodingType;

    .line 4
    iput-boolean p2, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->append:Z

    return-void
.end method

.method public synthetic constructor <init>(Lexpo/modules/filesystem/legacy/EncodingType;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Lexpo/modules/filesystem/legacy/EncodingType;->UTF8:Lexpo/modules/filesystem/legacy/EncodingType;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const/4 p2, 0x0

    .line 6
    :cond_1
    invoke-direct {p0, p1, p2}, Lexpo/modules/filesystem/legacy/WritingOptions;-><init>(Lexpo/modules/filesystem/legacy/EncodingType;Z)V

    return-void
.end method

.method public static synthetic copy$default(Lexpo/modules/filesystem/legacy/WritingOptions;Lexpo/modules/filesystem/legacy/EncodingType;ZILjava/lang/Object;)Lexpo/modules/filesystem/legacy/WritingOptions;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->encoding:Lexpo/modules/filesystem/legacy/EncodingType;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->append:Z

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/filesystem/legacy/WritingOptions;->copy(Lexpo/modules/filesystem/legacy/EncodingType;Z)Lexpo/modules/filesystem/legacy/WritingOptions;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static synthetic getAppend$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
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
.method public final component1()Lexpo/modules/filesystem/legacy/EncodingType;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->encoding:Lexpo/modules/filesystem/legacy/EncodingType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->append:Z

    .line 2
    .line 3
    return p0
.end method

.method public final copy(Lexpo/modules/filesystem/legacy/EncodingType;Z)Lexpo/modules/filesystem/legacy/WritingOptions;
    .locals 0

    .line 1
    const-string p0, "encoding"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lexpo/modules/filesystem/legacy/WritingOptions;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lexpo/modules/filesystem/legacy/WritingOptions;-><init>(Lexpo/modules/filesystem/legacy/EncodingType;Z)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lexpo/modules/filesystem/legacy/WritingOptions;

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
    check-cast p1, Lexpo/modules/filesystem/legacy/WritingOptions;

    .line 12
    .line 13
    iget-object v1, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->encoding:Lexpo/modules/filesystem/legacy/EncodingType;

    .line 14
    .line 15
    iget-object v3, p1, Lexpo/modules/filesystem/legacy/WritingOptions;->encoding:Lexpo/modules/filesystem/legacy/EncodingType;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean p0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->append:Z

    .line 21
    .line 22
    iget-boolean p1, p1, Lexpo/modules/filesystem/legacy/WritingOptions;->append:Z

    .line 23
    .line 24
    if-eq p0, p1, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    return v0
.end method

.method public final getAppend()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->append:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getEncoding()Lexpo/modules/filesystem/legacy/EncodingType;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->encoding:Lexpo/modules/filesystem/legacy/EncodingType;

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
    sget-object p0, Lexpo/modules/filesystem/legacy/WritingOptions$a;->b:Lh8/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->encoding:Lexpo/modules/filesystem/legacy/EncodingType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-boolean p0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->append:Z

    .line 10
    .line 11
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr v0, p0

    .line 16
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->encoding:Lexpo/modules/filesystem/legacy/EncodingType;

    .line 2
    .line 3
    iget-boolean p0, p0, Lexpo/modules/filesystem/legacy/WritingOptions;->append:Z

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "WritingOptions(encoding="

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, ", append="

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p0, ")"

    .line 27
    .line 28
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method
