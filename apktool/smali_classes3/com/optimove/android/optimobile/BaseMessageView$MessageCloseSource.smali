.class public final enum Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/BaseMessageView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401c
    name = "MessageCloseSource"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

.field public static final enum CLIENT:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

.field public static final enum HARDWARE:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;


# direct methods
.method private static synthetic $values()[Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->HARDWARE:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->CLIENT:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 2
    .line 3
    const-string v1, "HARDWARE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->HARDWARE:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 10
    .line 11
    new-instance v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 12
    .line 13
    const-string v1, "CLIENT"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->CLIENT:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 20
    .line 21
    invoke-static {}, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->$values()[Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->$VALUES:[Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 26
    .line 27
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;
    .locals 1

    .line 1
    const-class v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->$VALUES:[Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 8
    .line 9
    return-object v0
.end method
