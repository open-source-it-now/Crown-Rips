.class public final LC9/x;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LC9/q0;


# static fields
.field public static final a:LC9/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LC9/x;

    .line 2
    .line 3
    invoke-direct {v0}, LC9/x;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LC9/x;->a:LC9/x;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LM8/h;LC9/v0;LL8/m;)LC9/r0;
    .locals 0

    .line 1
    const-string p0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LM8/h;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    sget-object p0, LC9/r0;->b:LC9/r0$a;

    .line 13
    .line 14
    invoke-virtual {p0}, LC9/r0$a;->k()LC9/r0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object p0, LC9/r0;->b:LC9/r0$a;

    .line 20
    .line 21
    new-instance p2, LC9/s;

    .line 22
    .line 23
    invoke-direct {p2, p1}, LC9/s;-><init>(LM8/h;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, LC9/r0$a;->j(Ljava/util/List;)LC9/r0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
