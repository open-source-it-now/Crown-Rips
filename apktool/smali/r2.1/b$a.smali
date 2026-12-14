.class public final Lr2/b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr2/b;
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
    invoke-direct {p0}, Lr2/b$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lr2/b$a;Lk2/a;)Lt2/b;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lr2/b$a;->b(Lk2/a;)Lt2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final b(Lk2/a;)Lt2/b;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance p0, Lt2/a;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lt2/a;-><init>(Lk2/d;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method
