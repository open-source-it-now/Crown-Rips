.class public final Lk9/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk9/c;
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
    invoke-direct {p0}, Lk9/c$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lk9/f;)Lk9/c;
    .locals 1

    .line 1
    const-string p0, "shortName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lk9/c;

    .line 7
    .line 8
    sget-object v0, Lk9/d;->e:Lk9/d$a;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lk9/d$a;->a(Lk9/f;)Lk9/d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, Lk9/c;-><init>(Lk9/d;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method
