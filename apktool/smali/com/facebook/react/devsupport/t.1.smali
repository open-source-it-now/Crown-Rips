.class public final Lcom/facebook/react/devsupport/t;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/devsupport/b0;


# direct methods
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
.method public a(Landroid/content/Context;Lcom/facebook/react/devsupport/v0;Ljava/lang/String;ZLB3/j;LB3/c;ILjava/util/Map;Lt3/h;LB3/d;LB3/i;)LB3/f;
    .locals 0

    .line 1
    const-string p0, "applicationContext"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "reactInstanceManagerHelper"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-nez p4, :cond_0

    .line 12
    .line 13
    new-instance p0, Lcom/facebook/react/devsupport/E0;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/facebook/react/devsupport/E0;-><init>()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p0, Lcom/facebook/react/devsupport/u0;

    .line 20
    .line 21
    invoke-direct {p0, p1}, Lcom/facebook/react/devsupport/u0;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public b(Landroid/content/Context;Lcom/facebook/react/devsupport/v0;Ljava/lang/String;ZLB3/j;LB3/c;ILjava/util/Map;Lt3/h;LB3/d;LB3/i;Z)LB3/f;
    .locals 0

    const-string p0, "applicationContext"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "reactInstanceManagerHelper"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-boolean p0, Lx3/a;->e:Z

    if-eqz p0, :cond_0

    .line 2
    new-instance p0, Lcom/facebook/react/devsupport/u0;

    invoke-direct {p0, p1}, Lcom/facebook/react/devsupport/u0;-><init>(Landroid/content/Context;)V

    return-object p0

    :cond_0
    if-eqz p12, :cond_1

    move-object p12, p11

    move-object p11, p10

    move-object p10, p9

    move-object p9, p8

    move p8, p7

    move-object p7, p6

    move-object p6, p5

    move p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    .line 3
    new-instance p1, Lcom/facebook/react/devsupport/a;

    invoke-direct/range {p1 .. p12}, Lcom/facebook/react/devsupport/a;-><init>(Landroid/content/Context;Lcom/facebook/react/devsupport/v0;Ljava/lang/String;ZLB3/j;LB3/c;ILjava/util/Map;Lt3/h;LB3/d;LB3/i;)V

    return-object p1

    .line 4
    :cond_1
    new-instance p0, Lcom/facebook/react/devsupport/E0;

    invoke-direct {p0}, Lcom/facebook/react/devsupport/E0;-><init>()V

    return-object p0
.end method
