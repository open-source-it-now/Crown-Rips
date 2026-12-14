.class public final enum LP9/Q;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP9/Q$a;
    }
.end annotation


# static fields
.field public static final enum a:LP9/Q;

.field public static final enum b:LP9/Q;

.field public static final enum c:LP9/Q;

.field public static final enum d:LP9/Q;

.field private static final synthetic e:[LP9/Q;

.field private static final synthetic f:Lkotlin/enums/EnumEntries;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LP9/Q;

    .line 2
    .line 3
    const-string v1, "DEFAULT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LP9/Q;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LP9/Q;->a:LP9/Q;

    .line 10
    .line 11
    new-instance v0, LP9/Q;

    .line 12
    .line 13
    const-string v1, "LAZY"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LP9/Q;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LP9/Q;->b:LP9/Q;

    .line 20
    .line 21
    new-instance v0, LP9/Q;

    .line 22
    .line 23
    const-string v1, "ATOMIC"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LP9/Q;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LP9/Q;->c:LP9/Q;

    .line 30
    .line 31
    new-instance v0, LP9/Q;

    .line 32
    .line 33
    const-string v1, "UNDISPATCHED"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LP9/Q;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LP9/Q;->d:LP9/Q;

    .line 40
    .line 41
    invoke-static {}, LP9/Q;->a()[LP9/Q;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LP9/Q;->e:[LP9/Q;

    .line 46
    .line 47
    invoke-static {v0}, Lq8/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, LP9/Q;->f:Lkotlin/enums/EnumEntries;

    .line 52
    .line 53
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

.method private static final synthetic a()[LP9/Q;
    .locals 4

    .line 1
    sget-object v0, LP9/Q;->a:LP9/Q;

    .line 2
    .line 3
    sget-object v1, LP9/Q;->b:LP9/Q;

    .line 4
    .line 5
    sget-object v2, LP9/Q;->c:LP9/Q;

    .line 6
    .line 7
    sget-object v3, LP9/Q;->d:LP9/Q;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LP9/Q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LP9/Q;
    .locals 1

    .line 1
    const-class v0, LP9/Q;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LP9/Q;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LP9/Q;
    .locals 1

    .line 1
    sget-object v0, LP9/Q;->e:[LP9/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LP9/Q;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lo8/c;)V
    .locals 1

    .line 1
    sget-object v0, LP9/Q$a;->a:[I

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
    if-eq p0, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p0, v0, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x4

    .line 19
    if-ne p0, p1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance p0, Ll8/k;

    .line 23
    .line 24
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1, p2, p3}, LV9/b;->c(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lo8/c;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    invoke-static {p1, p2, p3}, Lo8/d;->a(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lo8/c;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_3
    invoke-static {p1, p2, p3}, LV9/a;->b(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lo8/c;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final c()Z
    .locals 1

    .line 1
    sget-object v0, LP9/Q;->b:LP9/Q;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method
