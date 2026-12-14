.class public final enum LU8/U$b;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU8/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation


# static fields
.field public static final enum c:LU8/U$b;

.field public static final enum d:LU8/U$b;

.field public static final enum e:LU8/U$b;

.field private static final synthetic f:[LU8/U$b;

.field private static final synthetic i:Lkotlin/enums/EnumEntries;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LU8/U$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "Ljava/util/Collection<+Ljava/lang/Object;>;"

    .line 5
    .line 6
    const-string v3, "ONE_COLLECTION_PARAMETER"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2, v1}, LU8/U$b;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LU8/U$b;->c:LU8/U$b;

    .line 12
    .line 13
    new-instance v0, LU8/U$b;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const-string v2, "OBJECT_PARAMETER_NON_GENERIC"

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-direct {v0, v2, v3, v1, v3}, LU8/U$b;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    sput-object v0, LU8/U$b;->d:LU8/U$b;

    .line 23
    .line 24
    new-instance v0, LU8/U$b;

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    const-string v2, "Ljava/lang/Object;"

    .line 28
    .line 29
    const-string v4, "OBJECT_PARAMETER_GENERIC"

    .line 30
    .line 31
    invoke-direct {v0, v4, v1, v2, v3}, LU8/U$b;-><init>(Ljava/lang/String;ILjava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    sput-object v0, LU8/U$b;->e:LU8/U$b;

    .line 35
    .line 36
    invoke-static {}, LU8/U$b;->a()[LU8/U$b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, LU8/U$b;->f:[LU8/U$b;

    .line 41
    .line 42
    invoke-static {v0}, Lq8/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, LU8/U$b;->i:Lkotlin/enums/EnumEntries;

    .line 47
    .line 48
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LU8/U$b;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p4, p0, LU8/U$b;->b:Z

    .line 7
    .line 8
    return-void
.end method

.method private static final synthetic a()[LU8/U$b;
    .locals 3

    .line 1
    sget-object v0, LU8/U$b;->c:LU8/U$b;

    .line 2
    .line 3
    sget-object v1, LU8/U$b;->d:LU8/U$b;

    .line 4
    .line 5
    sget-object v2, LU8/U$b;->e:LU8/U$b;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [LU8/U$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LU8/U$b;
    .locals 1

    .line 1
    const-class v0, LU8/U$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU8/U$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LU8/U$b;
    .locals 1

    .line 1
    sget-object v0, LU8/U$b;->f:[LU8/U$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LU8/U$b;

    .line 8
    .line 9
    return-object v0
.end method
