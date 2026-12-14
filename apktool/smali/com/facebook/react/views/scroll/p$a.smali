.class public final Lcom/facebook/react/views/scroll/p$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/views/scroll/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/scroll/p$a$a;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/views/scroll/p$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/views/scroll/p;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "type"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/facebook/react/views/scroll/p$a$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p0, p0, p1

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    if-eq p0, p1, :cond_4

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    if-eq p0, p1, :cond_3

    .line 19
    .line 20
    const/4 p1, 0x3

    .line 21
    if-eq p0, p1, :cond_2

    .line 22
    .line 23
    const/4 p1, 0x4

    .line 24
    if-eq p0, p1, :cond_1

    .line 25
    .line 26
    const/4 p1, 0x5

    .line 27
    if-ne p0, p1, :cond_0

    .line 28
    .line 29
    const-string p0, "topMomentumScrollEnd"

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    new-instance p0, Ll8/k;

    .line 33
    .line 34
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    const-string p0, "topMomentumScrollBegin"

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    const-string p0, "topScroll"

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_3
    const-string p0, "topScrollEndDrag"

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_4
    const-string p0, "topScrollBeginDrag"

    .line 48
    .line 49
    return-object p0
.end method
