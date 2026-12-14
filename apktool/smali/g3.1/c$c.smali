.class public final enum Lg3/c$c;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg3/c$c$a;
    }
.end annotation


# static fields
.field public static final enum a:Lg3/c$c;

.field public static final enum b:Lg3/c$c;

.field public static final enum c:Lg3/c$c;

.field public static final enum d:Lg3/c$c;

.field public static final enum e:Lg3/c$c;

.field public static final enum f:Lg3/c$c;

.field private static final synthetic i:[Lg3/c$c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lg3/c$c;

    .line 2
    .line 3
    const-string v1, "Unknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lg3/c$c;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lg3/c$c;->a:Lg3/c$c;

    .line 10
    .line 11
    new-instance v0, Lg3/c$c;

    .line 12
    .line 13
    const-string v1, "Analysis"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lg3/c$c;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lg3/c$c;->b:Lg3/c$c;

    .line 20
    .line 21
    new-instance v0, Lg3/c$c;

    .line 22
    .line 23
    const-string v1, "AnrReport"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lg3/c$c;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lg3/c$c;->c:Lg3/c$c;

    .line 30
    .line 31
    new-instance v0, Lg3/c$c;

    .line 32
    .line 33
    const-string v1, "CrashReport"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lg3/c$c;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lg3/c$c;->d:Lg3/c$c;

    .line 40
    .line 41
    new-instance v0, Lg3/c$c;

    .line 42
    .line 43
    const-string v1, "CrashShield"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lg3/c$c;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lg3/c$c;->e:Lg3/c$c;

    .line 50
    .line 51
    new-instance v0, Lg3/c$c;

    .line 52
    .line 53
    const-string v1, "ThreadCheck"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lg3/c$c;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lg3/c$c;->f:Lg3/c$c;

    .line 60
    .line 61
    invoke-static {}, Lg3/c$c;->a()[Lg3/c$c;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lg3/c$c;->i:[Lg3/c$c;

    .line 66
    .line 67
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

.method private static final synthetic a()[Lg3/c$c;
    .locals 6

    .line 1
    sget-object v0, Lg3/c$c;->a:Lg3/c$c;

    .line 2
    .line 3
    sget-object v1, Lg3/c$c;->b:Lg3/c$c;

    .line 4
    .line 5
    sget-object v2, Lg3/c$c;->c:Lg3/c$c;

    .line 6
    .line 7
    sget-object v3, Lg3/c$c;->d:Lg3/c$c;

    .line 8
    .line 9
    sget-object v4, Lg3/c$c;->e:Lg3/c$c;

    .line 10
    .line 11
    sget-object v5, Lg3/c$c;->f:Lg3/c$c;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lg3/c$c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lg3/c$c;
    .locals 1

    .line 1
    const-class v0, Lg3/c$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lg3/c$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lg3/c$c;
    .locals 1

    .line 1
    sget-object v0, Lg3/c$c;->i:[Lg3/c$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lg3/c$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lg3/c$c$a;->a:[I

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
    if-eq p0, v0, :cond_4

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_3

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p0, v0, :cond_2

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x5

    .line 22
    if-eq p0, v0, :cond_0

    .line 23
    .line 24
    const-string p0, "Unknown"

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    const-string p0, "thread_check_log_"

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_1
    const-string p0, "shield_log_"

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_2
    const-string p0, "crash_log_"

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_3
    const-string p0, "anr_log_"

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_4
    const-string p0, "analysis_log_"

    .line 40
    .line 41
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lg3/c$c$a;->a:[I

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
    if-eq p0, v0, :cond_4

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_3

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p0, v0, :cond_2

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x5

    .line 22
    if-eq p0, v0, :cond_0

    .line 23
    .line 24
    const-string p0, "Unknown"

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    const-string p0, "ThreadCheck"

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_1
    const-string p0, "CrashShield"

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_2
    const-string p0, "CrashReport"

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_3
    const-string p0, "AnrReport"

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_4
    const-string p0, "Analysis"

    .line 40
    .line 41
    return-object p0
.end method
