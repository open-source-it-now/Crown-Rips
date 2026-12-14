.class public Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static c:Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;


# instance fields
.field private a:Ljava/lang/String;

.field private b:Lcom/optimove/android/gamifywidgetsdk/i;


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

.method public static synthetic a(Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;->b:Lcom/optimove/android/gamifywidgetsdk/i;

    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;->c:Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "GamifyWidgetSDK is not initialized"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public static initialize(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;->c:Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;

    .line 7
    .line 8
    iput-object p0, v0, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;->a:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public open(Landroid/app/Activity;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0, v0}, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;->open(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public open(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;->b:Lcom/optimove/android/gamifywidgetsdk/i;

    if-eqz v0, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance v1, Lcom/optimove/android/gamifywidgetsdk/i;

    iget-object v3, p0, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;->a:Ljava/lang/String;

    new-instance v6, LW5/a;

    invoke-direct {v6, p0}, LW5/a;-><init>(Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;)V

    move-object v2, p1

    move-object v4, p2

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, Lcom/optimove/android/gamifywidgetsdk/i;-><init>(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/optimove/android/gamifywidgetsdk/GamifyWidgetSDK;->b:Lcom/optimove/android/gamifywidgetsdk/i;

    .line 4
    invoke-virtual {v1}, Lcom/optimove/android/gamifywidgetsdk/i;->o()V

    return-void
.end method
