.class public abstract LC9/E0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC9/E0$b;
    }
.end annotation


# static fields
.field public static final a:LC9/E0$b;

.field public static final b:LC9/E0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC9/E0$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC9/E0$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC9/E0;->a:LC9/E0$b;

    .line 8
    .line 9
    new-instance v0, LC9/E0$a;

    .line 10
    .line 11
    invoke-direct {v0}, LC9/E0$a;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LC9/E0;->b:LC9/E0;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public b()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final c()LC9/G0;
    .locals 1

    .line 1
    invoke-static {p0}, LC9/G0;->g(LC9/E0;)LC9/G0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "create(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public d(LM8/h;)LM8/h;
    .locals 0

    .line 1
    const-string p0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public abstract e(LC9/S;)LC9/B0;
.end method

.method public f()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public g(LC9/S;LC9/N0;)LC9/S;
    .locals 0

    .line 1
    const-string p0, "topLevelType"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "position"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public final h()LC9/E0;
    .locals 1

    .line 1
    new-instance v0, LC9/E0$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LC9/E0$c;-><init>(LC9/E0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
