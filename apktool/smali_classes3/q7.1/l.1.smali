.class public abstract Lq7/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq7/l$a;,
        Lq7/l$b;,
        Lq7/l$c;
    }
.end annotation


# static fields
.field public static final a:Lq7/l$b;

.field private static final b:Lq7/l$c;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lq7/l$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq7/l$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq7/l;->a:Lq7/l$b;

    .line 8
    .line 9
    new-instance v2, Lq7/l$c;

    .line 10
    .line 11
    const/high16 v6, 0x3f800000    # 1.0f

    .line 12
    .line 13
    const/high16 v7, -0x1000000

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-direct/range {v2 .. v7}, Lq7/l$c;-><init>(FFFFI)V

    .line 19
    .line 20
    .line 21
    sput-object v2, Lq7/l;->b:Lq7/l$c;

    .line 22
    .line 23
    return-void
.end method
