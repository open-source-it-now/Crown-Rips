.class public final Le3/M$f$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/M$f;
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
    invoke-direct {p0}, Le3/M$f$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Le3/M$e;I)Le3/M$f;
    .locals 1

    .line 1
    new-instance p0, Le3/M$f;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Le3/M$f;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, p1}, Le3/M$f;->a(Le3/M$f;Le3/M$e;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, p2}, Le3/M$f;->b(Le3/M$f;I)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public final b()Le3/M$f;
    .locals 1

    .line 1
    new-instance p0, Le3/M$f;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Le3/M$f;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    invoke-static {p0, v0}, Le3/M$f;->b(Le3/M$f;I)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
