.class public final enum Lr4/a;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Le3/h;


# static fields
.field public static final enum b:Lr4/a;

.field private static final synthetic c:[Lr4/a;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lr4/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0x133c6b1

    .line 5
    .line 6
    .line 7
    const-string v3, "SHARE_CAMERA_EFFECT"

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2}, Lr4/a;-><init>(Ljava/lang/String;II)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lr4/a;->b:Lr4/a;

    .line 13
    .line 14
    invoke-static {}, Lr4/a;->c()[Lr4/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lr4/a;->c:[Lr4/a;

    .line 19
    .line 20
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lr4/a;->a:I

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic c()[Lr4/a;
    .locals 1

    .line 1
    sget-object v0, Lr4/a;->b:Lr4/a;

    .line 2
    .line 3
    filled-new-array {v0}, [Lr4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lr4/a;
    .locals 1

    .line 1
    const-class v0, Lr4/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lr4/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lr4/a;
    .locals 1

    .line 1
    sget-object v0, Lr4/a;->c:[Lr4/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lr4/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    iget p0, p0, Lr4/a;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "com.facebook.platform.action.request.CAMERA_EFFECT"

    .line 2
    .line 3
    return-object p0
.end method
