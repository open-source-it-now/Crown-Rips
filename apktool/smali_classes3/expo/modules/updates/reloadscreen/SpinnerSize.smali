.class public final enum Lexpo/modules/updates/reloadscreen/SpinnerSize;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lexpo/modules/kotlin/types/Enumerable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/updates/reloadscreen/SpinnerSize$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lexpo/modules/updates/reloadscreen/SpinnerSize;",
        ">;",
        "Lexpo/modules/kotlin/types/Enumerable;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0000\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0006\u0010\u000c\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\u000e"
    }
    d2 = {
        "Lexpo/modules/updates/reloadscreen/SpinnerSize;",
        "Lexpo/modules/kotlin/types/Enumerable;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "getValue",
        "()Ljava/lang/String;",
        "SMALL",
        "MEDIUM",
        "LARGE",
        "getSize",
        "",
        "expo-updates_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lexpo/modules/updates/reloadscreen/SpinnerSize;

.field public static final enum LARGE:Lexpo/modules/updates/reloadscreen/SpinnerSize;

.field public static final enum MEDIUM:Lexpo/modules/updates/reloadscreen/SpinnerSize;

.field public static final enum SMALL:Lexpo/modules/updates/reloadscreen/SpinnerSize;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lexpo/modules/updates/reloadscreen/SpinnerSize;
    .locals 3

    .line 1
    sget-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->SMALL:Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 2
    .line 3
    sget-object v1, Lexpo/modules/updates/reloadscreen/SpinnerSize;->MEDIUM:Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 4
    .line 5
    sget-object v2, Lexpo/modules/updates/reloadscreen/SpinnerSize;->LARGE:Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "small"

    .line 5
    .line 6
    const-string v3, "SMALL"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/updates/reloadscreen/SpinnerSize;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->SMALL:Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 12
    .line 13
    new-instance v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "medium"

    .line 17
    .line 18
    const-string v3, "MEDIUM"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/updates/reloadscreen/SpinnerSize;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->MEDIUM:Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 24
    .line 25
    new-instance v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "large"

    .line 29
    .line 30
    const-string v3, "LARGE"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/updates/reloadscreen/SpinnerSize;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->LARGE:Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 36
    .line 37
    invoke-static {}, Lexpo/modules/updates/reloadscreen/SpinnerSize;->$values()[Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->$VALUES:[Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 42
    .line 43
    invoke-static {v0}, Lq8/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 48
    .line 49
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries;"
        }
    .end annotation

    .line 1
    sget-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lexpo/modules/updates/reloadscreen/SpinnerSize;
    .locals 1

    .line 1
    const-class v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lexpo/modules/updates/reloadscreen/SpinnerSize;
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->$VALUES:[Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lexpo/modules/updates/reloadscreen/SpinnerSize;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getSize()I
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/updates/reloadscreen/SpinnerSize$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p0, v0, :cond_0

    .line 17
    .line 18
    const/16 p0, 0x48

    .line 19
    .line 20
    return p0

    .line 21
    :cond_0
    new-instance p0, Ll8/k;

    .line 22
    .line 23
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    const/16 p0, 0x30

    .line 28
    .line 29
    return p0

    .line 30
    :cond_2
    const/16 p0, 0x18

    .line 31
    .line 32
    return p0
.end method

.method public final getValue()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/reloadscreen/SpinnerSize;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
