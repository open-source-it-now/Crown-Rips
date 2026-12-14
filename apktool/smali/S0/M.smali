.class public final enum LS0/M;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum b:LS0/M;

.field private static final synthetic c:[LS0/M;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LS0/M;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x13

    .line 5
    .line 6
    const-string v3, "MergePathsApi19"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LS0/M;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LS0/M;->b:LS0/M;

    .line 12
    .line 13
    invoke-static {}, LS0/M;->a()[LS0/M;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LS0/M;->c:[LS0/M;

    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LS0/M;->a:I

    .line 5
    .line 6
    return-void
.end method

.method private static synthetic a()[LS0/M;
    .locals 1

    .line 1
    sget-object v0, LS0/M;->b:LS0/M;

    .line 2
    .line 3
    filled-new-array {v0}, [LS0/M;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LS0/M;
    .locals 1

    .line 1
    const-class v0, LS0/M;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS0/M;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LS0/M;
    .locals 1

    .line 1
    sget-object v0, LS0/M;->c:[LS0/M;

    .line 2
    .line 3
    invoke-virtual {v0}, [LS0/M;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LS0/M;

    .line 8
    .line 9
    return-object v0
.end method
