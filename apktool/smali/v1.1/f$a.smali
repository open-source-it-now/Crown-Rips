.class public final enum Lv1/f$a;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv1/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv1/f$a$a;
    }
.end annotation


# static fields
.field public static final enum a:Lv1/f$a;

.field public static final enum b:Lv1/f$a;

.field private static final synthetic c:[Lv1/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lv1/f$a;

    .line 2
    .line 3
    const-string v1, "MTML_INTEGRITY_DETECT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lv1/f$a;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lv1/f$a;->a:Lv1/f$a;

    .line 10
    .line 11
    new-instance v0, Lv1/f$a;

    .line 12
    .line 13
    const-string v1, "MTML_APP_EVENT_PREDICTION"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lv1/f$a;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lv1/f$a;->b:Lv1/f$a;

    .line 20
    .line 21
    invoke-static {}, Lv1/f$a;->a()[Lv1/f$a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lv1/f$a;->c:[Lv1/f$a;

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

.method private static final synthetic a()[Lv1/f$a;
    .locals 2

    .line 1
    sget-object v0, Lv1/f$a;->a:Lv1/f$a;

    .line 2
    .line 3
    sget-object v1, Lv1/f$a;->b:Lv1/f$a;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lv1/f$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lv1/f$a;
    .locals 1

    .line 1
    const-class v0, Lv1/f$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lv1/f$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lv1/f$a;
    .locals 1

    .line 1
    sget-object v0, Lv1/f$a;->c:[Lv1/f$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lv1/f$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lv1/f$a$a;->a:[I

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
    if-eq p0, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p0, v0, :cond_0

    .line 14
    .line 15
    const-string p0, "app_event_pred"

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Ll8/k;

    .line 19
    .line 20
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    const-string p0, "integrity_detect"

    .line 25
    .line 26
    return-object p0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lv1/f$a$a;->a:[I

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
    if-eq p0, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p0, v0, :cond_0

    .line 14
    .line 15
    const-string p0, "MTML_APP_EVENT_PRED"

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Ll8/k;

    .line 19
    .line 20
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    const-string p0, "MTML_INTEGRITY_DETECT"

    .line 25
    .line 26
    return-object p0
.end method
