.class public final Lq7/G$b;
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
    name = "b"
.end annotation


# static fields
.field public static final a:Lq7/G$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lq7/G$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lq7/G$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq7/G$b;->a:Lq7/G$b;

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
    .locals 6

    .line 1
    sget-object v0, Lq7/I;->a:Lq7/I;

    .line 2
    .line 3
    const/4 v4, 0x2

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    move-object v1, p1

    .line 8
    invoke-static/range {v0 .. v5}, Lq7/I;->b(Lq7/I;Ljava/lang/Object;Lq7/I$a;ZILjava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public getReturnType()Lf7/j;
    .locals 0

    .line 1
    sget-object p0, Lf7/j;->b:Lf7/j;

    .line 2
    .line 3
    return-object p0
.end method
