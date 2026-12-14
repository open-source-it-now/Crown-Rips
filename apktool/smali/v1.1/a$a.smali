.class public final Lv1/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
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
    invoke-direct {p0}, Lv1/a$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lv1/a$a;[I)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lv1/a$a;->b([I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final b([I)I
    .locals 3

    .line 1
    array-length p0, p1

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    aget p0, p1, p0

    .line 6
    .line 7
    new-instance v0, Lkotlin/ranges/IntRange;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-static {p1}, Lkotlin/collections/j;->K([I)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-direct {v0, v1, v2}, Lkotlin/ranges/IntRange;-><init>(II)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lkotlin/ranges/c;->f()Lkotlin/collections/I;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lkotlin/collections/I;->nextInt()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    aget v1, p1, v1

    .line 32
    .line 33
    mul-int/2addr p0, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return p0

    .line 36
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 37
    .line 38
    const-string p1, "Empty array can\'t be reduced."

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0
.end method
