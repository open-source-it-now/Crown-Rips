.class public final enum Lq0/j;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final enum a:Lq0/j;

.field public static final enum b:Lq0/j;

.field private static final synthetic c:[Lq0/j;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lq0/j;

    .line 2
    .line 3
    const-string v1, "ASC"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lq0/j;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lq0/j;->a:Lq0/j;

    .line 10
    .line 11
    new-instance v0, Lq0/j;

    .line 12
    .line 13
    const-string v1, "DESC"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lq0/j;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lq0/j;->b:Lq0/j;

    .line 20
    .line 21
    invoke-static {}, Lq0/j;->a()[Lq0/j;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lq0/j;->c:[Lq0/j;

    .line 26
    .line 27
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final synthetic a()[Lq0/j;
    .locals 2

    .line 1
    sget-object v0, Lq0/j;->a:Lq0/j;

    .line 2
    .line 3
    sget-object v1, Lq0/j;->b:Lq0/j;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lq0/j;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lq0/j;
    .locals 1

    .line 1
    const-class v0, Lq0/j;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lq0/j;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lq0/j;
    .locals 1

    .line 1
    sget-object v0, Lq0/j;->c:[Lq0/j;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lq0/j;

    .line 8
    .line 9
    return-object v0
.end method
