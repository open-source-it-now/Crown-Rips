.class public final Lq7/G$i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lq7/G;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq7/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "i"
.end annotation


# static fields
.field public static final a:Lq7/G$i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lq7/G$i;

    .line 2
    .line 3
    invoke-direct {v0}, Lq7/G$i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq7/G$i;->a:Lq7/G$i;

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
.method public a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lkotlin/time/a;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lkotlin/time/a;->F()J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    sget-object v0, LO9/b;->e:LO9/b;

    .line 10
    .line 11
    invoke-static {p0, p1, v0}, Lkotlin/time/a;->B(JLO9/b;)D

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public getReturnType()Lf7/j;
    .locals 0

    .line 1
    sget-object p0, Lf7/j;->c:Lf7/j;

    .line 2
    .line 3
    return-object p0
.end method
